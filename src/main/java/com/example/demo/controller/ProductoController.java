package com.example.demo.controller;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Tabla maestra de productos: alta desde la pantalla principal y listados
 * existentes para poder comprobar lo dado de alta.
 */
@Controller
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping("/producto")
    public String renderProduct(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "producto";
    }

    @PostMapping("/producto")
    public String createProduct(
            @RequestParam(name = "nombre-producto") String nombreProducto,
            @RequestParam(name = "precio-producto") String precioProducto) {
        Producto producto = new Producto();
        producto.setNombre(nombreProducto.trim());
        producto.setPrecio(price(precioProducto));
        productoRepository.save(producto);
        return "redirect:/producto";
    }

    private double price(String value) {
        java.lang.Double parsed;
        try {
            parsed = java.lang.Double.valueOf(value.trim().replace(',', '.'));
        } catch (NumberFormatException exception) {
            parsed = 0.0;
        }
        if (parsed < 0.0) {
            parsed = 0.0;
        }
        return parsed;
    }
}