package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.lang.Long;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Encargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @ManyToOne
   @JoinColumn(name = "servicio_id")
   private Servicio servicio;

   @ManyToOne
   @JoinColumn(name = "cliente_id")
   private Cliente cliente;

  
}
