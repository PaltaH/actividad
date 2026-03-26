package com.peliculas.peliculas.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.peliculas.peliculas.repository.repositorioPeliculas;

@Service
public class servicioPeliculas {
    private final repositorioPeliculas repository;

    public servicioPeliculas(repositorioPeliculas repository) {
        this.repository = repository;
    }

    public List<String> obtenerPeliculas() {
        return repository.getCatalogo();
    }

    public void agregarPelicula(String pelicula) {
        repository.agregarPelicula(pelicula);
    }

    public void eliminarPelicula(String pelicula) {
        repository.eliminarPelicula(pelicula);
    }

    public void modificarPelicula(String tituloActual, String tituloNuevo) {
        repository.modificarPelicula(tituloActual, tituloNuevo);
    }

    public String buscarPelicula(String titulo) {
        return repository.buscarPelicula(titulo);
    }
}
