package com.rg.be.infraestructure.repository;

import com.rg.be.domain.model.Empleado;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpeladoRepository implements PanacheRepositoryBase<Empleado,Integer>{

}
