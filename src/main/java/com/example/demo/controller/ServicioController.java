package com.example.demo.controller;

import com.example.demo.model.Servicio;
import com.example.demo.repository.ServicioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Tabla maestra de servicios: alta desde la pantalla principal y listados
 * existentes para poder comprobar lo dado de alta.
 */
@Controller
public class ServicioController {

    private final ServicioRepository servicioRepository;

    public ServicioController(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @GetMapping("/servicio")
    public String renderService(Model model) {
        model.addAttribute("servicios", servicioRepository.findAll());
        return "servicio";
    }

    @PostMapping("/servicio")
    public String createService(
            @RequestParam(name = "nombre-servicio") String nombreServicio,
            @RequestParam(name = "precio-servicio") String precioServicio) {
        Servicio servicio = new Servicio();
        servicio.setNombre(nombreServicio.trim());
        servicio.setPrecio(price(precioServicio));
        servicioRepository.save(servicio);
        return "redirect:/servicio";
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