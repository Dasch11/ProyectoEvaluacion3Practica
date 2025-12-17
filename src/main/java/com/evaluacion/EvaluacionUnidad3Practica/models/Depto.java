package com.evaluacion.EvaluacionUnidad3Practica.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Document(collection = "Depto")
@Data
public class Depto {
    @Id
    private Long deptoId; // Depto_ID
    private String nombre;
    private String director;
    private String descripcion;
}