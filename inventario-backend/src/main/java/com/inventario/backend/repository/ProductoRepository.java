package com.inventario.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inventario.backend.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoriaId(Long categoriaId);
    
    @Query("SELECT p FROM Producto p WHERE p.stockActual < 10")
    List<Producto> findProductosConBajoStock();
    
    @Query("SELECT SUM(p.precio * p.stockActual) FROM Producto p")
    Double calcularValorTotalInventario();
}