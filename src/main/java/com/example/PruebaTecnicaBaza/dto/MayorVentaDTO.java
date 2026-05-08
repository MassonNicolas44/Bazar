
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
public class MayorVentaDTO {
    
    private Long codigo_venta;
    private Double total_venta;          
    private Integer cantidad_productos;
    private String nombreCliente;
    private String apellidoCliente;

}

