package com.comfe.tallerElectiva.controller;

import com.comfe.tallerElectiva.dtos.ComentarioDTO;
import com.comfe.tallerElectiva.model.Comentario;
import com.comfe.tallerElectiva.service.ComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comentarios")
@CrossOrigin(origins = "*")
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    private ComentarioDTO convertToDTO(Comentario comentario) {
        return new ComentarioDTO(
                comentario.getIdComentario(),
                comentario.getProducto().getIdProducto(),
                comentario.getUsuario().getIdUsuario(),
                comentario.getComentario(),
                comentario.getFecha(),
                comentario.getUsuario().getNombre(),
                comentario.getProducto().getNombre()
        );
    }

    @GetMapping("/desde-fecha/{fecha}")
    public List<ComentarioDTO> getComentariosDesdeFecha(@PathVariable String fecha) {
        return comentarioService.findByFechaDesde(fecha).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping
    public List<ComentarioDTO> getAllComentarios() {
        return comentarioService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/producto/{productoId}")
    public List<ComentarioDTO> getComentariosByProducto(@PathVariable Long productoId) {
        return comentarioService.findByProductoId(productoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<ComentarioDTO> getComentariosByUsuario(@PathVariable Long usuarioId) {
        return comentarioService.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<ComentarioDTO> crearComentario(@RequestBody Comentario comentario) {
        try {
            Comentario comentarioGuardado = comentarioService.save(comentario);
            return ResponseEntity.ok(convertToDTO(comentarioGuardado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}