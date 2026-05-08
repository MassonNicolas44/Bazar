
package com.example.PruebaTecnicaBaza.service;

import com.example.PruebaTecnicaBaza.dto.ClienteDTO;
import java.util.List;

public interface IClienteService{
    
    List<ClienteDTO>traerClientes();
    ClienteDTO traerUnCliente(Long id_Cliente);
    ClienteDTO crearCliente(ClienteDTO clienteDto);
    ClienteDTO actualizarCliente(Long id_cliente,ClienteDTO clienteDto);
    void eliminarCliente(Long id_cliente);
    
}
