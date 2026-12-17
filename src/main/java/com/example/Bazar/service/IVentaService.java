
package com.example.Bazar.service;

import com.example.Bazar.dto.MayorVentaDTO;
import com.example.Bazar.dto.ResumenVentaDTO;
import com.example.Bazar.dto.VentaDTO;
import java.time.LocalDate;
import java.util.List;


public interface IVentaService {
    
    List<VentaDTO> traerVentas();
    VentaDTO traerUnaVenta(Long codigo_venta);
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(Long codigo_venta , VentaDTO ventaDto);
    void eliminarVenta(Long codigo_venta);
    
    List<VentaDTO> productoVenta(Long codigo_venta);
    
    ResumenVentaDTO fechaVentaUnDia (LocalDate fecha_Venta);
    
    MayorVentaDTO mayorVenta();
    
}
