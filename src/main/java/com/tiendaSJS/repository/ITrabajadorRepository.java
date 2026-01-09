package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaSJS.model.Trabajador;

@Repository
public interface ITrabajadorRepository extends
JpaRepository<Trabajador,String>{
Trabajador findByLoginAndPasswordAndPosicion (String Login, String Password, int Posicion );
}
