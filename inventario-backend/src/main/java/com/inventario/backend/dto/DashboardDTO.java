package com.inventario.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
    private Long totalProductos;
    private Long totalCategorias;
    private Long productosConBajoStock;
    private Double valorTotalInventario;
}