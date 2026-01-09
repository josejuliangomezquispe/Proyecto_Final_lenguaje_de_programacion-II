package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaSJS.model.MarcaProducto;

@Repository
public interface IMarcaRepository extends JpaRepository<MarcaProducto, Integer> {

}
