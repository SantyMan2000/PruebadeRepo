package com.rg.be.application.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

import com.rg.be.application.interceptors.MedirTiempo;
import com.rg.be.domain.model.Empleado;
import com.rg.be.infraestructure.repository.EmpeladoRepository;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpleadoService {

    Path path = Paths.get("ciudadanos_100_mil.txt");

    @Inject
    private EmpeladoRepository empR;

    public void guardar(Empleado empleado) {

        this.empR.persist(empleado);

    }

    @MedirTiempo
    public void guardarTxt() throws Exception {

        try (Stream<String> listas = Files.lines(path)) {

            listas.forEach(lista -> {

                String[] datos = lista.split(",");

                Empleado emp = new Empleado();

                emp.setCi(datos[0]);
                emp.setNombre(datos[1]);
                emp.setApellido(datos[2]);
                emp.setGenero(datos[3]);

                this.empR.persist(emp);

            });

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

       @MedirTiempo
    public void guardarTxtParalelo() throws Exception {

        try (Stream<String> listas = Files.lines(path)) {

            listas.parallel().forEach(lista -> {

                String[] datos = lista.split(",");

                Empleado emp = new Empleado();

                emp.setCi(datos[0]);
                emp.setNombre(datos[1]);
                emp.setApellido(datos[2]);
                emp.setGenero(datos[3]);

                this.empR.persist(emp);

            });

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

@MedirTiempo
    public Uni<Void> guardarTxtMulti() throws Exception{

        
    return Uni.createFrom()
        .item(() -> {
            try {
                return Files.readAllLines(path);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        })
        .onItem()
        .transformToMulti(Multi.createFrom()::iterable)
        .onItem()
        .invoke(linea -> {

            String[] datos = linea.split(",");

            Empleado emp = new Empleado();

            emp.setCi(datos[0]);
            emp.setNombre(datos[1]);
            emp.setApellido(datos[2]);
            emp.setGenero(datos[3]);

            empR.persist(emp);
        })
        .collect()
        .asList()
        .replaceWithVoid();
}



}
