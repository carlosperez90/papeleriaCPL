package com.example.demo.controller;


import com.example.demo.model.Cliente;
import com.example.demo.service.ClienteService;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller

public class ClienteController {


     @Autowired
    private ClienteService clienteService;
    
@GetMapping("/cliente")
public String mostrarCrearCliente(){
    return "Cliente";
  }

  @PostMapping("/crearCliente")
  public String crearCliente(@ModelAttribute Cliente cliente){

    clienteService.crearCliente(cliente);

    return "redirect:/areaEmpleado";

  }

}
