package com.clase2.belleza.models;

import java.util.List;

public class Cliente {

    private final String nombre;
    private final int edad;
    private final List<Producto> productos;

    public Cliente(String nombre, int edad, List<Producto> productos) {
        this.nombre = nombre;
        this.edad = edad;
        this.productos = productos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public List<Producto> getProductos() {
        return productos;
    }
}
