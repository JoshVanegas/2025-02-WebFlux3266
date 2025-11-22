package com.comfe.tallerElectiva.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenCompraDTO {
    private Long idOrden;
    private Long usuarioId;
    private List<Long> productosIds;
    private double subtotal;
    private double impuestos;
    private double envio;
    private double total;
}