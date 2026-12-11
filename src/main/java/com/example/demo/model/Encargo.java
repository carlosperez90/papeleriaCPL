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
public class Encargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Quantity of pens in this cart. */
    private Long pens;

    /** Quantity of pencils in this cart. */
    private Long pencils;

    /** Quantity of markers in this cart. */
    private Long markers;

    /** Quantity of notebooks in this cart. */
    private Long notebooks;
}
