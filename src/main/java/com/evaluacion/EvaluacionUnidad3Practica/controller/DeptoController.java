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

import com.evaluacion.EvaluacionUnidad3Practica.models.Depto;
import com.evaluacion.EvaluacionUnidad3Practica.service.DeptoService;

@RestController
@RequestMapping("/api/depto")
public class DeptoController {

    @Autowired
    DeptoService deptoService;

    @GetMapping("/listar")
    public ResponseEntity<List<Depto>> listar() {
        return new ResponseEntity<>(deptoService.findByAll(), HttpStatus.OK);
    }

    @PostMapping("/crear")
    public ResponseEntity<Depto> crear(@RequestBody Depto d) {
        return new ResponseEntity<>(deptoService.save(d), HttpStatus.CREATED);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Depto> actualizar(@PathVariable Long id, @RequestBody Depto d) {
        Depto deptoEnc = deptoService.findById(id);
        if (deptoEnc == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        try {
            deptoEnc.setNombre(d.getNombre());
            deptoEnc.setDirector(d.getDirector());
            deptoEnc.setDescripcion(d.getDescripcion());
            return new ResponseEntity<>(deptoService.save(deptoEnc), HttpStatus.OK);
        } catch (DataAccessException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<HttpStatus> eliminar(@PathVariable Long id) {
        try {
            deptoService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
