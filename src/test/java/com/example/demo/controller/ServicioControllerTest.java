package com.example.demo.controller;

import com.example.demo.model.Servicio;
import com.example.demo.repository.ServicioRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServicioControllerTest {
    private final ServicioRepository servicios = mock(ServicioRepository.class);
    private final ServicioController controller = new ServicioController(servicios);

    @Test
    void guardaServicioConComaDecimal() {
        assertEquals("redirect:/areaEmpleado",
                controller.crearServicio(" Escaneo ", "0,15", new ExtendedModelMap()));
        verify(servicios).save(argThat(s -> s.getNombre().equals("Escaneo") && s.getPrecio() == 0.15));
    }

    @Test
    void rechazaDatosInvalidosYDuplicados() {
        when(servicios.findByNombre("Escaneo")).thenReturn(List.of(new Servicio()));
        for (String[] datos : List.of(new String[]{" ", "1"}, new String[]{"Copia", "-1"},
                new String[]{"Copia", "1.234"}, new String[]{"Escaneo", "1.50"})) {
            var model = new ExtendedModelMap();
            assertEquals("crearServicio", controller.crearServicio(datos[0], datos[1], model));
            assertTrue(model.containsAttribute("error"));
        }
        verify(servicios, never()).save(any());
    }
}
