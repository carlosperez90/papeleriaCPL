package com.example.demo;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class SeedData implements CommandLineRunner {

    private final ProductoRepository productos;

    public SeedData(ProductoRepository productos) {
        this.productos = productos;
    }

    @Override
    @Transactional(rollbackFor = IOException.class)
    public void run(String... args) throws IOException {
        cargar("csv/escritura.csv");
        cargar("csv/papel.csv");
    }

    private void cargar(String ruta) throws IOException {
        var archivo = new ClassPathResource(ruta);
        try (var lector = new BufferedReader(new InputStreamReader(
                archivo.getInputStream(), StandardCharsets.UTF_8))) {
            String cabecera = lector.readLine();
            boolean conNombre = "nombre,tipo,marca".equals(cabecera);
            if (!conNombre && !"tipo,marca".equals(cabecera)) {
                throw new IOException("Cabecera incorrecta en " + ruta);
            }
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(",", -1);
                if (campos.length != (conNombre ? 3 : 2)
                        || java.util.Arrays.stream(campos).anyMatch(String::isBlank)) {
                    throw new IOException("Fila incorrecta en " + ruta + ": " + linea);
                }
                String nombre = conNombre ? campos[0].strip() : null;
                String tipo = campos[conNombre ? 1 : 0].strip();
                String marca = campos[conNombre ? 2 : 1].strip();
                boolean existe = conNombre
                        ? productos.existsByNombreAndTipoAndMarca(nombre, tipo, marca)
                        : productos.existsByTipoAndMarca(tipo, marca);
                if (!existe) {
                    Producto producto = new Producto();
                    producto.setNombre(nombre);
                    producto.setTipo(tipo);
                    producto.setMarca(marca);
                    productos.save(producto);
                }
            }
        }
    }
}
