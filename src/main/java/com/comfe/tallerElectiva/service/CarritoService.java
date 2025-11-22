package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.model.CarritoDeCompras;
import com.comfe.tallerElectiva.model.Producto;
import com.comfe.tallerElectiva.model.Usuario;
import com.comfe.tallerElectiva.repository.CarritoDeComprasRepository;
import com.comfe.tallerElectiva.repository.ProductoRepository;
import com.comfe.tallerElectiva.repository.UsuarioRepository;
import com.comfe.tallerElectiva.utils.CalculadoraImpuestos;
import com.comfe.tallerElectiva.utils.StockValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    @Autowired
    private CarritoDeComprasRepository carritoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<CarritoDeCompras> findAll() {
        return carritoRepository.findAll();
    }

    public Optional<CarritoDeCompras> findById(Long id) {
        return carritoRepository.findById(id);
    }

    public List<CarritoDeCompras> findByUsuarioId(Long usuarioId) {
        return carritoRepository.findByUsuarioIdUsuario(usuarioId);
    }

    public Optional<CarritoDeCompras> findByIdAndUsuarioId(Long carritoId, Long usuarioId) {
        return carritoRepository.findByIdCarritoAndUsuarioIdUsuario(carritoId, usuarioId);
    }

    @Transactional
    public CarritoDeCompras crearCarrito(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        CarritoDeCompras carrito = new CarritoDeCompras();
        carrito.setUsuario(usuario);
        carrito.setSubtotal(0.0);
        carrito.setImpuestos(0.0);

        return carritoRepository.save(carrito);
    }

    @Transactional
    public CarritoDeCompras agregarProducto(Long carritoId, Long productoId, Long usuarioId) {
        CarritoDeCompras carrito = carritoRepository.findByIdCarritoAndUsuarioIdUsuario(carritoId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado o no pertenece al usuario"));

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Validar stock usando StockValidator
        if (!StockValidator.validarStockDisponible(producto.getStock(), 1)) {
            throw new RuntimeException("Producto sin stock disponible");
        }

        // Agregar producto al carrito
        carrito.getProductos().add(producto);

        // Calcular nuevos totales usando CalculadoraImpuestos
        double nuevoSubtotal = carrito.getSubtotal() + producto.getPrecio();
        carrito.setSubtotal(nuevoSubtotal);
        carrito.setImpuestos(CalculadoraImpuestos.calcularIVA(nuevoSubtotal));

        // Descontar stock del producto
        producto.setStock(StockValidator.calcularNuevoStock(producto.getStock(), 1));
        productoRepository.save(producto);

        return carritoRepository.save(carrito);
    }

    public double calcularTotalCarrito(Long carritoId) {
        return carritoRepository.findById(carritoId)
                .map(carrito -> CalculadoraImpuestos.calcularTotal(
                        carrito.getSubtotal(),
                        carrito.getImpuestos(),
                        0.0)) // Sin envío por ahora
                .orElse(0.0);
    }

    public CarritoDeCompras save(CarritoDeCompras carrito) {
        return carritoRepository.save(carrito);
    }

    public void deleteById(Long id) {
        carritoRepository.deleteById(id);
    }
}