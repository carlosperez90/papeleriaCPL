package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.EncargoRepository;
import com.example.demo.model.Encargo;

@Service

public class EncargoService {

    @Autowired
    private EncargoRepository encargoRepository;

    public Encargo crearEncargo(Encargo encargo){

        return encargoRepository.save(encargo);

    }

    public List<Encargo> listarEncargos(){

        return encargoRepository.findAll();

    }
    
}