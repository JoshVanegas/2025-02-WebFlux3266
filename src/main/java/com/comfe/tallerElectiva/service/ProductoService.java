package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.model.Producto;
import com.comfe.tallerElectiva.repository.ProductoRepository;
import com.comfe.tallerElectiva.utils.Normalize;
import com.comfe.tallerElectiva.utils.StockValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public Optional<Producto> findById(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> findByStockBajo(int maxStock) {
        return productoRepository.findByStockLessThan(maxStock);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        String nombreNormalizado = Normalize.normalizar(nombre);
        return productoRepository.findAll().stream()
                .filter(producto -> Normalize.normalizar(producto.getNombre()).contains(nombreNormalizado))
                .collect(Collectors.toList());
    }

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }

    public Producto updateStock(Long id, int nuevoStock) {
        Optional<Producto> productoOpt = productoRepository.findById(id);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();

            // Validar stock
            if (!StockValidator.validarStockDisponible(nuevoStock, 0)) {
                throw new RuntimeException("Stock no válido");
            }

            producto.setStock(nuevoStock);
            return productoRepository.save(producto);
        }
        return null;
    }

    public String obtenerEstadoStock(Long productoId) {
        return productoRepository.findById(productoId)
                .map(producto -> StockValidator.obtenerEstadoStock(producto.getStock()))
                .orElse("NO_ENCONTRADO");
    }
}
