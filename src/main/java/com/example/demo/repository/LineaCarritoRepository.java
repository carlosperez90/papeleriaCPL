package com.example.demo.repository;

import com.example.demo.model.Carrito;
import com.example.demo.model.LineaCarrito;
import com.example.demo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LineaCarritoRepository extends JpaRepository<LineaCarrito, Long> {
    Optional<LineaCarrito> findByCarritoAndProducto(Carrito carrito, Producto producto);
}
