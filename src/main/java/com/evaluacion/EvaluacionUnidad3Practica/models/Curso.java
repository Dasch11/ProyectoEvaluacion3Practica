package com.evaluacion.EvaluacionUnidad3Practica.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Document(collection = "Curso")
@Data
public class Curso {
    @Id
    private Long cursoId; // Curso_ID
    private Long profId;  // Relación con Profesor (Prof_ID)
    private String nombre;
    private String nivel;
    private String descripcion;
}
