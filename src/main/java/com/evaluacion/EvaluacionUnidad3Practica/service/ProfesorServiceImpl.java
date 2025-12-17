package com.evaluacion.EvaluacionUnidad3Practica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import com.evaluacion.EvaluacionUnidad3Practica.models.Profesor;
import com.evaluacion.EvaluacionUnidad3Practica.repository.ProfesorRepository;

@Service
public class ProfesorServiceImpl extends GenericServiceImpl<Profesor, Long> implements ProfesorService {
	
	@Autowired
    ProfesorRepository profesorRepository;

	@Override
    public CrudRepository<Profesor, Long> getDao() {
        return profesorRepository;
    }

}
