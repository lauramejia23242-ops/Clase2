package com.clase2.belleza.repositories;

import com.clase2.belleza.models.Cliente;
import com.clase2.belleza.models.Producto;

import java.util.Arrays;
import java.util.List;

public class Clientes {

    public static final List<Cliente> lista = Arrays.asList(

            new Cliente("Laura", 22, List.of()),

            new Cliente("Valentina", 25, List.of(
                    new Producto("Labial", 45000, "Maybelline"),
                    new Producto("Base", 80000, "Loreal")
            )),

            new Cliente("Camila", 21, List.of(
                    new Producto("Rimel", 50000, "Maybelline")
            )),

            new Cliente("Sofia", 27, List.of(
                    new Producto("Sombras", 120000, "MAC"),
                    new Producto("Iluminador", 90000, "Fenty"),
                    new Producto("Rubor", 60000, "Rare Beauty")
            )),

            new Cliente("Daniela", 23, List.of()),

            new Cliente("Sara", 26, List.of(
                    new Producto("Base", 75000, "MAC")
            )),

            new Cliente("Paula", 24, List.of(
                    new Producto("Corrector", 40000, "Maybelline"),
                    new Producto("Polvo", 55000, "Loreal")
            )),

            new Cliente("Natalia", 28, List.of()),

            new Cliente("Luisa", 22, List.of(
                    new Producto("Labial", 50000, "Fenty"),
                    new Producto("Gloss", 45000, "NYX"),
                    new Producto("Pestañina", 60000, "Maybelline"),
                    new Producto("Base", 90000, "MAC")
            )),

            new Cliente("Andrea", 29, List.of(
                    new Producto("Iluminador", 85000, "Rare Beauty")
            )),

            new Cliente("Carolina", 31, List.of(
                    new Producto("Labial", 55000, "MAC")
            )),

            new Cliente("Juliana", 20, List.of()),

            new Cliente("Fernanda", 27, List.of(
                    new Producto("Base", 78000, "Loreal"),
                    new Producto("Pestañina", 45000, "Maybelline")
            )),

            new Cliente("Diana", 33, List.of(
                    new Producto("Sombras", 110000, "MAC")
            )),

            new Cliente("Tatiana", 26, List.of(
                    new Producto("Rubor", 60000, "Rare Beauty"),
                    new Producto("Iluminador", 95000, "Fenty")
            )),

            new Cliente("Karla", 24, List.of()),

            new Cliente("Alejandra", 30, List.of(
                    new Producto("Base", 88000, "MAC"),
                    new Producto("Corrector", 42000, "Maybelline"),
                    new Producto("Polvo", 50000, "Loreal")
            )),

            new Cliente("Marcela", 35, List.of(
                    new Producto("Labial", 47000, "NYX")
            )),

            new Cliente("Veronica", 28, List.of()),

            new Cliente("Paola", 29, List.of(
                    new Producto("Gloss", 39000, "NYX"),
                    new Producto("Pestañina", 52000, "Maybelline")
            ))
    );
}