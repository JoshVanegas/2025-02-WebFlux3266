package com.comfe.tallerElectiva.utils;

import com.comfe.tallerElectiva.dtos.UsuarioDTO;
import com.comfe.tallerElectiva.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioDTO convertirAUsuarioDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreoElectronico(),
                usuario.getDireccion(),
                usuario.getMetodoDePago()
        );
    }

    public Usuario convertirAUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioDTO.getNombre());
        usuario.setCorreoElectronico(usuarioDTO.getCorreoElectronico());
        usuario.setDireccion(usuarioDTO.getDireccion());
        usuario.setMetodoDePago(usuarioDTO.getMetodoDePago());
        return usuario;
    }
}
