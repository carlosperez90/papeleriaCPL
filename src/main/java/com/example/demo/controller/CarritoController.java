package com.example.demo.controller;

import com.example.demo.repository.ProductoRepository;
import java.io.Serializable;
import java.util.LinkedHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.server.ResponseStatusException;

@Controller
@SessionAttributes("carrito")
public class CarritoController {

    private final ProductoRepository productos;

    public CarritoController(ProductoRepository productos) {
        this.productos = productos;
    }

    public record Linea(String key, int value) implements Serializable {}

    @ModelAttribute("carrito")
    public LinkedHashMap<Long, Linea> carrito() {
        return new LinkedHashMap<>();
    }

    @GetMapping("/carrito")
    public String renderCarrito(@ModelAttribute(value = "carrito", binding = false) LinkedHashMap<Long, Linea> carrito,
                                Model model) {
        model.addAttribute("items", carrito.values());
        return "carrito";
    }

    @PostMapping("/carrito/agregar")
    public String addToCart(@RequestParam Long productoId, @RequestParam int unidades,
                            @ModelAttribute(value = "carrito", binding = false) LinkedHashMap<Long, Linea> carrito) {
        if (unidades < 1 || unidades > 999) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        var producto = productos.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        String nombre = ((producto.getNombre() == null ? "" : producto.getNombre()) + " "
                + producto.getTipo() + " " + producto.getMarca()).strip();
        carrito.merge(productoId, new Linea(nombre, unidades),
                (actual, nueva) -> new Linea(nombre, Math.min(999, actual.value() + unidades)));
        return "redirect:/carrito";
    }
}
