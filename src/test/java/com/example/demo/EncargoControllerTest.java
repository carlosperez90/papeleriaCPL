package com.example.demo;

import com.example.demo.controller.EncargoController;
import com.example.demo.service.EncargoService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

class EncargoControllerTest {
    @Test
    void creaEncargoConClienteYSoloProductos() throws Exception {
        var servicio = mock(EncargoService.class);
        var controlador = new EncargoController();
        ReflectionTestUtils.setField(controlador, "encargoService", servicio);
        MockMvcBuilders.standaloneSetup(controlador).build()
            .perform(post("/crearEncargoCliente")
                .param("nombre", "Ana").param("telefono", "600000000")
                .param("productoIds", "3", "5").param("cantidadesProducto", "2", "1"))
            .andExpect(redirectedUrl("/"));
        verify(servicio).crearEncargoConCliente("Ana", 600000000d,
            List.of(3L, 5L), List.of(2, 1), null, null);
    }
}
