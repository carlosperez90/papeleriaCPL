package com.example.demo.controller;

import com.example.demo.dto.LineaCarritoDto;
import com.example.demo.mappers.LineaCarritoMapper;
import com.example.demo.model.Carrito;
import com.example.demo.service.CarritoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
public class CarritoController {

    private final CarritoService carritoService;
    private final LineaCarritoMapper lineaCarritoMapper;

    public CarritoController(CarritoService carritoService, LineaCarritoMapper lineaCarritoMapper) {
        this.carritoService = carritoService;
        this.lineaCarritoMapper = lineaCarritoMapper;
    }

    @GetMapping("/carrito")
    public String renderCarrito(Model model) {
        Carrito carrito = carritoService.obtenerActivo().orElse(null);
        List<LineaCarritoDto> items = carrito == null ? List.of()
                : lineaCarritoMapper.toDtoList(carrito.getLineas());
        model.addAttribute("items", items);
        model.addAttribute("total", items.stream().mapToDouble(LineaCarritoDto::getSubtotal).sum());
        return "carrito";
    }

    @PostMapping("/carrito/agregar")
    public String addToCart(@RequestParam Long productoId, @RequestParam int unidades) {
        if (unidades < 1 || unidades > 999) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        carritoService.agregar(productoId, unidades);
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/lineas/{lineaId}")
    public String eliminarLinea(@PathVariable Long lineaId) {
        carritoService.eliminarLinea(lineaId);
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/descartar")
    public String descartar() {
        carritoService.descartar();
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/abandonar")
    public String abandonar() {
        carritoService.abandonar();
        return "redirect:/carrito";
    }
}
