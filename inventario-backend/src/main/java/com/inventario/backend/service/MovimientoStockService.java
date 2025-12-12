package com.inventario.backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventario.backend.dto.MovimientoStockDTO;
import com.inventario.backend.entity.MovimientoStock;
import com.inventario.backend.entity.Producto;
import com.inventario.backend.repository.MovimientoStockRepository;
import com.inventario.backend.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimientoStockService {
    
    private final MovimientoStockRepository movimientoRepository;
    private final ProductoRepository productoRepository;
    
    public List<MovimientoStockDTO> getAllMovimientos() {
        return movimientoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MovimientoStockDTO getMovimientoById(Long id) {
        MovimientoStock movimiento = movimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento no encontrado"));
        return convertToDTO(movimiento);
    }
    
    @Transactional
    public MovimientoStockDTO createMovimiento(MovimientoStockDTO movimientoDTO) {
        // Obtener el producto
        Producto producto = productoRepository.findById(movimientoDTO.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        
        // Actualizar stock según el tipo de movimiento
        if ("ENTRADA".equals(movimientoDTO.getTipo())) {
            producto.setStockActual(producto.getStockActual() + movimientoDTO.getCantidad());
        } else if ("SALIDA".equals(movimientoDTO.getTipo())) {
            if (producto.getStockActual() < movimientoDTO.getCantidad()) {
                throw new RuntimeException("Stock insuficiente");
            }
            producto.setStockActual(producto.getStockActual() - movimientoDTO.getCantidad());
        }
        
        productoRepository.save(producto);
        
        // Guardar el movimiento
        MovimientoStock movimiento = convertToEntity(movimientoDTO);
        movimiento = movimientoRepository.save(movimiento);
        
        return convertToDTO(movimiento);
    }
    
    public List<MovimientoStockDTO> getMovimientosByProducto(Long productoId) {
        return movimientoRepository.findByProductoIdOrderByFechaDesc(productoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private MovimientoStockDTO convertToDTO(MovimientoStock movimiento) {
        String productoNombre = "";
        Producto producto = productoRepository.findById(movimiento.getProductoId()).orElse(null);
        if (producto != null) {
            productoNombre = producto.getNombre();
        }
        
        return new MovimientoStockDTO(
                movimiento.getId(),
                movimiento.getProductoId(),
                productoNombre,
                movimiento.getTipo(),
                movimiento.getCantidad(),
                movimiento.getFecha(),
                movimiento.getObservaciones()
        );
    }
    
    private MovimientoStock convertToEntity(MovimientoStockDTO dto) {
        return new MovimientoStock(
                dto.getId(),
                dto.getProductoId(),
                dto.getTipo(),
                dto.getCantidad(),
                dto.getFecha(),
                dto.getObservaciones()
        );
    }
}