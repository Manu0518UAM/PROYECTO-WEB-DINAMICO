package com.inventario.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventario.backend.dto.MovimientoStockDTO;
import com.inventario.backend.service.MovimientoStockService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MovimientoStockController {
    
    private final MovimientoStockService movimientoService;
    
    @GetMapping
    public ResponseEntity<List<MovimientoStockDTO>> getAllMovimientos() {
        return ResponseEntity.ok(movimientoService.getAllMovimientos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MovimientoStockDTO> getMovimientoById(@PathVariable Long id) {
        return ResponseEntity.ok(movimientoService.getMovimientoById(id));
    }
    
    @PostMapping
    public ResponseEntity<MovimientoStockDTO> createMovimiento(@RequestBody MovimientoStockDTO movimientoDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movimientoService.createMovimiento(movimientoDTO));
    }
    
    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<MovimientoStockDTO>> getMovimientosByProducto(@PathVariable Long productoId) {
        return ResponseEntity.ok(movimientoService.getMovimientosByProducto(productoId));
    }
}