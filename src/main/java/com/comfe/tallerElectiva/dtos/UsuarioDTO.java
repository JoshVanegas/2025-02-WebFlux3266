package com.comfe.tallerElectiva.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Long idUsuario;
    private String nombre;
    private String correoElectronico;
    private String direccion;
    private String metodoDePago;
    // Sin contraseña por seguridad
}