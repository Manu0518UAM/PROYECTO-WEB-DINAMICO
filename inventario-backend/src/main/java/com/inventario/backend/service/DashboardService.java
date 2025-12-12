package com.inventario.backend.service;

import org.springframework.stereotype.Service;

import com.inventario.backend.dto.DashboardDTO;
import com.inventario.backend.repository.CategoriaRepository;
import com.inventario.backend.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {
    
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    
    public DashboardDTO getDashboardData() {
        Long totalProductos = productoRepository.count();
        Long totalCategorias = categoriaRepository.count();
        Long productosConBajoStock = (long) productoRepository.findProductosConBajoStock().size();
        Double valorTotal = productoRepository.calcularValorTotalInventario();
        
        if (valorTotal == null) {
            valorTotal = 0.0;
        }
        
        return new DashboardDTO(
                totalProductos,
                totalCategorias,
                productosConBajoStock,
                valorTotal
        );
    }
}