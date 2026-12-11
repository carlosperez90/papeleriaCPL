package com.example.demo.repository;

import com.example.demo.model.producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productoRepository extends JpaRepository <producto, Long> {
    
}
