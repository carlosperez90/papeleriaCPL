package com.example.demo.service;

import com.example.demo.model.Carrito;
import com.example.demo.model.LineaCarrito;
import com.example.demo.model.Producto;
import com.example.demo.model.enums.EstadoCarrito;
import com.example.demo.repository.CarritoRepository;
import com.example.demo.repository.LineaCarritoRepository;
import com.example.demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;

    @Autowired
    private LineaCarritoRepository lineaCarritoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public Optional<Carrito> obtenerActivo() {//
        return carritoRepository.findFirstByEstado(EstadoCarrito.ACTIVO);
    }

    @Transactional
    public Carrito agregar(Long productoId, int unidades) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Carrito carrito = obtenerActivo().orElseGet(() -> {
            Carrito nuevo = new Carrito();
            nuevo.setEstado(EstadoCarrito.ACTIVO);
            return carritoRepository.save(nuevo);
        });

        LineaCarrito linea = lineaCarritoRepository.findByCarritoAndProducto(carrito, producto)
                .orElseGet(() -> {
                    LineaCarrito nueva = new LineaCarrito(carrito, producto, 0L);
                    carrito.getLineas().add(nueva);
                    return nueva;
                });
        linea.setCantidad(Math.min(999L, linea.getCantidad() + unidades));

        return carritoRepository.save(carrito);
    }

    @Transactional
    public void eliminarLinea(Long lineaId) {
        obtenerActivo().ifPresent(carrito -> {
            boolean eliminada = carrito.getLineas().removeIf(linea -> linea.getId().equals(lineaId));
            if (eliminada) {
                carritoRepository.save(carrito);
            }
        });
    }

    @Transactional
    public void descartar() {
        cambiarEstado(EstadoCarrito.CERRADO, true);
    }

    @Transactional
    public void abandonar() {
        cambiarEstado(EstadoCarrito.ABANDONADO, false);
    }

    private void cambiarEstado(EstadoCarrito estado, boolean vaciar) {
        obtenerActivo().ifPresent(carrito -> {
            if (vaciar) {
                carrito.getLineas().clear();
            }
            carrito.setEstado(estado);
            carritoRepository.save(carrito);
        });
    }

   
    public long obtenerTotalUnidades() {

            Optional<Carrito> carritoActivo = obtenerActivo();
            long total = 0;
            if (carritoActivo.isPresent()) {
                Carrito carrito = carritoActivo.get();

                for (LineaCarrito linea : carrito.getLineas()) {
                    total = total + linea.getCantidad();
        }
    }

    return total;
}
}
