package com.mx.AgenciaAutos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.AgenciaAutos.entity.Marca;

public interface MarcasRepository extends JpaRepository<Marca, Integer>{

}
