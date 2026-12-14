package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.lang.Long;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String nombre;

    public String tipo;

    public String marca;

    public String proveedor;
    
    public double cantidad;
    
    public double precio;
}
