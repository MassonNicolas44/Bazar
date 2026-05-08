
package com.example.PruebaTecnicaBaza.service;

import com.example.PruebaTecnicaBaza.dto.ProductoDTO;
import com.example.PruebaTecnicaBaza.exception.NotFoundException;
import com.example.PruebaTecnicaBaza.mapper.Mapper;
import com.example.PruebaTecnicaBaza.model.Producto;
import com.example.PruebaTecnicaBaza.repository.ProductoRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepository productoRepo;
    
    @Override
    public List<ProductoDTO> traerProductos() {
        return productoRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO traerUnProducto(Long codigo_producto) {
        //Buscar si existe el producto
        Producto producto = productoRepo.findById(codigo_producto)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        
        return Mapper.toDTO(producto);
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {
        
        Producto producto=Producto.builder()
                .codigo_producto(productoDto.getCodigo_producto())
                .nombre(productoDto.getNombre())
                .marca(productoDto.getMarca())
                .costo(productoDto.getCosto())
                .cantidad_disponible(productoDto.getCantidad_disponible())
                .build();
        
        return Mapper.toDTO(productoRepo.save(producto));
    }

    @Override
    public ProductoDTO actualizarProducto(Long codigo_producto, ProductoDTO productoDto) {
        //Buscar si existe el producto
        Producto producto=productoRepo.findById(codigo_producto)
            .orElseThrow(()->new NotFoundException("Producto no encontado"));
        //Seteamos los nuevos valores
        producto.setNombre(productoDto.getNombre());
        producto.setMarca(productoDto.getMarca());
        producto.setCosto(productoDto.getCosto());
        producto.setCantidad_disponible(productoDto.getCantidad_disponible());

        return Mapper.toDTO(productoRepo.save(producto));
    
    }

    @Override
    public void eliminarProducto(Long codigo_producto) {
        //Buscar si existe el producto buscado
        if(!productoRepo.existsById(codigo_producto)){
            throw new NotFoundException("Producto no encontrado");
        }
        //Borramos el producto
        productoRepo.deleteById(codigo_producto);

    }

    @Override
    public List<ProductoDTO> faltaStock() {
        List<Producto> listaProducto=productoRepo.findAll();
        List<ProductoDTO> listaProductoDTO=new ArrayList<>();
        
        ProductoDTO lpDTO;
        
        for(Producto lp:listaProducto){
            if(lp.getCantidad_disponible()<5){
                lpDTO=Mapper.toDTO(lp);
                listaProductoDTO.add(lpDTO);
            }
        }
        
        return listaProductoDTO;
    }
    
}
