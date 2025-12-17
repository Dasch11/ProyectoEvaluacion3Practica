package com.evaluacion.EvaluacionUnidad3Practica.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evaluacion.EvaluacionUnidad3Practica.models.Profesor;
import com.evaluacion.EvaluacionUnidad3Practica.service.ProfesorService;

@RestController
@RequestMapping("/api/profesor")
public class ProfesorController {

    @Autowired
    ProfesorService profesorService;

    // METODO GET (READ)
    @GetMapping("/listar")
    public ResponseEntity<List<Profesor>> listarProfesores() {
        return new ResponseEntity<>(profesorService.findByAll(), HttpStatus.OK);
    }

    // METODO POST (CREATE)
    @PostMapping("/crear")
    public ResponseEntity<Profesor> crearProfesor(@RequestBody Profesor p) {
        return new ResponseEntity<>(profesorService.save(p), HttpStatus.CREATED);
    }

    // METODO PUT (UPDATE)
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Profesor> actualizarProfesor(@PathVariable Long id, @RequestBody Profesor p) {
        Profesor profEncontrado = profesorService.findById(id);
        if (profEncontrado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            try {
                // Actualizamos los campos específicos del PDF 
                profEncontrado.setNombre(p.getNombre());
                profEncontrado.setDireccion(p.getDireccion());
                profEncontrado.setTelefono(p.getTelefono());
                profEncontrado.setDeptoId(p.getDeptoId());
                
                return new ResponseEntity<>(profesorService.save(profEncontrado), HttpStatus.OK);
            } catch (DataAccessException e) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
    }

    // METODO DELETE (DELETE)
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<HttpStatus> eliminarProfesor(@PathVariable Long id) {
        try {
            profesorService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
