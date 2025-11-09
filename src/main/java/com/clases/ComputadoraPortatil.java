package com.clases;

public class ComputadoraPortatil extends  ProductoElectrodomestico{

    private String marca;
    private String memoriaRam;
    private String numeroDeSerie;

    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, String memoriaRam, String numeroDeSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroDeSerie = numeroDeSerie;
    }

    public ComputadoraPortatil(String nombre, double precio, String marca, String memoriaRam, String numeroDeSerie) {
        super(nombre, precio);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroDeSerie = numeroDeSerie;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + "Marca: "+ marca + "\nMemoria Ram: "+ memoriaRam + "\nNumero de serie: "+  numeroDeSerie + "\n";
    }
}
