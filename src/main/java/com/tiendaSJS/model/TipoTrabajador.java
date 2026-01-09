package com.tiendaSJS.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="tb_posicion_trabajador")
@Data
public class TipoTrabajador {
	@Id
	@Column(name = "cod_pos_tra")
	private int posicion;
	private String nom_pos_tra;
	private String des_pos_tra;

}
