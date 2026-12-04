package com.mx.AgenciaAutos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.AgenciaAutos.entity.Marca;
import com.mx.AgenciaAutos.repository.MarcasRepository;

@Service
public class MarcaServImp implements MarcaServ {

	@Autowired
	private MarcasRepository marcasRepository;
	
	@Transactional(readOnly = true)
	@Override
	public List<Marca> mostrar() {
		// TODO Auto-generated method stub
		return marcasRepository.findAll();
	}
	
	@Transactional
	@Override
	public boolean guardar(Marca marca) {
		// TODO Auto-generated method stub
		for (Marca m : marcasRepository.findAll()) {
			if(m.getNombre().toUpperCase().equals(marca.getNombre().toUpperCase())
					|| m.getIdMarca()== marca.getIdMarca()) {
				return true;
				//Hay coincidencias, por lo tanto no se agrega esta marca ni ID
			}
		}
		marcasRepository.save(marca);
		return false;
	}

	@Transactional(readOnly = true)
	@Override
	public Marca buscar(Integer idMarca) {
		// TODO Auto-generated method stub
		return marcasRepository.findById(idMarca).orElse(null);
	}

	@Transactional
	@Override
	public boolean editar(Marca marca) {
		// TODO Auto-generated method stub
		if(buscar(marca.getIdMarca()) != null) {
			marcasRepository.save(marca);
			return true;
		}
		return false;
	}

	@Transactional
	@Override
	public boolean eliminar(Integer idMarca) {
		// TODO Auto-generated method stub
		if(buscar(idMarca)!= null) {
			marcasRepository.deleteById(idMarca);
			return true;
		}
		return false;
	}

}
