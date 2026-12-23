package com.example.demo.controller;


import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ServicioRepository;
import com.example.demo.service.EncargoService;

import java.util.List;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;


@Controller

public class EncargoController {


          @Autowired
        private ClienteRepository clienteRepository;

        @Autowired
        private ProductoRepository productoRepository;

        @Autowired
        private ServicioRepository servicioRepository;

        @Autowired
        private EncargoService encargoService;


    public EncargoController(){

    }
    
  @GetMapping("/encargo")
  public String mostrarEncargos(Model model){ 
    model.addAttribute("encargos", encargoService.listarEncargos());   
    return "encargo";
  }

  @GetMapping("/crearEncargo")
  public String mostrarCrearEncargos(Model model){

    model.addAttribute("clientes", clienteRepository.findAll());
    model.addAttribute("productos", productoRepository.findAll());
    model.addAttribute("servicios", servicioRepository.findAll());
    return "crearEncargo";
   }

   @GetMapping("/crearEncargoCliente")
   public String mostrarCrearEncargoCliente(Model model){

    model.addAttribute("productos", productoRepository.findAll());
    model.addAttribute("servicios", servicioRepository.findAll());
    return "crearEncargoCliente";
   }

   @PostMapping("/crearEncargo")
   public String crearEncargo( @RequestParam Long clienteId,
    @RequestParam(required = false) List<Long> productoIds,
    @RequestParam(required = false) List<Integer> cantidadesProducto,
    @RequestParam(required = false) List<Long> servicioIds,
    @RequestParam(required = false) List<Integer> cantidadesServicio){

    
     encargoService.crearEncargo(
        clienteId,
        productoIds,
        cantidadesProducto,
        servicioIds,
        cantidadesServicio
    );

    return "redirect:/encargo";
   }

   
   @PostMapping("/crearEncargoCliente")
   public String crearEncargoConCliente(
        @RequestParam String nombre,
        @RequestParam double telefono,
        @RequestParam(required = false) List<Long> productoIds,
        @RequestParam(required = false) List<Integer> cantidadesProducto,
        @RequestParam(required = false) List<Long> servicioIds,
        @RequestParam(required = false) List<Integer> cantidadesServicio) {

    encargoService.crearEncargoConCliente(nombre, telefono,
        productoIds, cantidadesProducto, servicioIds, cantidadesServicio);
    return "redirect:/";
   }

}
