package com.tiendaSJS.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table (name = "tb_marca")
@Data
public class MarcaProducto {
	
	@Id
	private int cod_mar;
    private String nom_mar;
    private String pai_mar;
    private String des_mar;
    


    
}
