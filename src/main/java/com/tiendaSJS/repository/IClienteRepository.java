package com.tiendaSJS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaSJS.model.Cliente;

@Repository
public interface IClienteRepository extends
					JpaRepository<Cliente,String>{
		Cliente findByLoginAndPassword (String Login, String Password );
}
