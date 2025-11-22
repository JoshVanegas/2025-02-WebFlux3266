package com.comfe.tallerElectiva.controller;

import com.comfe.tallerElectiva.dtos.UsuarioDTO;
import com.comfe.tallerElectiva.model.Usuario;
import com.comfe.tallerElectiva.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    private UsuarioDTO convertToDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreoElectronico(),
                usuario.getDireccion(),
                usuario.getMetodoDePago()
        );
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioDTO> registrarUsuario(@RequestBody Usuario usuario) {
        if (usuarioService.existsByCorreo(usuario.getCorreoElectronico())) {
            return ResponseEntity.badRequest().build();
        }
        Usuario usuarioGuardado = usuarioService.save(usuario);
        return ResponseEntity.ok(convertToDTO(usuarioGuardado));
    }

    @GetMapping
    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> getUsuarioById(@PathVariable Long id) {
        return usuarioService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}