
package com.example.PruebaTecnicaBaza.service;

import com.example.PruebaTecnicaBaza.dto.ClienteDTO;
import com.example.PruebaTecnicaBaza.exception.NotFoundException;
import com.example.PruebaTecnicaBaza.mapper.Mapper;
import com.example.PruebaTecnicaBaza.model.Cliente;
import com.example.PruebaTecnicaBaza.repository.ClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService implements IClienteService{

    @Autowired
    private ClienteRepository clienteRepo;

    @Override
    public List<ClienteDTO> traerClientes() {
        return clienteRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ClienteDTO traerUnCliente(Long id_Cliente) {
        //Buscar si existe el cliente
        Cliente cliente=clienteRepo.findById(id_Cliente).orElseThrow(()-> new NotFoundException("Cliente no encontrado"));
        
        return Mapper.toDTO(cliente);
    }

    @Override
    public ClienteDTO crearCliente(ClienteDTO clienteDto) {
        
        Cliente cliente=Cliente.builder()
                .id_cliente(clienteDto.getId_cliente())
                .nombre(clienteDto.getNombre())
                .apellido(clienteDto.getApellido())
                .dni(clienteDto.getDni())
                .build();
        
        return Mapper.toDTO(clienteRepo.save(cliente));
        
    }

    @Override
    public ClienteDTO actualizarCliente(Long id_cliente, ClienteDTO clienteDto) {
        //Buscar si existe el cliente
        Cliente cliente=clienteRepo.findById(id_cliente).orElseThrow(()->new NotFoundException("Cliente no encontrado"));
        //Seteamos los nuevos valores
        cliente.setNombre(clienteDto.getNombre());
        cliente.setApellido(clienteDto.getApellido());
        cliente.setDni(clienteDto.getDni());
        
        return Mapper.toDTO(clienteRepo.save(cliente));
        
    }

    @Override
    public void eliminarCliente(Long id_cliente) {
        //Buscar si existe el cliente buscado
        if(!clienteRepo.existsById(id_cliente)){
            throw new NotFoundException("Cliente no encontrado"); 
        }
        //Borramos al cliente
        clienteRepo.deleteById(id_cliente);
    }


    



    
}
