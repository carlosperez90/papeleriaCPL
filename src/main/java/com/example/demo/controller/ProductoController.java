package com.example.demo.controller;

import com.example.demo.model.Producto;
import com.example.demo.service.ProductoService;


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
    public String mostrarCrearProducto(){
        return "producto";
    }

   
    @PostMapping("/crearProducto")
    public String crearProducto(@ModelAttribute Producto producto){
        productoService.crearProducto(producto);

        return "redirect:/areaEmpleado";

    }

}
