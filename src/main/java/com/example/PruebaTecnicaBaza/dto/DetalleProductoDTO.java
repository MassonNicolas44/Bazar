package com.example.PruebaTecnicaBaza.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class DetalleProductoDTO {
    
    private Long id;
    private String nombreProducto;
    private Double cantProducto;
    private Double precio;
    private Double subtotal;
}
