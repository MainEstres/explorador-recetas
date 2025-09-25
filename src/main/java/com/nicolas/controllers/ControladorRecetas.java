package com.nicolas.controllers;

import java.util.Arrays;
import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControladorRecetas {

    private static String[] listaRecetas = { "pizza", "espagueti", "lasaña" };
    private static HashMap<String, String[]> recetasConIngredientes = new HashMap<String, String[]>();

    public ControladorRecetas() {
        String[] pizza = { "Pan", "Salsa de tomate", "Queso", "Pepperoni" };
        recetasConIngredientes.put("pizza", pizza);
        String[] espagueti = { "Pasta", "Salsa de tomate", "Carne molida", "Queso parmesano" };
        recetasConIngredientes.put("espagueti", espagueti);
        String[] lasaña = { "Pasta", "Salsa de tomate", "Queso", "Albahaca", "Espinaca", "Champiñones" };
        recetasConIngredientes.put("lasaña", lasaña);
    }

    @GetMapping("/recetas")
    public String obtenerTodasLasRecetas(Model modelo) {
        modelo.addAttribute("titulo", "Listado de recetas");
        modelo.addAttribute("recetas", listaRecetas);
        return "recetas";

    }

    @GetMapping("/recetas/{nombre}")
    public String obtenerRecetaPorNombre(@PathVariable String nombre,
            Model modelo) {

        if (Arrays.asList(listaRecetas).contains(nombre)) {
            modelo.addAttribute("titulo", "Detalle de receta: " + nombre);
            modelo.addAttribute("receta", nombre);
            modelo.addAttribute("ingredientes", recetasConIngredientes.get(nombre));
            modelo.addAttribute("existe", true);
        } else {
            modelo.addAttribute("titulo", "Error");
            modelo.addAttribute("mensaje", "La receta no se encuentra en nuestra lista.");
            modelo.addAttribute("existe", false);
        }
        return "detalleReceta";
    }

}
