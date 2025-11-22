package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.model.CarritoDeCompras;
import com.comfe.tallerElectiva.model.OrdenDeCompra;
import com.comfe.tallerElectiva.repository.OrdenDeCompraRepository;
import com.comfe.tallerElectiva.utils.CalculadoraImpuestos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrdenCompraService {

    @Autowired
    private OrdenDeCompraRepository ordenRepository;

    public List<OrdenDeCompra> findAll() {
        return ordenRepository.findAll();
    }

    public Optional<OrdenDeCompra> findById(Long id) {
        return ordenRepository.findById(id);
    }

    public List<OrdenDeCompra> findByUsuarioId(Long usuarioId) {
        return ordenRepository.findByUsuarioIdUsuario(usuarioId);
    }

    public OrdenDeCompra crearDesdeCarrito(CarritoDeCompras carrito) {
        OrdenDeCompra orden = new OrdenDeCompra();
        orden.setUsuario(carrito.getUsuario());
        orden.setProductos(carrito.getProductos());
        orden.setSubtotal(carrito.getSubtotal());
        orden.setImpuestos(carrito.getImpuestos());

        // Calcular envío y total usando CalculadoraImpuestos
        double envio = CalculadoraImpuestos.calcularEnvio(carrito.getSubtotal(), carrito.getUsuario().getDireccion());
        orden.setEnvio(envio);
        orden.setTotal(CalculadoraImpuestos.calcularTotal(carrito.getSubtotal(), carrito.getImpuestos(), envio));

        return ordenRepository.save(orden);
    }

    public OrdenDeCompra save(OrdenDeCompra orden) {
        return ordenRepository.save(orden);
    }

    public void deleteById(Long id) {
        ordenRepository.deleteById(id);
    }
}