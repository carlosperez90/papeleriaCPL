
package com.example.demo.controller;

import java.lang.Long;

import java.util.LinkedHashMap;
import java.util.List;

import com.example.demo.model.Encargo;
import com.example.demo.service.EncargoService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CarritoController {

    private final EncargoService encargoService;

    public CarritoController(EncargoService encargoService){
        this.encargoService = encargoService;
    }

    @GetMapping("/carrito")
    public String renderCarrito(){
          return "carrito";
    }

    @PostMapping("/cartao")
    public String addToCart(
            @RequestParam(name = "unidades-boligrafo") String unidadesBoligrafo,
            @RequestParam(name = "unidades-lapiz") String unidadesLapiz,
            @RequestParam(name = "unidades-rotulador") String unidadesRotulador,
            @RequestParam(name = "unidades-libreta") String unidadesLibreta){
        Encargo encargo = new Encargo();
        encargo.setPens(units(unidadesBoligrafo));
        encargo.setPencils(units(unidadesLapiz));
        encargo.setMarkers(units(unidadesRotulador));
        encargo.setNotebooks(units(unidadesLibreta));
        encargoService.crearEncargo(encargo);
        return "redirect:/carrito";
    }

    @ModelAttribute("items")
    public java.util.LinkedHashMap<String, java.lang.Long> items(){
        java.util.LinkedHashMap<String, java.lang.Long> items = new java.util.LinkedHashMap<String, java.lang.Long>();
        java.util.List<Encargo> encargos = encargoService.listarEncargos();
        if(!encargos.isEmpty()){
            Encargo lastEncargo = encargos.get(encargos.size() - 1);
            items.put("Boli\u00EDgrafo", lastEncargo.getPens());
            items.put("Lapiz", lastEncargo.getPencils());
            items.put("Rotulador", lastEncargo.getMarkers());
            items.put("Libreta", lastEncargo.getNotebooks());
        }
        return items;
    }

    private java.lang.Long units(String value){
        java.lang.Long total;
        try{
            total = java.lang.Long.valueOf(value.trim());
        }catch(java.lang.NumberFormatException exception){
            total = 0L;
        }
        if(total < 0L){
            total = 0L;
        }
        if(total > 999L){
            total = 999L;
        }
        return total;
    }

}
