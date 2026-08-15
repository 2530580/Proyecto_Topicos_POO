package com.bookapp.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un libro dentro del catálogo de la aplicación.
 */
public class Libro {

    private static int contadorId = 1;

    private final int id;
    private final String titulo;
    private final String autor;
    private final String genero;
    private final String colorPortada; // color hexadecimal, ej. "#D68F50"
    private final List<Resena> resenas = new ArrayList<>();

    public Libro(String titulo, String autor, String genero, String colorPortada) {
        this.id = contadorId++;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.colorPortada = colorPortada;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public String getColorPortada() {
        return colorPortada;
    }

    public List<Resena> getResenas() {
        return resenas;
    }

    public void agregarResena(Resena resena) {
        resenas.add(resena);
    }

    public double getCalificacionPromedio() {
        if (resenas.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Resena r : resenas) {
            suma += r.getCalificacion();
        }
        return suma / resenas.size();
    }

    /** Inicial usada dentro de la "portada" simulada del libro. */
    public String getInicialPortada() {
        return titulo.isEmpty() ? "?" : String.valueOf(Character.toUpperCase(titulo.charAt(0)));
    }

    @Override
    public String toString() {
        return titulo + " - " + autor;
    }
}
