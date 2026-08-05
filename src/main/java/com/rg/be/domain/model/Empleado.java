package com.rg.be.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
public class Empleado extends PanacheEntityBase {

@Id

@SequenceGenerator(name = "emp_seq_gen",sequenceName = "emp_seq",allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "emp_seq_gen")


@Column(name = "emp_id")
private Integer id;


@Column(name = "emp_ci")
private String ci;


@Column(name = "emp_nombre")
private String nombre;


@Column(name = "emp_apellido")
private String apellido;


@Column(name = "emp_gen")
private String genero;


public Integer getId() {
    return id;
}


public void setId(Integer id) {
    this.id = id;
}


public String getCi() {
    return ci;
}


public void setCi(String ci) {
    this.ci = ci;
}


public String getNombre() {
    return nombre;
}


public void setNombre(String nombre) {
    this.nombre = nombre;
}


public String getApellido() {
    return apellido;
}


public void setApellido(String apellido) {
    this.apellido = apellido;
}


public String getGenero() {
    return genero;
}


public void setGenero(String genero) {
    this.genero = genero;
}


@Override
public String toString() {
    return "Empleado [id=" + id + ", ci=" + ci + ", nombre=" + nombre + ", apellido=" + apellido + ", genero=" + genero
            + "]";
}



}

