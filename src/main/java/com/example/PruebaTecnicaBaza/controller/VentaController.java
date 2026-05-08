
package com.example.PruebaTecnicaBaza.controller;

import com.example.PruebaTecnicaBaza.dto.MayorVentaDTO;
import com.example.PruebaTecnicaBaza.dto.ResumenVentaDTO;
import com.example.PruebaTecnicaBaza.dto.VentaDTO;
import com.example.PruebaTecnicaBaza.service.IVentaService;
import java.time.LocalDate;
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

@RequestMapping("/ventas")
@RestController
public class VentaController {
    
    @Autowired
    private IVentaService ventaServ;

    //Obtener todas las ventas
    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas(){
        return ResponseEntity.ok(ventaServ.traerVentas());
    }

    //Obtener una venta en particular
    @GetMapping("/{codigo_venta}")
    public ResponseEntity<VentaDTO> traerUnaVenta(@PathVariable Long codigo_venta){
        return ResponseEntity.ok(ventaServ.traerUnaVenta(codigo_venta));
    }

    //Alta de una venta
    @PostMapping("/crear")
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO venta){
        return ResponseEntity.ok(ventaServ.crearVenta(venta));
    }

    //Modificar una venta
    @PutMapping("/editar/{codigo_venta}")
    public ResponseEntity<VentaDTO> actualizarVenta(@PathVariable Long codigo_venta,
                                                    @RequestBody VentaDTO venta){
        return ResponseEntity.ok(ventaServ.actualizarVenta(codigo_venta, venta));
    }

    //Eliminar una venta
    @DeleteMapping("/eliminar/{codigo_venta}")
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long codigo_venta){
        ventaServ.eliminarVenta(codigo_venta);
        return ResponseEntity.noContent().build();
    }

    //Lista de prodcutos de una venta
    @GetMapping("/productos/{codigo_venta}")
    public ResponseEntity<List<VentaDTO>> productosUnaVenta(@PathVariable Long codigo_venta){
        return ResponseEntity.ok(ventaServ.productoVenta(codigo_venta));
    }

    //Ventas de un dia en particular
    @GetMapping("/fecha/{fecha_venta}")
    public ResponseEntity<ResumenVentaDTO> fechaVenta(@PathVariable LocalDate fecha_venta){
        return ResponseEntity.ok(ventaServ.fechaVentaUnDia(fecha_venta));
    }

    //Venta con mayor monto
    @GetMapping("/mayor_venta")
    public ResponseEntity<MayorVentaDTO> mayorVenta(){
        return ResponseEntity.ok(ventaServ.mayorVenta());
    }
    
}
