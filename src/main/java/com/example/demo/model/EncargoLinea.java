package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

/**
 * Línea de un encargo: cantidad de un producto O de un servicio de las
 * tablas maestras (exactamente uno de los dos viene rellenado).
 */
@Entity
@Getter
@Setter
public class EncargoLinea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Encargo encargo;

    /** Producto pedido; null si la línea es de un servicio. */
    @ManyToOne
    private Producto producto;

    /** Servicio pedido; null si la línea es de un producto. */
    @ManyToOne
    private Servicio servicio;

    /** Unidades pedidas de este producto o servicio. */
    private int cantidad;

    public EncargoLinea() {
    }

    public EncargoLinea(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public EncargoLinea(Servicio servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
    }

    /** Precio unitario vigente según la maestra a la que pertenece la línea. */
    public double getPrecioUnitario() {
        if (this.producto != null) {
            return this.producto.getPrecio();
        }
        if (this.servicio != null) {
            return this.servicio.getPrecio();
        }
        return 0.0;
    }
}