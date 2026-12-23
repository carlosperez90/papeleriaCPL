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
    public Producto getById(Long id){
        return productoRepository.findById(id).orElse(null);
    }

    public List<String> obtenerNombres(){
        return  productoRepository.obtenerNombres();

    }


    public List<String> obtenerTipos(){
        return  productoRepository.obtenerTipos();

    }

    public List<String> obtenerMarcas(){
        return  productoRepository.obtenerMarcas();

    }

    public List<Double> obtenerCantidades(){
        return  productoRepository.obtenerCantidades();

    }

    public List<Double> obtenerPrecios(){
    return productoRepository.obtenerPrecios();
    }

    public List<String> obtenerMarcasPorTipo(String tipo) {
        return productoRepository.obtenerMarcasPorTipo(tipo);
    }

    public List<Producto> obtenerConFiltros(String tipo, String marca) {
        boolean tieneTipo = tipo != null && !tipo.isBlank();
        boolean tieneMarca = marca != null && !marca.isBlank();

        if (tieneTipo && tieneMarca) {
            return productoRepository.findByTipoAndMarca(tipo, marca);
        } else if (tieneTipo) {
            return productoRepository.findByTipo(tipo);
        } else if (tieneMarca) {
            return productoRepository.findByMarca(marca);
        } else {
            return productoRepository.findAll();
        }
    }
}
