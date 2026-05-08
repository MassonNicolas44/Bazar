
package com.example.PruebaTecnicaBaza.service;

import com.example.PruebaTecnicaBaza.dto.DetalleProductoDTO;
import com.example.PruebaTecnicaBaza.dto.MayorVentaDTO;
import com.example.PruebaTecnicaBaza.dto.ResumenVentaDTO;
import com.example.PruebaTecnicaBaza.dto.VentaDTO;
import com.example.PruebaTecnicaBaza.exception.NotFoundException;
import com.example.PruebaTecnicaBaza.mapper.Mapper;
import com.example.PruebaTecnicaBaza.model.Cliente;
import com.example.PruebaTecnicaBaza.model.DetalleProducto;
import com.example.PruebaTecnicaBaza.model.Producto;
import com.example.PruebaTecnicaBaza.model.Venta;
import com.example.PruebaTecnicaBaza.repository.ClienteRepository;
import com.example.PruebaTecnicaBaza.repository.ProductoRepository;
import com.example.PruebaTecnicaBaza.repository.VentaRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VentaService implements IVentaService{

    @Autowired
    private VentaRepository ventaRepo;
    
    @Autowired
    private ClienteRepository clienteRepo;
    
    @Autowired
    private ProductoRepository productoRepo;
    
    @Override
    public List<VentaDTO> traerVentas() {
        //Traemos la lista de la BD
        List<Venta> listaVenta=ventaRepo.findAll();
        //Creamos una nueva lista para pasar la lista de la BD a DTO
        List<VentaDTO> listaVentaDTO=new ArrayList<>();
        //Inicializamos la lista de DTO
        VentaDTO ventaDTO;
        for(Venta v:listaVenta){
            //Pasamos cada venta(BD) a ventaDTO(DTO)
            ventaDTO=Mapper.toDTO(v);
            listaVentaDTO.add(ventaDTO);
        }
        
        return listaVentaDTO;
    }

    @Override
    public VentaDTO traerUnaVenta(Long codigo_venta) {
        //Buscar si existe una venta
        Venta salida=ventaRepo.findById(codigo_venta).orElseThrow(()->new NotFoundException("Venta no encontrada"));
        
        return Mapper.toDTO(salida);
    }    
    
    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        //Verificamos que los datos ingresados esten completos
        if(ventaDto==null){
            throw new NotFoundException("Debe incluir una venta");
        }
        //Verificamos que la fecha no sea nulla
        if(ventaDto.getFecha_venta()==null){
            throw new NotFoundException("Debe incluir una fecha");
        }
        //Verificamos que almenos exista un producto en la lista
        if(ventaDto.getListaProductos()==null){
            throw new NotFoundException("Debe incluir al menos un producto");
        }
        //Verificamos que se haya ingresado un cliente
        if(ventaDto.getUnCliente()==null){
            throw new NotFoundException("Debe incluir el cliente de la venta");
        }
        //Buscamos en la BD el cliente ingresado
        Cliente cliente=clienteRepo.findById(ventaDto.getUnCliente().getId_cliente()).orElse(null);
        //Verificamos que el cliente exista
        if(cliente==null){
            throw new NotFoundException("Cliente no encontrado");
        }
        
        Venta venta=new Venta();
        venta.setFecha_venta(ventaDto.getFecha_venta());
        venta.setUnCliente(cliente);
        //Creamos una lista para guardar los detalles de los productos
        List<DetalleProducto> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        //Recorremos la lista de productos ingresada
        for (DetalleProductoDTO detalleProductoDTO : ventaDto.getListaProductos()) {
            //Buscar producto por id (tu detalleProductoDTO usa id como id de producto)
            Producto producto = productoRepo.findByNombre(detalleProductoDTO.getNombreProducto()).orElse(null);
            //Verificamos que el producto ingresado exista
            if (producto == null)
            {throw new RuntimeException("Producto no encontrado: " + detalleProductoDTO.getNombreProducto());}

            //Creamos cada detalle de producto de cada venta
            DetalleProducto detalleVenta = new DetalleProducto();
            detalleVenta.setProducto(producto);
            
            //Comprobacion de la disponiblidad de productos
            if(detalleProductoDTO.getCantProducto()<=producto.getCantidad_disponible()){
                detalleVenta.setCantidad_producto(detalleProductoDTO.getCantProducto());
                producto.setCantidad_disponible(producto.getCantidad_disponible()-detalleProductoDTO.getCantProducto());
            }else{
                throw new RuntimeException("Ingrese una cantidad menor a la disponible. Disponible: " + producto.getCantidad_disponible());
            }

            detalleVenta.setPrecio(producto.getCosto());
            detalleVenta.setVenta(venta);

            //Agregamos a la lista de detalle de productos creada anteriormente, los detalles de cada reiteracion
            detalles.add(detalleVenta);

            totalCalculado = totalCalculado+(producto.getCosto()*detalleProductoDTO.getCantProducto());
        }
        //Seteamos la lista guardad
        venta.setListaProductos(detalles);
        venta.setTotal(totalCalculado);
        //Guardamos la venta en la BD
        venta= ventaRepo.save(venta);
        
        return Mapper.toDTO(venta);
    }

    @Override
    public VentaDTO actualizarVenta(Long codigo_venta, VentaDTO ventaDto) {
        //Buscar si existe la venta buscada
        Venta v = ventaRepo.findById(codigo_venta).orElse(null);
        if (v == null) throw new NotFoundException("Venta no encontrada");
        //Verificamos que la fecha no sea nulla
        if (ventaDto.getFecha_venta()!=null) {
            v.setFecha_venta(ventaDto.getFecha_venta());
        }

        //Verificamos que el cliente no sea nullo
        if (ventaDto.getUnCliente()!=null) {
            //Verificamos que el cliente ingresado exista
            Cliente cliente = clienteRepo.findById(ventaDto.getUnCliente().getId_cliente()).orElse(null);
            if (cliente == null) throw new NotFoundException("Cliente no encontrado");
            v.setUnCliente(cliente);
        }
        
        if(ventaDto.getListaProductos()!=null){
            //Creamos una lista para guardar los detalles de los productos
            List<DetalleProducto> detalles = new ArrayList<>();
            Double totalCalculado = 0.0;

            //Recorremos la lista de productos ingresada
            for (DetalleProductoDTO detalleProductoDTO : ventaDto.getListaProductos()) {
                //Buscar producto por id (tu detalleProductoDTO usa id como id de producto)
                Producto producto = productoRepo.findByNombre(detalleProductoDTO.getNombreProducto()).orElse(null);
                //Verificamos que el producto ingresado exista
                if (producto == null)
                {throw new RuntimeException("Producto no encontrado: " + detalleProductoDTO.getNombreProducto());}

                //Creamos cada detalle de producto de cada venta
                DetalleProducto detalleVenta = new DetalleProducto();
                detalleVenta.setProducto(producto);
                
                double cantidadOriginal=0.0;
                //Recoirro la lista de la venta original
                for (DetalleProducto d : v.getListaProductos()) {
                    //Consulto hasta obtener el mismo producto de la venta con el que esta en el detalle actualmente
                    if (d.getProducto().getNombre().equals(detalleProductoDTO.getNombreProducto())) {
                        //Guardo la cantidad original de la venta
                        cantidadOriginal = d.getCantidad_producto();
                    }
                }
                
                double diferencia = detalleProductoDTO.getCantProducto() - cantidadOriginal;

                //Comprobacion de la disponiblidad de productos
                if (diferencia > 0 && producto.getCantidad_disponible() < diferencia) {
                    throw new RuntimeException("Stock insuficiente. Disponible: " + producto.getCantidad_disponible());
                }else{
                    detalleVenta.setCantidad_producto(detalleProductoDTO.getCantProducto());
                    producto.setCantidad_disponible(producto.getCantidad_disponible()-(detalleProductoDTO.getCantProducto()-cantidadOriginal));
                }
                
                detalleVenta.setPrecio(producto.getCosto());
                detalleVenta.setVenta(v);

                //Agregamos a la lista de detalle de productos creada anteriormente, los detalles de cada reiteracion
                detalles.add(detalleVenta);

                totalCalculado = totalCalculado+(producto.getCosto()*detalleProductoDTO.getCantProducto());
            }
            //Borramos la lista de productos y le seteamos la actualizada
            v.getListaProductos().clear();
            v.getListaProductos().addAll(detalles);
            v.setTotal(totalCalculado);
        }
        
        //Guardamos la venta actualizada en la BD
        v= ventaRepo.save(v);
        
        return Mapper.toDTO(v);  
    }

    @Override
    public void eliminarVenta(Long codigo_venta) {
        
        //Buscar si existe la venta buscada
        Venta v = ventaRepo.findById(codigo_venta).orElseThrow(() -> new NotFoundException("Venta no encontrada"));
        
        //Recorremos la lista de productos ingresada
        for (DetalleProducto detalleProducto : v.getListaProductos()) {
            
            //Traemos el producto
            Producto producto=detalleProducto.getProducto();
            
            //Sumamos las cantidades antes de eliminar la venta
            producto.setCantidad_disponible(producto.getCantidad_disponible()+detalleProducto.getCantidad_producto());
            
            //Guardamos el stock
            productoRepo.save(producto);
        }

        //Borramos la venta
        ventaRepo.deleteById(codigo_venta);
        
    }

    @Override
    public List<VentaDTO> productoVenta(Long codigo_venta) {
               
        Venta venta=ventaRepo.findById(codigo_venta).orElseThrow(()->new NotFoundException("Venta no encontrada"));
        
        List listaProducto=new ArrayList<>();
        
        for(DetalleProducto lp:venta.getListaProductos()){
            listaProducto.add(lp);
        }
        
        return listaProducto;
    }

    @Override
    public ResumenVentaDTO fechaVentaUnDia(LocalDate fecha_Venta) {
                
        Double monto=0.0;
        Long contadorVenta;
        List<Venta> ventas = ventaRepo.findAll();
        
        //Filtra por fecha
        ventas.stream().filter(v -> v.getFecha_venta().equals(fecha_Venta));
        
        //Sumar los totales
        monto = ventas.stream().filter(v -> v.getFecha_venta().equals(fecha_Venta)).mapToDouble(Venta::getTotal).sum();

        //Contar las ventas
        contadorVenta = ventas.stream().filter(v -> v.getFecha_venta().equals(fecha_Venta)).count();

        ResumenVentaDTO RVD = new ResumenVentaDTO();
        RVD.setContadorVenta(contadorVenta);
        RVD.setMonto(monto);
        
        return RVD;
    }

    @Override
    public MayorVentaDTO mayorVenta() {
        
        List<Venta> ventas = ventaRepo.findAll();
        
        //Busca el maximo de ventas comparando dia a dia
        Venta mayorVenta = ventas.stream().max(Comparator.comparing(Venta::getTotal)).orElseThrow(()->new NotFoundException("No hay ventas"));

        if (mayorVenta == null) {
            return null;
        }

        MayorVentaDTO dto = new MayorVentaDTO();
        dto.setCodigo_venta(mayorVenta.getCodigo_venta());
        dto.setTotal_venta(mayorVenta.getTotal());
        dto.setCantidad_productos(mayorVenta.getListaProductos().size());
        dto.setNombreCliente(mayorVenta.getUnCliente().getNombre());
        dto.setApellidoCliente(mayorVenta.getUnCliente().getApellido());

        return dto;

    }
    
    
    
}


