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
            if (!"tipo,marca".equals(lector.readLine())) {
                throw new IOException("Cabecera incorrecta en " + ruta);
            }
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(",", -1);
                if (campos.length != 2 || campos[0].isBlank() || campos[1].isBlank()) {
                    throw new IOException("Fila incorrecta en " + ruta + ": " + linea);
                }
                String tipo = campos[0].strip();
                String marca = campos[1].strip();
                if (!productos.existsByTipoAndMarca(tipo, marca)) {
                    Producto producto = new Producto();
                    producto.setTipo(tipo);
                    producto.setMarca(marca);
                    productos.save(producto);
                }
            }
        }
    }
}
