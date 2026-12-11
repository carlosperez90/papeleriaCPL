
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


import org.springframework.stereotype.Controller;

@Controller 
public class TiendaController {

    public TiendaController (){

    }

    @GetMapping("/tienda")
    public String mostrarTienda(){
          return "tienda";
    }
    
}
