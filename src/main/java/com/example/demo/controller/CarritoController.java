package com.example.demo.controller;

import com.example.demo.model.ItemCarrito;
import com.example.demo.model.Producto;
import com.example.demo.model.Servicio;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ServicioRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Carrito de la sesión para pedidos individuales: ítems de producto o
 * servicio añadidos desde /tienda, además del ítem especial "encargo"
 * que añade EncargoController al crear un pedido. El carrito lleva al
 * pago (botón sin método; el pago no está implementado).
 */
@Controller
public class CarritoController {

    private static final String ATRIBUTO_CARRITO = "carrito";

    private final ProductoRepository productoRepository;
    private final ServicioRepository servicioRepository;

    public CarritoController(ProductoRepository productoRepository, ServicioRepository servicioRepository) {
        this.productoRepository = productoRepository;
        this.servicioRepository = servicioRepository;
    }

    @GetMapping("/carrito")
    public String renderCarrito(HttpSession session, Model model) {
        model.addAttribute("items", itemsDe(session));
        model.addAttribute("totalCarrito", totalDe(itemsDe(session)));
        return "carrito";
    }

    @PostMapping("/cartao")
    public String addToCart(HttpServletRequest request, HttpSession session) {
        List<ItemCarrito> items = itemsDe(session);
        for (Map.Entry<String, String[]> entrada : request.getParameterMap().entrySet()) {
            String clave = entrada.getKey();
            String valor = entrada.getValue().length > 0 ? entrada.getValue()[0] : "";
            long cantidad = units(valor);
            if (cantidad <= 0L) {
                continue;
            }
            if (clave.startsWith("cantidad-producto-")) {
                Long id = idDe(clave, "cantidad-producto-");
                if (id != null) {
                    Producto producto = productoRepository.findById(id).orElse(null);
                    if (producto != null) {
                        items.add(new ItemCarrito("producto", producto.getNombre(), producto.getPrecio(), cantidad));
                    }
                }
            } else if (clave.startsWith("cantidad-servicio-")) {
                Long id = idDe(clave, "cantidad-servicio-");
                if (id != null) {
                    Servicio servicio = servicioRepository.findById(id).orElse(null);
                    if (servicio != null) {
                        items.add(new ItemCarrito("servicio", servicio.getNombre(), servicio.getPrecio(), cantidad));
                    }
                }
            }
        }
        session.setAttribute(ATRIBUTO_CARRITO, items);
        return "redirect:/carrito";
    }

    /** Devuelve el carrito de la sesión, creándolo vacío si aún no existe. */
    public static List<ItemCarrito> itemsDe(HttpSession session) {
        Object guardado = session.getAttribute(ATRIBUTO_CARRITO);
        if (guardado instanceof List) {
            @SuppressWarnings("unchecked")
            List<ItemCarrito> items = (List<ItemCarrito>) guardado;
            return items;
        }
        List<ItemCarrito> nuevo = new ArrayList<>();
        session.setAttribute(ATRIBUTO_CARRITO, nuevo);
        return nuevo;
    }

    /** Suma de los totales de todos los ítems del carrito. */
    public static double totalDe(List<ItemCarrito> items) {
        double total = 0.0;
        for (ItemCarrito item : items) {
            total += item.getTotal();
        }
        return total;
    }

    private static Long idDe(String clave, String prefijo) {
        try {
            return java.lang.Long.valueOf(clave.substring(prefijo.length()).trim());
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private long units(String value) {
        long total;
        try {
            total = java.lang.Long.valueOf(value.trim());
        } catch (NumberFormatException exception) {
            total = 0L;
        }
        if (total < 0L) {
            total = 0L;
        }
        if (total > 9999L) {
            total = 9999L;
        }
        return total;
    }
}