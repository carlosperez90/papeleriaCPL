package com.example.demo.controller;

import com.example.demo.model.Encargo;
import com.example.demo.service.EncargoService;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller

public class EncargoController {

    public EncargoController(){

    }
    
  @GetMapping("/encargo")
  public String mostrarEncargos(Model model){
    return "encargo";
  }

}
