package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {

    private ArrayList<ProductoElectrodomestico> productos;

    public TiendaElectronica() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto a la lista de productos
     * @param producto
     */
    public void agregarProducto(ProductoElectrodomestico producto){
        productos.add(producto);
    }

    /**
     * Muestra todos los productos de la lista productos
     */
    public void mostrarTodosLosProductos(){
        for(ProductoElectrodomestico producto : productos){
            System.out.println(producto.mostrarInformacion());
        }
    }

    /**
     * Busca un Producto por su nombre en la lista productos.
     * @param nombre
     * @return el producto encontrado
     */
    public ProductoElectrodomestico buscarProductoPorNombre(String nombre){
        for(ProductoElectrodomestico producto : productos){
            if(producto.getNombre().equals(nombre)){
                return producto;
            }
        }
        return null;
    }

    /**
     * Reduce la cantidad disponible del producto vendido y muestra un mensaje con el nombre de producto y la cantidad disponible.
     * Si la cantidadDisponible del producto ha llegado a cero no reduce la cantidad y muestra un mensaje con “Producto agotado”.
     * Si el producto no lo encuentra muestra un mensaje con "Producto no encontrado"
     * @param producto
     */
    public void realizarVenta(ProductoElectrodomestico producto, int cantidad){
        ProductoElectrodomestico productoEncontrado = buscarProductoPorNombre(producto.getNombre());
        if(productoEncontrado!=null){
            if(productoEncontrado.getCantidadDisponible()>0){
                productoEncontrado.setCantidadDisponible(productoEncontrado.getCantidadDisponible()-cantidad);
                System.out.println("Producto: " + productoEncontrado.getNombre() +"\nStock Disponible: " + productoEncontrado.getCantidadDisponible());
            }else{
                System.out.println("Producto Agotado");
            }
        }else{
            System.out.println("Producto no encontrado");
        }
    }
    public ArrayList<ProductoElectrodomestico> getProductos() {
        return productos;
    }
}
