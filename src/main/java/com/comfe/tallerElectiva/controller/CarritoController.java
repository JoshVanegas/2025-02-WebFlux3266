package com.comfe.tallerElectiva.controller;

import com.comfe.tallerElectiva.dtos.CarritoDTO;
import com.comfe.tallerElectiva.model.CarritoDeCompras;
import com.comfe.tallerElectiva.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/carritos")
@CrossOrigin(origins = "*")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    private CarritoDTO convertToDTO(CarritoDeCompras carrito) {
        List<Long> productosIds = carrito.getProductos().stream()
                .map(producto -> producto.getIdProducto())
                .collect(Collectors.toList());

        return new CarritoDTO(
                carrito.getIdCarrito(),
                carrito.getUsuario().getIdUsuario(),
                productosIds,
                carrito.getSubtotal(),
                carrito.getImpuestos()
        );
    }

    @PostMapping
    public ResponseEntity<CarritoDTO> crearCarrito(@AuthenticationPrincipal UserDetails userDetails) {
        Long usuarioId = 1L; // Temporal - lo implementaremos después
        CarritoDeCompras carrito = carritoService.crearCarrito(usuarioId);
        return ResponseEntity.ok(convertToDTO(carrito));
    }

    @GetMapping("/{idCarrito}")
    public ResponseEntity<CarritoDTO> getCarrito(
            @PathVariable Long idCarrito,
            @AuthenticationPrincipal UserDetails userDetails) {

        Long usuarioId = 1L; // Temporal
        return carritoService.findByIdAndUsuarioId(idCarrito, usuarioId)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{idCarrito}/productos/{idProducto}")
    public ResponseEntity<CarritoDTO> agregarProducto(
            @PathVariable Long idCarrito,
            @PathVariable Long idProducto,
            @AuthenticationPrincipal UserDetails userDetails) {

        Long usuarioId = 1L; // Temporal
        try {
            CarritoDeCompras carrito = carritoService.agregarProducto(idCarrito, idProducto, usuarioId);
            return ResponseEntity.ok(convertToDTO(carrito));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<CarritoDTO> getCarritosByUsuario(@PathVariable Long usuarioId) {
        return carritoService.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{idCarrito}/total")
    public ResponseEntity<Double> getTotalCarrito(@PathVariable Long idCarrito) {
        double total = carritoService.calcularTotalCarrito(idCarrito);
        return ResponseEntity.ok(total);
    }
}