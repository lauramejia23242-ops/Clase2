package com.clase2.belleza.controllers;

import com.clase2.belleza.models.Producto;
import com.clase2.belleza.repositories.Clientes;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ClienteController {
    @GetMapping("/peticion1")
    public String peticion1(Model model){

        String nombres = Clientes.lista.stream()
                .map(c -> c.getNombre())
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", nombres);

        return "vista1";
    }
    @GetMapping("/peticion2")
    public String peticion2(Model model){

        DoubleSummaryStatistics stats = Clientes.lista.stream()
                .collect(Collectors.summarizingDouble(c -> c.getProductos().size()));

        model.addAttribute("conteo", stats.getCount());
        model.addAttribute("suma", stats.getSum());
        model.addAttribute("promedio", stats.getAverage());
        model.addAttribute("min", stats.getMin());
        model.addAttribute("max", stats.getMax());

        return "vista2";
    }
    @GetMapping("/peticion3")
    public String peticion3(Model model){

        List<String> productos = Clientes.lista.stream()
                .flatMap(c -> c.getProductos().stream())
                .map(p -> p.getNombre())
                .toList();

        model.addAttribute("productos", productos);

        return "vista3";
    }
    @GetMapping("/peticion4")
    public String peticion4(Model model){

        boolean sinProductos = Clientes.lista.stream()
                .anyMatch(c -> c.getProductos().isEmpty());

        boolean masDeUno = Clientes.lista.stream()
                .anyMatch(c -> c.getProductos().size() > 1);

        boolean ningunoMasDeTres = Clientes.lista.stream()
                .noneMatch(c -> c.getProductos().size() > 3);

        model.addAttribute("sinProductos", sinProductos);
        model.addAttribute("masDeUno", masDeUno);
        model.addAttribute("ningunoMasDeTres", ningunoMasDeTres);

        return "vista4";
    }
    @GetMapping("/peticion5")
    public String peticion5(Model model){

        Producto caro = Clientes.lista.stream()
                .flatMap(c -> c.getProductos().stream())
                .max((p1,p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()))
                .orElse(null);

        model.addAttribute("producto", caro);

        return "vista5";
    }
}
