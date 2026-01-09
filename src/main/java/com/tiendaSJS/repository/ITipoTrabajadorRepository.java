package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaSJS.model.TipoTrabajador;

@Repository
public interface ITipoTrabajadorRepository extends JpaRepository<TipoTrabajador, Integer>{

}
