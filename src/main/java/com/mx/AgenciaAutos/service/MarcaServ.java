package com.mx.AgenciaAutos.service;

import java.util.List;

import com.mx.AgenciaAutos.entity.Marca;

public interface MarcaServ {

	public List<Marca> mostrar();
	
	public boolean guardar (Marca marca);
	
	public Marca buscar(Integer idMarca);
	
	public boolean editar(Marca marca);
	
	public boolean eliminar(Integer idMarca);
}
