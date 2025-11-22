package com.comfe.tallerElectiva.controller;

import com.comfe.tallerElectiva.dtos.ProductoDTO;
import com.comfe.tallerElectiva.model.Producto;
import com.comfe.tallerElectiva.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    private ProductoDTO convertToDTO(Producto producto) {
        return new ProductoDTO(
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock()
        );
    }

    @GetMapping("/stock-bajo/{maxStock}")
    public List<ProductoDTO> getProductosStockBajo(@PathVariable int maxStock) {
        return productoService.findByStockBajo(maxStock).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping
    public List<ProductoDTO> getAllProductos() {
        return productoService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getProductoById(@PathVariable Long id) {
        return productoService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/{nombre}")
    public List<ProductoDTO> buscarProductos(@PathVariable String nombre) {
        return productoService.buscarPorNombre(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}/estado-stock")
    public ResponseEntity<String> getEstadoStock(@PathVariable Long id) {
        String estado = productoService.obtenerEstadoStock(id);
        return ResponseEntity.ok(estado);
    }
}