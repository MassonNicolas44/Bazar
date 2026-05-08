package com.example.PruebaTecnicaBaza.repository;

import com.example.PruebaTecnicaBaza.model.Venta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long>{
    
}
