package com.peliculas.peliculas.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class repositorioPeliculas {
    private final List<String> catalogo;

    public repositorioPeliculas() {
        this.catalogo = new ArrayList<>();
    }

    public List<String> getCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }

    public void agregarPelicula(String pelicula) {
        catalogo.add(pelicula);
    }

    public void eliminarPelicula(String pelicula) {
        catalogo.remove(pelicula);
    }

    public void modificarPelicula(String tituloActual, String tituloNuevo) {
        int index = catalogo.indexOf(tituloActual);
        if (index != -1) {
            catalogo.set(index, tituloNuevo);
        }
    }

    public String buscarPelicula(String titulo) {
        return catalogo.stream()
                .filter(p -> p.equalsIgnoreCase(titulo))
                .findFirst()
                .orElse("Pelicula no encontrada");
    }
    
}
