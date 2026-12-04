package com.mx.AgenciaAutos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.AgenciaAutos.entity.Modelos;
import com.mx.AgenciaAutos.entity.Marca;
import com.mx.AgenciaAutos.repository.MarcasRepository;
import com.mx.AgenciaAutos.repository.ModelosRepository;

@Service
public class ModeloServImp {
	
	@Autowired
	private ModelosRepository modelosRepository;
	
	@Autowired
	private MarcasRepository marcasRepository;
	
	@Transactional(readOnly=true)
	public List<Modelos> mostrar(){
		//Polimorfismo. Cambiar un tipo de dato a otro tipo
		// Se esta cambiando un Iterable a una lista.
		return (List<Modelos>) modelosRepository.findAll();
	}
	
	@Transactional
	public String guardar(Modelos modelo) {
		boolean banderaMarca = false;
		boolean banderaModelo = false;
		String msg = "Guardado";
		
		for(Marca mar : marcasRepository.findAll()) {
			if(mar.getIdMarca().equals(modelo.getMarca().getIdMarca())) {
				//Existe el idMarca
				banderaMarca = true;
				for(Modelos mod : mostrar()) {
					if(mod.getIdModelo().equals(modelo.getIdModelo())) {
						msg= "idModelo ya existe";
						banderaModelo = true;
						break;
					}else if (mod.getNombre().toUpperCase()
							.equals(modelo.getNombre().toUpperCase())) {
						msg = "nombreModelo ya existe";
						banderaModelo = true;
						break;
					}
				}
				break;
			}
		}
		if(banderaMarca == false) {
			msg = "idMarca no existe";
			banderaModelo= true;
		}else if(banderaModelo == false)
			modelosRepository.save(modelo);
		return msg;
	}
}
