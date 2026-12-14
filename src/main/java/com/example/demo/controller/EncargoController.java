package com.example.demo.controller;

import com.example.demo.model.Encargo;
import com.example.demo.model.EncargoLinea;
import com.example.demo.model.ItemCarrito;
import com.example.demo.model.Producto;
import com.example.demo.model.Servicio;
import com.example.demo.repository.EncargoRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ServicioRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Encargos = pedidos de gran volumen (a futuro): fecha de entrega +
 * líneas de productos y servicios de las tablas maestras. Al crearse,
 * el encargo entra al carrito como ítem especial de tipo "encargo".
 */
@Controller
public class EncargoController {

    private static final String PREFIJO_PRODUCTO = "cantidad-producto-";
    private static final String PREFIJO_SERVICIO = "cantidad-servicio-";

    private final EncargoRepository encargoRepository;
    private final ProductoRepository productoRepository;
    private final ServicioRepository servicioRepository;

    public EncargoController(EncargoRepository encargoRepository,
            ProductoRepository productoRepository,
            ServicioRepository servicioRepository) {
        this.encargoRepository = encargoRepository;
        this.productoRepository = productoRepository;
        this.servicioRepository = servicioRepository;
    }

    @GetMapping("/encargo")
    public String renderEncargo(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        model.addAttribute("servicios", servicioRepository.findAll());
        model.addAttribute("encargos", encargoRepository.findAll());
        return "encargo";
    }

    @PostMapping("/encargo")
    public String createEncargo(HttpServletRequest request, HttpSession session,
            @RequestParam(name = "fecha-entrega", required = false) String fechaEntrega) {
        Encargo encargo = new Encargo();
        encargo.setFechaEntrega(fecha(fechaEntrega));
        for (Map.Entry<String, String[]> entrada : request.getParameterMap().entrySet()) {
            String clave = entrada.getKey();
            String valor = entrada.getValue().length > 0 ? entrada.getValue()[0] : "";
            long cantidad = units(valor);
            if (cantidad <= 0L) {
                continue;
            }
            if (clave.startsWith(PREFIJO_PRODUCTO)) {
                Long id = idDe(clave, PREFIJO_PRODUCTO);
                if (id != null) {
                    Producto producto = productoRepository.findById(id).orElse(null);
                    if (producto != null) {
                        encargo.addLinea(new EncargoLinea(producto, (int) cantidad));
                    }
                }
            } else if (clave.startsWith(PREFIJO_SERVICIO)) {
                Long id = idDe(clave, PREFIJO_SERVICIO);
                if (id != null) {
                    Servicio servicio = servicioRepository.findById(id).orElse(null);
                    if (servicio != null) {
                        encargo.addLinea(new EncargoLinea(servicio, (int) cantidad));
                    }
                }
            }
        }
        encargoRepository.save(encargo);

        // El encargo entra al carrito como tipo especial "encargo".
        ItemCarrito item = new ItemCarrito();
        item.setTipo("encargo");
        item.setNombre("Encargo #" + encargo.getId());
        item.setCantidad(encargo.calcularUnidades());
        item.setPrecioUnitario(0.0);
        item.setTotal(encargo.calcularTotal());
        item.setFechaEntrega(encargo.getFechaEntrega());
        List<ItemCarrito> items = CarritoController.itemsDe(session);
        items.add(item);
        session.setAttribute("carrito", items);

        return "redirect:/carrito";
    }

    /** Fecha ISO (yyyy-MM-dd) del formulario; si falta o viene mal, hoy. */
    private LocalDate fecha(String value) {
        if (value != null && !value.trim().isEmpty()) {
            try {
                return LocalDate.parse(value.trim());
            } catch (java.time.format.DateTimeParseException exception) {
                return LocalDate.now();
            }
        }
        return LocalDate.now();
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