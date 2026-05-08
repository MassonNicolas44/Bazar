package com.example.PruebaTecnicaBaza.controller;

import com.example.PruebaTecnicaBaza.dto.ClienteDTO;
import com.example.PruebaTecnicaBaza.service.IClienteService;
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

@RequestMapping("/clientes")
@RestController
public class ClienteController {
    
    @Autowired
    private IClienteService clienteServ;
    
    //Obtener todos los clientes
    @GetMapping
    public ResponseEntity <List<ClienteDTO>> traerClientes(){
        return ResponseEntity.ok(clienteServ.traerClientes());
    }

    //Obtener un cliente en particular
    @GetMapping("/{id_cliente}")
    public ResponseEntity <ClienteDTO> traerCliente(@PathVariable Long id_cliente){
        return ResponseEntity.ok(clienteServ.traerUnCliente(id_cliente));
    }

    //Alta de un cliente
    @PostMapping("/crear")    
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody ClienteDTO clienteDTO){
    
        return ResponseEntity.ok(clienteServ.crearCliente(clienteDTO));
    }

    //Modificar un cliente
    @PutMapping("/editar/{id_cliente}")
    public ResponseEntity<ClienteDTO> actualizarCliente(@PathVariable Long id_cliente,
                                                        @RequestBody ClienteDTO cliente){
        return ResponseEntity.ok(clienteServ.actualizarCliente(id_cliente, cliente));
    }

    //Eliminar un cliente
    @DeleteMapping("/eliminar/{id_cliente}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id_cliente){
        clienteServ.eliminarCliente(id_cliente);
        return ResponseEntity.noContent().build();
    }
    
}
