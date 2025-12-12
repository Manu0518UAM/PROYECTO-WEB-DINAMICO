package com.inventario.backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.inventario.backend.dto.ProductoDTO;
import com.inventario.backend.entity.Categoria;
import com.inventario.backend.entity.Producto;
import com.inventario.backend.repository.CategoriaRepository;
import com.inventario.backend.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    
    public List<ProductoDTO> getAllProductos() {
        return productoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ProductoDTO getProductoById(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        return convertToDTO(producto);
    }
    
    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        Producto producto = convertToEntity(productoDTO);
        producto = productoRepository.save(producto);
        return convertToDTO(producto);
    }
    
    public ProductoDTO updateProducto(Long id, ProductoDTO productoDTO) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        producto.setNombre(productoDTO.getNombre());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setStockActual(productoDTO.getStockActual());
        producto.setCategoriaId(productoDTO.getCategoriaId());
        producto = productoRepository.save(producto);
        return convertToDTO(producto);
    }
    
    public void deleteProducto(Long id) {
        productoRepository.deleteById(id);
    }
    
    public List<ProductoDTO> getProductosConBajoStock() {
        return productoRepository.findProductosConBajoStock().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private ProductoDTO convertToDTO(Producto producto) {
        String categoriaNombre = "";
        if (producto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(producto.getCategoriaId()).orElse(null);
            if (categoria != null) {
                categoriaNombre = categoria.getNombre();
            }
        }
        
        return new ProductoDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStockActual(),
                producto.getCategoriaId(),
                categoriaNombre
        );
    }
    
    private Producto convertToEntity(ProductoDTO dto) {
        return new Producto(
                dto.getId(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStockActual(),
                dto.getCategoriaId()
        );
    }
}