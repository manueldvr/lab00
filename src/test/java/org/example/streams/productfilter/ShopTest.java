package org.example.streams.productfilter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShopTest {

    private Shop tienda;

    private List<Product> productos;


    @BeforeEach
    void setUp() {
        tienda = new Shop();
        productos = List.of(
                new Product("Laptop Pro", 1500.0, "Electrónica"),
                new Product("Mouse", 25.0, "Electrónica"),
                new Product("Camisa", 40.0, "Ropa"),
                new Product("Zapatillas", 90.0, "Ropa"),
                new Product("Auriculares", 80.0, "Electrónica")
        );
    }

    @Test
    void filtroPorPrecioMaximo() {
        var resultado = tienda.filter(productos, null, 50.0, null, null);
        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().allMatch(p -> p.getPrecio() <= 50.0));
    }

    @Test
    void filtroPorCategoria() {
        var resultado = tienda.filter(productos, null, null, "ropa", null);
        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().allMatch(p -> p.getCategoria().equalsIgnoreCase("ropa")));
    }

    @Test
    void filtroPorPrecioMinimo() {
        var resultado = tienda.filter(productos, 100.0, null, null, null);
        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().allMatch(p -> p.getPrecio() >= 100.0));
    }

    @Test
    void filtroPorNombreContiene() {
        var resultado = tienda.filter(productos, null, null, null, "lap");
        assertEquals(1, resultado.size());
        assertEquals("Laptop Pro", resultado.get(0).getNombre());
    }

    @Test
    void filtroCombinado() {
        var resultado = tienda.filter(productos, 50.0, 100.0, "Electrónica", "au");
        assertEquals(1, resultado.size());
        assertEquals("Auriculares", resultado.get(0).getNombre());
    }

    @Test
    void todosLosFiltrosNullDevuelveTodo() {
        var resultado = tienda.filter(productos, null, null, null, null);
        assertEquals(5, resultado.size());
    }

    @Test
    void listaProductosNullDevuelveVacia() {
        var resultado = tienda.filter(null, 10.0, 100.0, "Ropa", "a");
        assertTrue(resultado.isEmpty());
    }

    @Test
    void nombreCaseInsensitive() {
        var resultado = tienda.filter(productos, null, null, null, "LAPTOP");
        assertEquals(1, resultado.size());
    }

    @Test
    void categoriaCaseInsensitive() {
        var resultado = tienda.filter(productos, null, null, "ELECTRÓNICA", null);
        assertEquals(3, resultado.size());
    }
}