package com.mx.AgenciaAutos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.AgenciaAutos.entity.Marca;
import com.mx.AgenciaAutos.service.MarcaServImp;

@RestController
@RequestMapping(path = "MarcasWs")
@CrossOrigin
public class MarcaWs {

	@Autowired
	private MarcaServImp marcaServImp;
	
	
	//http://localhost:9000/MarcasWs/mostrar
	@GetMapping(path="mostrar")
		public List<Marca> mostrar(){
			return marcaServImp.mostrar();
		}
	
	//http://localhost:9000/MarcasWs/guardar
	@PostMapping(path="guardar")
		public ResponseEntity<?>guardar(@RequestBody Marca marca){
			try {
				boolean response = marcaServImp.guardar(marca);
				if(response == false)
					return new ResponseEntity<Marca>(marca,HttpStatus.CREATED);
				else
					return new ResponseEntity<String>("Esa marca o id ya existe, "
						+ "intente con otro dato", HttpStatus.OK);
			} catch (Exception e) {
				return new ResponseEntity<String>("Hubo un error al intentar guardar estos"
						+ " datos" + e.getMessage(), HttpStatus.OK);
			}
		}
		
	//http://localhost:9000/MarcasWs/buscar
	@PostMapping(path="buscar")
	public ResponseEntity<?>buscar(@RequestBody Marca marca){
		try {
			Marca marcaEncon = marcaServImp.buscar(marca.getIdMarca());
			if(marcaEncon == null)
				return new ResponseEntity<String>("No se ha encontrado una "
						+ "marca con ese id.", HttpStatus.OK);
			else
				return new ResponseEntity<Marca>(marcaEncon, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Hubo un error al intentar buscar estos"
					+ " datos" + e.getMessage(), HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/MarcasWs/editar
	@PutMapping(path="editar")
	public ResponseEntity<?>editar(@RequestBody Marca marca){
		try {
			boolean response = marcaServImp.editar(marca);
			if(response == false)
				return new ResponseEntity<String>("No existe esa marca "
						+ "para editar", HttpStatus.OK);
			else
				return new ResponseEntity<Marca>(marca, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar marca " + 
					e.getMessage(), HttpStatus.OK);
		}
	}

	//http://localhost:9000/MarcasWs/eliminar/{idMarca}
	@DeleteMapping(path="eliminar/{idMarca}")
	public ResponseEntity<String>eliminar(@PathVariable("idMarca") Integer idMarca){
		try {
			boolean response = marcaServImp.eliminar(idMarca);
			if(response == false)
				return new ResponseEntity<String>("No existe ese id "
						+ "para eliminar", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Marca eliminada con "
						+ "exito", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar marca " + 
					e.getMessage(), HttpStatus.OK);
		}
	}

	

}

