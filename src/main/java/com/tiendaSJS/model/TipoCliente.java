package com.tiendaSJS.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table (name="tb_tipo_cliente") 
@Data
public class TipoCliente {
	
	
	@Id 
	private int cod_tip_cli;
	private String nom_tip_cli;
	private String des_tip_cli;


}
