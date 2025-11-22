package com.comfe.tallerElectiva.controller;

import com.comfe.tallerElectiva.dtos.OrdenCompraDTO;
import com.comfe.tallerElectiva.model.OrdenDeCompra;
import com.comfe.tallerElectiva.service.OrdenCompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
public class OrdenCompraController {

    @Autowired
    private OrdenCompraService ordenService;

    private OrdenCompraDTO convertToDTO(OrdenDeCompra orden) {
        List<Long> productosIds = orden.getProductos().stream()
                .map(producto -> producto.getIdProducto())
                .collect(Collectors.toList());

        return new OrdenCompraDTO(
                orden.getIdOrden(),
                orden.getUsuario().getIdUsuario(),
                productosIds,
                orden.getSubtotal(),
                orden.getImpuestos(),
                orden.getEnvio(),
                orden.getTotal()
        );
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<OrdenCompraDTO> getOrdenesByUsuario(@PathVariable Long usuarioId) {
        return ordenService.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompraDTO> getOrdenById(@PathVariable Long id) {
        return ordenService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrdenCompraDTO> crearOrden(
            @RequestBody OrdenDeCompra orden,
            @AuthenticationPrincipal UserDetails userDetails) {

        OrdenDeCompra ordenGuardada = ordenService.save(orden);
        return ResponseEntity.ok(convertToDTO(ordenGuardada));
    }

    @GetMapping
    public List<OrdenCompraDTO> getAllOrdenes() {
        return ordenService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}