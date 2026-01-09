package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaSJS.model.CategoriaProducto;

@Repository
public interface ICategoriaRepository extends JpaRepository<CategoriaProducto, Integer> {

}
