package com.example.demo.repository;

import com.example.demo.model.Producto;
import java.lang.Long;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductoRepository extends JpaRepository <Producto, Long> {
    boolean existsByTipoAndMarca(String tipo, String marca);
    boolean existsByNombreAndTipoAndMarca(String nombre, String tipo, String marca);

    @Query("SELECT DISTINCT p.tipo FROM Producto p")
     List<String> obtenerTipos();


     @Query("SELECT DISTINCT p.marca FROM Producto p")
     List<String> obtenerMarcas();

    @Query("SELECT DISTINCT p.marca FROM Producto p WHERE p.tipo = :tipo")
     List<String> obtenerMarcasPorTipo(String tipo);

    @Query("SELECT DISTINCT p.nombre FROM Producto p")
    List<String> obtenerNombres();

    @Query("SELECT DISTINCT p.cantidad FROM Producto p")
    List<Double> obtenerCantidades();

    @Query("SELECT DISTINCT p.precio FROM Producto p ORDER BY p.precio")
    List<Double> obtenerPrecios();
    
     List<Producto> findByTipo(String tipo);

     List<Producto> findByMarca(String marca);

     List<Producto> findByTipoAndMarca(String tipo, String marca);
}
