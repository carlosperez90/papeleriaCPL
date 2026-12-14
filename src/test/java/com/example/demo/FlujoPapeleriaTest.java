package com.example.demo;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import com.example.demo.model.Encargo;
import com.example.demo.model.ItemCarrito;
import com.example.demo.model.Producto;
import com.example.demo.model.Servicio;
import com.example.demo.repository.EncargoRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.ServicioRepository;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Pruebas de aplicación (MockMvc) de los flujos verificados manualmente con
 * curl: rutas públicas, altas de las tablas maestras, carrito de sesión y
 * encargo como ítem especial. Corren sobre el contexto completo (H2 en
 * memoria) y @Transactional revierte los datos de cada prueba.
 *
 * <p>Los precios usados (1.5, 3.25, 0.5) son exactos en coma flotante
 * binaria para que los totales asertados (7.75, 412.5) sean deterministas.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class FlujoPapeleriaTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private EncargoRepository encargoRepository;

    // ------------------------------------------------------------------
    // Rutas públicas (equivalente a los GET con curl)
    // ------------------------------------------------------------------

    @Test
    void todasLasRutasResponden200() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("index"));

        mockMvc.perform(get("/tienda"))
            .andExpect(status().isOk())
            .andExpect(view().name("tienda"));

        mockMvc.perform(get("/carrito"))
            .andExpect(status().isOk())
            .andExpect(view().name("carrito"))
            .andExpect(model().attributeExists("items", "totalCarrito"));

        mockMvc.perform(get("/encargo"))
            .andExpect(status().isOk())
            .andExpect(view().name("encargo"))
            .andExpect(model().attributeExists("productos", "servicios", "encargos"));

        mockMvc.perform(get("/producto"))
            .andExpect(status().isOk())
            .andExpect(view().name("producto"))
            .andExpect(model().attributeExists("productos"));

        mockMvc.perform(get("/servicio"))
            .andExpect(status().isOk())
            .andExpect(view().name("servicio"))
            .andExpect(model().attributeExists("servicios"));
    }

    @Test
    void elIndexEnlazaMaestrasYPedido() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("/tienda")))
            .andExpect(content().string(containsString("/encargo")))
            .andExpect(content().string(containsString("/producto")))
            .andExpect(content().string(containsString("/servicio")))
            .andExpect(content().string(containsString("Nuevo pedido")));
    }

    // ------------------------------------------------------------------
    // Tablas maestras (equivalente a los POST /producto y /servicio)
    // ------------------------------------------------------------------

    @Test
    void elAltaDeProductoApareceEnListadoYTienda() throws Exception {
        mockMvc.perform(post("/producto")
                .param("nombre-producto", "Boligrafo Test")
                .param("precio-producto", "1,50"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/producto"));

        mockMvc.perform(get("/producto"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Boligrafo Test")));

        mockMvc.perform(get("/tienda"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Boligrafo Test")));

        Producto guardado = productoRepository.findAll().stream()
            .filter(p -> "Boligrafo Test".equals(p.getNombre()))
            .findFirst()
            .orElseThrow();
        assertEquals(1.5, guardado.getPrecio(), 1e-9);
    }

    @Test
    void elAltaDeServicioApareceEnListadoYTienda() throws Exception {
        mockMvc.perform(post("/servicio")
                .param("nombre-servicio", "Impresion Test")
                .param("precio-servicio", "0,50"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/servicio"));

        mockMvc.perform(get("/servicio"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Impresion Test")));

        mockMvc.perform(get("/tienda"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Impresion Test")));

        Servicio guardado = servicioRepository.findAll().stream()
            .filter(s -> "Impresion Test".equals(s.getNombre()))
            .findFirst()
            .orElseThrow();
        assertEquals(0.5, guardado.getPrecio(), 1e-9);
    }

    // ------------------------------------------------------------------
    // Carrito de sesión (equivalente al POST /cartao con cookie jar)
    // ------------------------------------------------------------------

    @Test
    void elCarritoDeSesionSumaProductosYServicios() throws Exception {
        Producto boligrafo = producto("Boligrafo Carrito", 1.5);
        Producto libreta = producto("Libreta Carrito", 3.25);
        Producto sinCantidad = producto("Sin Cantidad Carrito", 9.99);
        Servicio impresion = servicio("Impresion Carrito", 0.5);

        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/cartao").session(session)
                .param("cantidad-producto-" + boligrafo.getId(), "2")
                .param("cantidad-producto-" + libreta.getId(), "1")
                .param("cantidad-producto-" + sinCantidad.getId(), "0")
                .param("cantidad-servicio-" + impresion.getId(), "3"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/carrito"));

        // 2x1.5 + 1x3.25 + 3x0.5 = 7.75; la cantidad 0 no añade ítem.
        MvcResult resultado = mockMvc.perform(get("/carrito").session(session))
            .andExpect(status().isOk())
            .andExpect(view().name("carrito"))
            .andExpect(model().attribute("items", hasSize(3)))
            .andExpect(model().attribute("totalCarrito", 7.75))
            .andExpect(content().string(containsString("text-bg-primary")))
            .andExpect(content().string(containsString("text-bg-info")))
            .andExpect(content().string(containsString("Pagar")))
            .andReturn();

        List<?> items = (List<?>) resultado.getModelAndView().getModel().get("items");
        ItemCarrito itemBoligrafo = buscarItem(items, "Boligrafo Carrito");
        assertEquals("producto", itemBoligrafo.getTipo());
        assertEquals(3.0, itemBoligrafo.getTotal(), 1e-9);

        ItemCarrito itemImpresion = buscarItem(items, "Impresion Carrito");
        assertEquals("servicio", itemImpresion.getTipo());
        assertEquals(1.5, itemImpresion.getTotal(), 1e-9);
    }

    // ------------------------------------------------------------------
    // Encargo: se guarda y entra al carrito como ítem especial
    // (equivalente al POST /encargo + comprobaciones del carrito)
    // ------------------------------------------------------------------

    @Test
    void elEncargoSeGuardaYEntraAlCarritoComoItemEspecial() throws Exception {
        Producto boligrafo = producto("Boligrafo Encargo", 1.5);
        Producto libreta = producto("Libreta Encargo", 3.25);
        Servicio impresion = servicio("Impresion Encargo", 0.5);

        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/encargo").session(session)
                .param("fecha-entrega", "2026-12-20")
                .param("cantidad-producto-" + boligrafo.getId(), "100")
                .param("cantidad-producto-" + libreta.getId(), "50")
                .param("cantidad-servicio-" + impresion.getId(), "200"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/carrito"));

        // El pedido queda guardado con sus líneas (2 de producto + 1 de servicio).
        List<Encargo> encargos = encargoRepository.findAll();
        assertEquals(1, encargos.size());
        Encargo guardado = encargos.get(0);
        assertEquals(LocalDate.of(2026, 12, 20), guardado.getFechaEntrega());
        assertEquals(3, guardado.getLineas().size());
        assertEquals(2L, guardado.getLineas().stream().filter(l -> l.getProducto() != null).count());
        assertEquals(1L, guardado.getLineas().stream().filter(l -> l.getServicio() != null).count());
        assertEquals(350L, guardado.calcularUnidades());
        assertEquals(412.5, guardado.calcularTotal(), 1e-9);

        // Entra al carrito de la sesión como ítem especial tipo "encargo".
        MvcResult resultado = mockMvc.perform(get("/carrito").session(session))
            .andExpect(status().isOk())
            .andExpect(model().attribute("items", hasSize(1)))
            .andExpect(model().attribute("totalCarrito", 412.5))
            .andExpect(content().string(containsString("Encargo especial")))
            .andExpect(content().string(containsString("text-bg-warning")))
            .andExpect(content().string(containsString("2026-12-20")))
            .andReturn();

        List<?> items = (List<?>) resultado.getModelAndView().getModel().get("items");
        ItemCarrito item = (ItemCarrito) items.get(0);
        assertEquals("encargo", item.getTipo());
        assertEquals("Encargo #" + guardado.getId(), item.getNombre());
        assertEquals(350L, item.getCantidad());
        assertEquals(412.5, item.getTotal(), 1e-9);
        assertEquals(LocalDate.of(2026, 12, 20), item.getFechaEntrega());

        // La pantalla de pedidos lo lista en "Pedidos registrados".
        mockMvc.perform(get("/encargo"))
            .andExpect(status().isOk())
            .andExpect(model().attribute("encargos", hasSize(1)))
            .andExpect(content().string(containsString("Pedidos registrados")));
    }

    @Test
    void elEncargoSinFechaEntregaUsaHoy() throws Exception {
        Producto boligrafo = producto("Boligrafo Fecha", 2.0);

        mockMvc.perform(post("/encargo")
                .param("cantidad-producto-" + boligrafo.getId(), "5"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/carrito"));

        List<Encargo> encargos = encargoRepository.findAll();
        assertEquals(1, encargos.size());
        assertEquals(LocalDate.now(), encargos.get(0).getFechaEntrega());
        assertEquals(10.0, encargos.get(0).calcularTotal(), 1e-9);
    }

    // ------------------------------------------------------------------
    // Auxiliares
    // ------------------------------------------------------------------

    private Producto producto(String nombre, double precio) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        return productoRepository.save(producto);
    }

    private Servicio servicio(String nombre, double precio) {
        Servicio servicio = new Servicio();
        servicio.setNombre(nombre);
        servicio.setPrecio(precio);
        return servicioRepository.save(servicio);
    }

    /** Busca un ítem del carrito por nombre (el orden depende del parámetro enviado). */
    private static ItemCarrito buscarItem(List<?> items, String nombre) {
        for (Object objeto : items) {
            ItemCarrito item = (ItemCarrito) objeto;
            if (nombre.equals(item.getNombre())) {
                return item;
            }
        }
        throw new AssertionError("Ítem no encontrado en el carrito: " + nombre);
    }
}
