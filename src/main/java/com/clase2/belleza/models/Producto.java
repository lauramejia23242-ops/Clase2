package com.clase2.belleza.models;

public class Producto {

    private final String nombre;
    private final double precio;
    private final String marca;

    public Producto(String nombre, double precio, String marca) {
        this.nombre = nombre;
        this.precio = precio;
        this.marca = marca;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }
}
