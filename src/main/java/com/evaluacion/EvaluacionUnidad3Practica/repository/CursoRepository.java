package com.evaluacion.EvaluacionUnidad3Practica.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.evaluacion.EvaluacionUnidad3Practica.models.Curso;

public interface CursoRepository extends MongoRepository<Curso,Long>{

}
