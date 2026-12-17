
package com.example.Bazar.mapper;

import com.example.Bazar.dto.ClienteDTO;
import com.example.Bazar.dto.DetalleProductoDTO;

import com.example.Bazar.dto.ProductoDTO;
import com.example.Bazar.dto.VentaDTO;
import com.example.Bazar.model.Cliente;
import com.example.Bazar.model.Producto;
import com.example.Bazar.model.Venta;
import java.util.stream.Collectors;

public class Mapper {
    
     //Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p) {
        if (p == null) return null;

        return ProductoDTO.builder()
                .codigo_producto(p.getCodigo_producto())
                .nombre(p.getNombre())
                .marca(p.getMarca())
                .costo(p.getCosto())
                .cantidad_disponible(p.getCantidad_disponible())
                .build();
    }
    
    //Mapeo de Cliente a ClieteDTO
    public static ClienteDTO toDTO(Cliente c) {
        if (c == null) return null;

        return ClienteDTO.builder()
                .id_cliente(c.getId_cliente())
                .nombre(c.getNombre())
                .apellido(c.getApellido())
                .dni(c.getDni())
                .build();
    }
    
    //Mapeo de Venta a VentaDTO
    public static VentaDTO toDTO(Venta v) {
        if (v == null) return null;
        
        var detalle=v.getListaProductos().stream().map(det->DetalleProductoDTO.builder()
        .id(det.getProducto().getCodigo_producto())
        .nombreProducto(det.getProducto().getNombre())
        .cantProducto(det.getCantidad_producto())
        .precio(det.getPrecio())
        .subtotal(det.getCantidad_producto()*det.getPrecio())
        .build()
        ).collect(Collectors.toList());
     
        var total = detalle.stream()
        .map(DetalleProductoDTO::getSubtotal)
        .reduce(0.0, Double::sum);
        
        
        return VentaDTO.builder()
                .codigo_venta(v.getCodigo_venta())
                .fecha_venta(v.getFecha_venta())
                .total(total)
                .listaProductos(detalle)
                .unCliente(v.getUnCliente())
                .build();
       
        
    }
        
}