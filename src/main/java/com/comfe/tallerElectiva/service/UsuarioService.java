package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.dtos.UsuarioDTO;
import com.comfe.tallerElectiva.model.Usuario;
import com.comfe.tallerElectiva.repository.UsuarioRepository;
import com.comfe.tallerElectiva.utils.EmailValidator;
import com.comfe.tallerElectiva.utils.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioMapper usuarioMapper;

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public List<UsuarioDTO> findAllDTO() {
        return usuarioRepository.findAll().stream()
                .map(usuarioMapper::convertirAUsuarioDTO)
                .collect(java.util.stream.Collectors.toList());
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return usuarioRepository.findByCorreoElectronico(correo);
    }

    public Usuario save(Usuario usuario) {
        // Validar email antes de guardar
        if (!EmailValidator.esEmailValido(usuario.getCorreoElectronico())) {
            throw new RuntimeException("Email no válido");
        }

        // Encriptar contraseña
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    }

    public void deleteById(Long id) {
        usuarioRepository.deleteById(id);
    }

    public boolean existsByCorreo(String correo) {
        return usuarioRepository.existsByCorreoElectronico(correo);
    }
}