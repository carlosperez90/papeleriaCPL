package com.example.demo.controller;

import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ServicioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Catálogo de la tienda: lista los productos y servicios reales de las
 * tablas maestras; desde cada tarjeta se añade la cantidad al carrito
 * (POST /cartao, ítems individuales de la sesión).
 */
@Controller
public class TiendaController {

    private final ProductoRepository productoRepository;
    private final ServicioRepository servicioRepository;

    public TiendaController(ProductoRepository productoRepository, ServicioRepository servicioRepository) {
        this.productoRepository = productoRepository;
        this.servicioRepository = servicioRepository;
    }

    @GetMapping("/tienda")
    public String mostrarTienda(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        model.addAttribute("servicios", servicioRepository.findAll());
        return "tienda";
    }
}