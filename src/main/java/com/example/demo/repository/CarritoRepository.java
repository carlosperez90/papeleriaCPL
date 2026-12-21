package com.example.demo.repository;

import com.example.demo.model.Carrito;
import com.example.demo.model.enums.EstadoCarrito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    java.util.Optional<Carrito> findFirstByEstado(EstadoCarrito estado);
}
