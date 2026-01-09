package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tiendaSJS.model.TipoCliente;

public interface ITipoClienteRepository extends JpaRepository<TipoCliente, Integer>{
	

}
