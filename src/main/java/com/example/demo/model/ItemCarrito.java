package com.example.demo.model;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * Ítem del carrito de la sesión (no es entidad JPA; vive en el HttpSession).
 * Tipos: "producto" o "servicio" (pedido individual desde la tienda) y
 * "encargo" (pedido de gran volumen creado en /encargo, tipo especial).
 */
@Getter
@Setter
public class ItemCarrito {

    /** "producto", "servicio" o "encargo". */
    private String tipo;

    /** Nombre para mostrar (del catálogo o "Encargo #id"). */
    private String nombre;

    /** Unidades del ítem (en un encargo, unidades totales de sus líneas). */
    private long cantidad;

    /** Precio unitario (0.0 en ítems de tipo "encargo"). */
    private double precioUnitario;

    /** Importe total del ítem (precioUnitario × cantidad, o total del encargo). */
    private double total;

    /** Fecha de entrega; solo tiene sentido en ítems de tipo "encargo". */
    private LocalDate fechaEntrega;

    public ItemCarrito() {
    }

    /** Ítem individual de catálogo: el total se calcula solo. */
    public ItemCarrito(String tipo, String nombre, double precioUnitario, long cantidad) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.total = precioUnitario * cantidad;
    }
}