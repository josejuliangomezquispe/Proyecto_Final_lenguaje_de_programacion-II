package com.tiendaSJS.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_categoria")
@Data
public class CategoriaProducto {
	
	@Id
	 private int cod_categ;
	 private String nom_categ;
	 private String des_cat;
	 
	 


	 
}
