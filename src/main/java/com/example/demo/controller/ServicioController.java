package com.example.demo.controller;

import com.example.demo.model.Servicio;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.service.ServicioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller

public class ServicioController {
    
    @Autowired
    private ServicioService servicioService;

  public ServicioController(){

  }

    @GetMapping("/servicio")
    public String mostrarCrearServicio(Model model){
        return "crearServicio";
    }

    @PostMapping("/crearServicio")
    public String crearServicio(@ModelAttribute Servicio servicio){
        servicioService.crearServicio(servicio);
        return "/areaEmpleado";
    }
    
}
