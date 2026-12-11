package com.example.demo.repository;

import com.example.demo.model.Encargo;
import java.lang.Long;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EncargoRepository extends JpaRepository<Encargo, Long> {
    
}
