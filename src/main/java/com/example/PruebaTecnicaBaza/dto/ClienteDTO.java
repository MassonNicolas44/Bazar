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
public class ClienteDTO {
    
    private Long id_cliente;
    private String nombre;
    private String apellido;
    private String dni;
    
}
