
package com.example.demo.controller;

import com.example.demo.model.Producto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller 
public class TiendaController {

    private ProductoService productoService;

    public TiendaController(ProductoService productoService){
        this.productoService = productoService;

    }

    @GetMapping("/tienda")
    public String mostrarTienda(Model model, @RequestParam(required = false) String tipo, @RequestParam(required = false) String marca){
        List<String> marcas = (tipo != null && !tipo.isBlank())
                ? productoService.obtenerMarcasPorTipo(tipo)
                : productoService.obtenerMarcas();
        model.addAttribute("tipos", productoService.obtenerTipos());
        model.addAttribute("marcas", marcas);
        model.addAttribute("productos", productoService.obtenerConFiltros(tipo, marca));
        model.addAttribute("tipoSeleccionado", tipo);
        model.addAttribute("marcaSeleccionada", marca);
          return "tienda";
    }
    
}
