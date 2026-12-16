package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.ServicioRepository;
import com.example.demo.model.Servicio;
import java.util.List;

@Service
public class ServicioService {
    
    @Autowired
    private ServicioRepository servicioRepository;

    public Servicio crearServicio(Servicio servicio){
          return servicioRepository.save(servicio);
    }
}
