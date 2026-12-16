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
public class Detalle_encargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @ManyToOne
   @JoinColumn
   private Encargo encargo;

   @ManyToOne
   @JoinColumn
    private Producto producto;

    @ManyToOne
    @JoinColumn
    private Servicio servicio;

    private int cantidad;
}
