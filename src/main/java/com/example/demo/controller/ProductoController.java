package com.example.demo.controller;

import com.example.demo.model.Producto;
import com.example.demo.service.ProductoService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.stereotype.Controller;

@Controller




public class ProductoController {
    
    private ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;

    }

    @GetMapping("/producto")
    public String crearProducto(Model model){

        model.addAttribute("producto", new Producto());
        model.addAttribute("nombres", productoService.obtenerNombres());
        model.addAttribute("tipos", productoService.obtenerTipos());
        model.addAttribute("cantidades", productoService.obtenerCantidades());
        model.addAttribute("precios", productoService.obtenerPrecios());

        return "producto";
    }

    @GetMapping("/editarProducto")
    public String editarProducto(Model model){

        model.addAttribute("producto", productoService.getById(20L));
        model.addAttribute("nombres", productoService.obtenerNombres());
        model.addAttribute("tipos", productoService.obtenerTipos());

        return "producto";
    }


   
    @PostMapping("/crearProducto")
    public String crearProducto(@ModelAttribute Producto producto){
        productoService.crearProducto(producto);

        return "redirect:/areaEmpleado";

    }

}
