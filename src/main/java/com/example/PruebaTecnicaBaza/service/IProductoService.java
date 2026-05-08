
package com.example.PruebaTecnicaBaza.service;

import com.example.PruebaTecnicaBaza.dto.ProductoDTO;
import java.util.List;

public interface IProductoService {
    
    List<ProductoDTO> traerProductos();
    ProductoDTO traerUnProducto(Long codigo_producto);
    ProductoDTO crearProducto(ProductoDTO productoDto);
    ProductoDTO actualizarProducto(Long codigo_producto , ProductoDTO productoDto);
    void eliminarProducto(Long codigo_producto);
    
    List<ProductoDTO> faltaStock();
    
}
