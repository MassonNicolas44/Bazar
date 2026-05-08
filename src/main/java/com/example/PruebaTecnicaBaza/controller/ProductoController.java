package com.example.PruebaTecnicaBaza.controller;

import com.example.PruebaTecnicaBaza.dto.ProductoDTO;
import com.example.PruebaTecnicaBaza.service.IProductoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/productos")
@RestController
public class ProductoController {

    @Autowired
    private IProductoService productoServ;

    //Obtener todos los productos
    @GetMapping
    public ResponseEntity <List<ProductoDTO>> traerProductos(){
        return ResponseEntity.ok(productoServ.traerProductos());
    }

    //Obtener un producto en particular
    @GetMapping("/{codigo_producto}")
    public ResponseEntity <ProductoDTO> traerUnProducto(@PathVariable Long codigo_producto){
        return ResponseEntity.ok(productoServ.traerUnProducto(codigo_producto));
    }

    //Modificar un producto en particular
    @PutMapping("/editar/{codigo_producto}")
    public ResponseEntity<ProductoDTO> actualizarProducto(@PathVariable Long codigo_producto,
                                                          @RequestBody ProductoDTO producto){
        return ResponseEntity.ok(productoServ.actualizarProducto(codigo_producto, producto));
    }

    //Alta de un producto
    @PostMapping("/crear")
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO producto){
        return ResponseEntity.ok(productoServ.crearProducto(producto));
    }

    //Eliminar un producto
    @DeleteMapping("/eliminar/{codigo_producto}")
    public ResponseEntity <Void> eliminarProducto(@PathVariable Long codigo_producto){
        productoServ.eliminarProducto(codigo_producto);
        return ResponseEntity.noContent().build();
    }

    //Productos en stock critico (cantidad_disponible < 5)
    @GetMapping("/falta_Stock")
    public ResponseEntity<List<ProductoDTO>> falta_stock(){
        return ResponseEntity.ok(productoServ.faltaStock());
    }
    
}
