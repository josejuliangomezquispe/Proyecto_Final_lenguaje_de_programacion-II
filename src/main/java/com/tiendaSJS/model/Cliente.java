package com.tiendaSJS.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="tb_cliente")
@Data
public class Cliente {
	
	@Id
	private String cod_cli;
	private String nom_cli;
	private String ape_pat_cli;
	private String ape_mat_cli;
	private int edad_cli;
	@Column(name = "log_cli")
	private String login;
	@Column(name = "pas_cli")
	private String password;
	private int cod_tip_cli;
	
	@ManyToOne
	@JoinColumn(name="cod_tip_cli", insertable = false, updatable=false)
	private TipoCliente objTipoCliente;

}

