package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.repository.EncargoRepository;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.model.Cliente;
import com.example.demo.model.Encargo;
import com.example.demo.model.Detalle_encargo;
import com.example.demo.repository.ServicioRepository;

@Service

public class EncargoService {

    @Autowired
    private EncargoRepository encargoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private ClienteService clienteService;

    @Transactional
    public Encargo crearEncargoConCliente(
            String nombre, double telefono,
            List<Long> productoIds, List<Integer> cantidadesProducto,
            List<Long> servicioIds, List<Integer> cantidadesServicio) {
        if ((productoIds == null || productoIds.isEmpty())
                && (servicioIds == null || servicioIds.isEmpty())) {
            throw new IllegalArgumentException("Añade al menos un producto o servicio");
        }
        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setTelefono(telefono);
        Cliente guardado = clienteService.crearCliente(cliente);
        return crearEncargo(guardado.getId(), productoIds, cantidadesProducto,
                servicioIds, cantidadesServicio);
    }

    public Encargo crearEncargo(
            Long clienteId,
            List<Long> productoIds,
            List<Integer> cantidadesProducto,
            List<Long> servicioIds,
            List<Integer> cantidadesServicio
      ){
         

        Encargo encargo = new Encargo();

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        encargo.setCliente(cliente);

        if (productoIds != null) {//se comprueba si se seleccionó producto
            for (int i = 0; i < productoIds.size(); i++) {
                Detalle_encargo detalle = new Detalle_encargo();
                detalle.setEncargo(encargo);
                detalle.setProducto(productoRepository.findById(productoIds.get(i))
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado")));
                detalle.setCantidad(cantidadesProducto.get(i));
                encargo.getDetalles().add(detalle);
            }
        }

        if (servicioIds != null) {
            for (int i = 0; i < servicioIds.size(); i++) {
                Detalle_encargo detalle = new Detalle_encargo();
                detalle.setEncargo(encargo);
                detalle.setServicio(servicioRepository.findById(servicioIds.get(i))
                        .orElseThrow(() -> new RuntimeException("Servicio no encontrado")));
                detalle.setCantidad(cantidadesServicio.get(i));
                encargo.getDetalles().add(detalle);
            }
        }

        return encargoRepository.save(encargo);

    }

    public List<Encargo> listarEncargos(){

        return encargoRepository.findAll();

    }
    
}
