package com.example.demo.repository;

import com.example.demo.model.servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface servicioRepository extends JpaRepository<servicio, Long> {
    
}
