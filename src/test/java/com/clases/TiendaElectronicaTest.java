package com.clases;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TiendaElectronicaTest {

    TiendaElectronica tienda;

    @BeforeEach
    void setUp() {
        tienda = new TiendaElectronica();
    }

    @Test
    void agregarProducto() {
        ProductoElectrodomestico producto = new ProductoElectrodomestico("Samsung", 1200.0, 5);
        tienda.agregarProducto(producto);
        assertEquals(1, tienda.getProductos().size());
        assertTrue(tienda.getProductos().contains(producto));
    }

    @Test
    void mostrarTodosLosProductos() {
        ProductoElectrodomestico producto1 = new ProductoElectrodomestico("Samsung", 1200.0, 5);
        ProductoElectrodomestico producto2 = new ProductoElectrodomestico("LG", 1300.0, 3);
        tienda.agregarProducto(producto1);
        tienda.agregarProducto(producto2);
        assertEquals(2, tienda.getProductos().size());
        assertTrue(tienda.getProductos().contains(producto1));
        assertTrue(tienda.getProductos().contains(producto2));
    }

    @Test
    void buscarProductoPorNombre() {
        ProductoElectrodomestico producto1 = new ProductoElectrodomestico("Samsung", 1200.0, 5);
        ProductoElectrodomestico producto2 = new ProductoElectrodomestico("LG", 1300.0, 3);
        tienda.agregarProducto(producto1);
        tienda.agregarProducto(producto2);

        ProductoElectrodomestico encontrado = tienda.buscarProductoPorNombre("Samsung");

        assertNotNull(encontrado);
        assertEquals("Samsung", encontrado.getNombre());
        assertEquals(1200.0, encontrado.getPrecio());
        assertEquals(5, encontrado.getCantidadDisponible());
    }

    @Test
    void realizarVenta() {
        ProductoElectrodomestico producto1 = new ProductoElectrodomestico("Samsung", 1200.0, 5);
        tienda.agregarProducto(producto1);
        tienda.realizarVenta(producto1,1);
        assertEquals(4, tienda.getProductos().get(0).getCantidadDisponible());
    }

}