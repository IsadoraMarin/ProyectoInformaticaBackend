package com.pasteleriamilsabores.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.pasteleriamilsabores.model.TipoProducto;
import com.pasteleriamilsabores.service.TipoProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "TipoProducto controller", description = "Endpoints para tipos de productos")
@RestController
@RequestMapping("/api/v1/tipoproductos")
public class TipoProductoController {

    @Autowired
    private TipoProductoService tipoProductoService;

    @Operation(summary = "Listar todos los tipos de productos")
    @GetMapping
    public ResponseEntity<List<TipoProducto>> listar() {
        List<TipoProducto> tipoProductos  = tipoProductoService.findAll();
        if (tipoProductos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(tipoProductos);
    }

    @Operation(summary = "Guardar nuevo tipo de producto")
    @PostMapping
    public ResponseEntity<TipoProducto> guardar(@RequestBody TipoProducto tipoProducto) {
        TipoProducto tipoProductoNuevo = tipoProductoService.save(tipoProducto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoProductoNuevo);
    }

    @Operation(summary = "Buscar tipo de producto por ID")
    @GetMapping("/{id}")
    public ResponseEntity<TipoProducto> buscar(@PathVariable Long id) {
        try {
            TipoProducto tipoProducto = tipoProductoService.findById(id);
            return ResponseEntity.ok(tipoProducto);
        } catch ( Exception e ) {
            return  ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Actualizar tipo de producto por ID")
    @PutMapping("/{id}")
    public ResponseEntity<TipoProducto> actualizar(@PathVariable Long id, @RequestBody TipoProducto tipoProducto) {
        try {
            TipoProducto tc = tipoProductoService.findById(id);
            tc.setId(id);
            tc.setNombre_tp(tc.getNombre_tp());

            tipoProductoService.save(tc);
            return ResponseEntity.ok(tipoProducto);
        } catch ( Exception e ) {
            return  ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar tipo de producto por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            tipoProductoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch ( Exception e ) {
            return  ResponseEntity.notFound().build();
        }
    }
}
