package com.evaluacion.EvaluacionUnidad3Practica.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.evaluacion.EvaluacionUnidad3Practica.models.Depto;

public interface DeptoRepository extends MongoRepository<Depto,Long>{

}
