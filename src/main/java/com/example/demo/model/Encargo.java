package com.example.demo.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.lang.Long;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Pedido de gran volumen (a futuro): una fecha de entrega y varias líneas,
 * cada una de un producto o de un servicio de las tablas maestras.
 * Al crearse, el encargo entra al carrito como tipo especial "encargo".
 */
@Entity
@Getter
@Setter
public class Encargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha de entrega comprometida para el pedido. */
    private LocalDate fechaEntrega;

    /** Líneas del pedido: cada una referencia un producto o un servicio. */
    @OneToMany(mappedBy = "encargo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EncargoLinea> lineas = new ArrayList<>();

    /** Añade una línea al pedido y deja el lado inverse mapeado. */
    public void addLinea(EncargoLinea linea) {
        linea.setEncargo(this);
        this.lineas.add(linea);
    }

    /** Suma de cantidad × precio de cada línea, usando el precio vigente de la maestra. */
    public double calcularTotal() {
        double total = 0.0;
        for (EncargoLinea linea : this.lineas) {
            total += linea.getCantidad() * linea.getPrecioUnitario();
        }
        return total;
    }

    /** Unidades totales pedidas (suma de cantidades de todas las líneas). */
    public long calcularUnidades() {
        long unidades = 0L;
        for (EncargoLinea linea : this.lineas) {
            unidades += linea.getCantidad();
        }
        return unidades;
    }
}