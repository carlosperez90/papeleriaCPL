package com.example.demo.repository;

import com.example.demo.model.Servicio;
import java.lang.Long;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    
    List<Servicio> findByNombre(String nombre);
}
