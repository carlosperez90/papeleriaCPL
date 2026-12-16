package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.stereotype.Controller;

@Controller
public class AreaEmpleadoController {

    public AreaEmpleadoController (){


    }

    @GetMapping("/areaEmpleado")
    public String mostrarAreaEmpleado(){
        return "areaEmpleado";
    }


    

  
    
    

    
}
