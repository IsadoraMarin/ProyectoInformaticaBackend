package com.pasteleriamilsabores.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pasteleriamilsabores.model.Detalle;
import com.pasteleriamilsabores.service.DetalleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Detalle controller", description = "Endpoints para la gestión de detalles")
@RestController
@RequestMapping("/api/v1/detalles")
public class DetalleController {

    @Autowired
    private DetalleService detalleService;

    @Operation(summary = "Listar todos los detalles")
    @GetMapping
    public ResponseEntity<List<Detalle>> listar() {
        List<Detalle> detalles  = detalleService.findAll();
        if (detalles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(detalles);
    }

    @Operation(summary = "Guardar nuevo detalle")
    @PostMapping
    public ResponseEntity<Detalle> guardar(@RequestBody Detalle detalle) {
        Detalle detalleNuevo = detalleService.save(detalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleNuevo);
    }

    @Operation(summary = "Buscar detalle por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Detalle> buscar(@PathVariable Long id) {
        try {
            Detalle detalle = detalleService.findById(id);
            return ResponseEntity.ok(detalle);
        } catch ( Exception e ) {
            return  ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar detalle por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            detalleService.delete(id);
            return ResponseEntity.noContent().build();
        } catch ( Exception e ) {
            return  ResponseEntity.notFound().build();
        }
    }
}
