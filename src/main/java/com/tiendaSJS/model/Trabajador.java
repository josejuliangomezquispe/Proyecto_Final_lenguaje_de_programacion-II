package com.tiendaSJS.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="tb_trabajador")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trabajador {
	@Id
	private String cod_tra;
	private String nom_tra;
	private String ape_tra;
	@Column(name = "log_tra")
	private String login;
	@Column(name = "pas_tra")
	private String password;
	@Column(name = "cod_pos_tra")
	private int posicion;
	
	@ManyToOne
	@JoinColumn(name="cod_pos_tra",
	insertable = false, updatable = false)
	private TipoTrabajador obTrabajador;

}
