package com.mx.AgenciaAutos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MODELOS")
@Data
public class Modelos {

	@Id
	@Column(name = "ID_MODELO")
	private Integer idModelo;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "PRECIO")
	private Double precio;
		
	// Cardinalidad o relacion
	// Muchos modelos pertenecen a una marca
	
	// FetchType indica que la relacion va a ser cargada al momento
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_MARCA")
	private Marca marca;		// Esta variable debe ser igual al mappedBy = "marca"
	
}
