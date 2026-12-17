package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.lang.Long;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Encargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @OneToMany(mappedBy = "encargo", cascade = CascadeType.ALL)
private List<Detalle_encargo> detalles = new ArrayList<>();

   @ManyToOne
   @JoinColumn(name = "cliente_id")
   private Cliente cliente;

  
}
