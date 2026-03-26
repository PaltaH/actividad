package com.peliculas.peliculas.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.peliculas.peliculas.service.servicioPeliculas;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/peliculas")
public class controladorPeliculas {
    private final servicioPeliculas servicio;

    public controladorPeliculas(servicioPeliculas servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<String> listarPeliculas() {
        return servicio.obtenerPeliculas();
    }
    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String, String> pelicula) {
        String titulo = pelicula.get("titulo");
        servicio.agregarPelicula(titulo);
        return "Pelicula agregada exitosamente";
    }
    @DeleteMapping("/eliminar")
    public String eliminarPelicula(@RequestParam String pelicula) {
        servicio.eliminarPelicula(pelicula);
        return "Pelicula eliminada exitosamente";

    }
    @PutMapping("/modificar")
    public String modificar (@RequestBody java.util.Map<String, String> body) {
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");
        servicio.modificarPelicula(antiguo, nuevo);
        
        return "Pelicula modificada exitosamente";
    }
    @GetMapping("/buscar/{titulo}")
    public String buscar(@PathVariable String titulo) {
        return servicio.buscar(titulo);
    }

}
