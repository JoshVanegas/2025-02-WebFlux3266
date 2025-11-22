package com.comfe.tallerElectiva.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioDTO {
    private Long idComentario;
    private Long productoId;
    private Long usuarioId;
    private String comentario;
    private String fecha;
    private String usuarioNombre; // Para mostrar en frontend
    private String productoNombre; // Para mostrar en frontend
}