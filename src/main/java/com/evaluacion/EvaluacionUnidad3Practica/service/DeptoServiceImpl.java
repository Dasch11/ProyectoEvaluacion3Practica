package com.evaluacion.EvaluacionUnidad3Practica.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import com.evaluacion.EvaluacionUnidad3Practica.models.Depto;
import com.evaluacion.EvaluacionUnidad3Practica.repository.DeptoRepository;

@Service
public class DeptoServiceImpl extends GenericServiceImpl<Depto, Long> implements DeptoService {

    @Autowired
    DeptoRepository deptoRepository;

    @Override
    public CrudRepository<Depto, Long> getDao() {
        return deptoRepository;
    }

}
