package com.evaluacion.EvaluacionUnidad3Practica.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Profesor")
@Data
public class Profesor {
    @Id
    private Long profId; // Prof_ID
    private Long deptoId; // Relación con Depto (Depto_ID)
    private String nombre;
    private String direccion;
    private String telefono;
}
