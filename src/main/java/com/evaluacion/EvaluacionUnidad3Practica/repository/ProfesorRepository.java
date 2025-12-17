package com.evaluacion.EvaluacionUnidad3Practica.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.evaluacion.EvaluacionUnidad3Practica.models.Profesor;



public interface ProfesorRepository extends MongoRepository<Profesor,Long>{

}
