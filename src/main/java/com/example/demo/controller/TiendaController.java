
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller 
public class TiendaController {

    private ProductoService productoService;

    public TiendaController(ProductoService productoService){
        this.productoService = productoService;

    }

    @GetMapping("/tienda")
    public String mostrarTienda(Model model){
        model.addAttribute("tipos", productoService.obtenerTipos());
        model.addAttribute("marcas", productoService.obtenerMarcas());
          return "tienda";
    }
    
}
