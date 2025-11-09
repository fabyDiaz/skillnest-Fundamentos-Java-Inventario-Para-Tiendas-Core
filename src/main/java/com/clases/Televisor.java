package com.clases;

public class Televisor extends ProductoElectrodomestico{

    private int tamanioPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanioPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanioPantalla = tamanioPantalla;
        this.resolucion = resolucion;
    }

    public Televisor(String nombre, double precio, int tamanioPantalla, String resolucion) {
        super(nombre, precio);
        this.tamanioPantalla = tamanioPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + "Tamaño pantalla: " + tamanioPantalla + "Resolución: "+ resolucion + "\n";
    }
}
