package com.example.demo.repository;

import com.example.demo.model.Producto;
import java.lang.Long;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository <Producto, Long> {
    
}
