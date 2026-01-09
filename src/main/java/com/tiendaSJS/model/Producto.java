package com.tiendaSJS.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "tb_producto")
@Data
@AllArgsConstructor
@NoArgsConstructor 
public class Producto  {
	
	@Id
	private String cod_pro;
	private String nom_pro;
	private float pre_pro;
	private int stock_pro;
	private String cod_mar;
	private String cod_categ;
	

	@ManyToOne
	@JoinColumn(name = "cod_mar", insertable = false, updatable = false)
	private MarcaProducto marcaProd;
	
	@ManyToOne
	@JoinColumn(name = "cod_categ", insertable = false, updatable = false)
	private CategoriaProducto categProd;
	
	
	
	

	
}
