package com.mx.AgenciaAutos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.AgenciaAutos.entity.Modelos;
import com.mx.AgenciaAutos.service.ModeloServImp;

@RestController
@RequestMapping(path = "ModelosWs")
@CrossOrigin
public class ModelosWs {

	@Autowired
	private ModeloServImp modeloServImp;
	
	//http://localhost:9000/ModelosWs/mostrar
	@GetMapping(path ="mostrar")
	public List<Modelos>mostrar(){
		return modeloServImp.mostrar();
	}
}

