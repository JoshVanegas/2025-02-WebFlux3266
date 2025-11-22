package com.comfe.tallerElectiva.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarritoDTO {
    private Long idCarrito;
    private Long usuarioId;
    private List<Long> productosIds;
    private double subtotal;
    private double impuestos;
}