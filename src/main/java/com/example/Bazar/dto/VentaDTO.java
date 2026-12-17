
package com.example.Bazar.dto;


import com.example.Bazar.model.Cliente;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaDTO {

    private Long codigo_venta;
    private LocalDate fecha_venta;
    private Double total;
    
    private List<DetalleProductoDTO> listaProductos;
    
    private Cliente unCliente;
    
    
}
