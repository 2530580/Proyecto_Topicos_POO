package com.bookapp.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Reseña que un usuario deja sobre un libro (calificación 1 a 5 + comentario).
 */
public class Resena {

    private final Usuario usuario;
    private final Libro libro;
    private final int calificacion; // 1 a 5
    private final String comentario;
    private final LocalDate fecha;

    public Resena(Usuario usuario, Libro libro, int calificacion, String comentario) {
        this.usuario = usuario;
        this.libro = libro;
        this.calificacion = Math.max(1, Math.min(5, calificacion));
        this.comentario = comentario;
        this.fecha = LocalDate.now();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getFechaFormateada() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    /** Representación visual rápida de las estrellas, ej. "★★★★☆". */
    public String getEstrellas() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i <= calificacion ? "\u2605" : "\u2606");
        }
        return sb.toString();
    }
}
