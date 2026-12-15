package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.ProductoRepository;
import com.example.demo.model.Producto;
import java.util.List;

@Service

public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto crearProducto(Producto producto){

        return productoRepository.save(producto);

    }

    public List<String> obtenerTipos(){
        return  productoRepository.obtenerTipos();

    }

    public List<String> obtenerMarcas(){
        return  productoRepository.obtenerMarcas();

    }
    
}
