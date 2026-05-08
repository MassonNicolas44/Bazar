
package com.example.PruebaTecnicaBaza.repository;

import com.example.PruebaTecnicaBaza.model.Producto;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
    //Buscar producto por nombre
    Optional<Producto> findByNombre(String nombre);
    
}
