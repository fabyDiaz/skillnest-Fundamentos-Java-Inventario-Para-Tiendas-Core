package com;

import com.clases.ComputadoraPortatil;
import com.clases.ProductoElectrodomestico;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion
{
    public static void main( String[] args ) {
        ProductoElectrodomestico televisor1 = new Televisor("Samsung Crystal", 450000.0, 10, 43, "Full HD");
        ProductoElectrodomestico televisor2 = new Televisor("LG OLED", 1200000.0, 5, 55, "4K Ultra HD");

        ProductoElectrodomestico laptop1 = new ComputadoraPortatil("HP 14s", 350000.0, 15, "HP", "4GB", "HP-2024-100001");
        ProductoElectrodomestico laptop2 = new ComputadoraPortatil("Lenovo IdeaPad 3", 420000.0, 12, "Lenovo", "8GB", "LEN-IP3-2024-200001");

        TiendaElectronica tienda1= new TiendaElectronica();
        //Se agregan productos a la tienda
        tienda1.agregarProducto(televisor1);
        tienda1.agregarProducto(televisor2);
        tienda1.agregarProducto(laptop1);
        tienda1.agregarProducto(laptop2);

        //Se muestra el listado de todos los productos de la tienda
        System.out.println("LISTADO DE TODOS LOS PRODUCTOS: ");
        tienda1.mostrarTodosLosProductos();

        //Se realizan 2 ventas de 2 productos diferentes.
        System.out.println("=================================");
        System.out.println("\nREALIZAR VENTA: ");
        tienda1.realizarVenta(televisor1,2);
        tienda1.realizarVenta(laptop2,3);

        //Se vuelve a mostrar la lista actualizada con todos los productos.
        System.out.println("=================================");
        System.out.println("LISTADO DE TODOS LOS PRODUCTOS: ");
        tienda1.mostrarTodosLosProductos();





    }
}
