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

import com.evaluacion.EvaluacionUnidad3Practica.models.Curso;
import com.evaluacion.EvaluacionUnidad3Practica.service.CursoService;

@RestController
@RequestMapping("/api/curso")
public class CursoController {

    @Autowired
    CursoService cursoService;

    @GetMapping("/listar")
    public ResponseEntity<List<Curso>> listar() {
        return new ResponseEntity<>(cursoService.findByAll(), HttpStatus.OK);
    }

    @PostMapping("/crear")
    public ResponseEntity<Curso> crear(@RequestBody Curso c) {
        return new ResponseEntity<>(cursoService.save(c), HttpStatus.CREATED);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso c) {
        Curso cursoEnc = cursoService.findById(id);
        if (cursoEnc == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        try {
            cursoEnc.setNombre(c.getNombre());
            cursoEnc.setNivel(c.getNivel());
            cursoEnc.setDescripcion(c.getDescripcion());
            cursoEnc.setProfId(c.getProfId());
            return new ResponseEntity<>(cursoService.save(cursoEnc), HttpStatus.OK);
        } catch (DataAccessException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<HttpStatus> eliminar(@PathVariable Long id) {
        try {
            cursoService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
