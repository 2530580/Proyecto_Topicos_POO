package com.bookapp.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Un evento dentro del feed principal de actividad reciente.
 */
public class ActividadFeed {

    public enum Tipo {
        RESENA,
        AGREGADO_BIBLIOTECA,
        NUEVO_LIBRO
    }

    private final Usuario usuario;
    private final Libro libro;
    private final Tipo tipo;
    private final String detalle;
    private final int calificacion; // solo aplica si tipo == RESENA
    private final LocalDateTime fecha;

    public ActividadFeed(Usuario usuario, Libro libro, Tipo tipo, String detalle, int calificacion) {
        this.usuario = usuario;
        this.libro = libro;
        this.tipo = tipo;
        this.detalle = detalle;
        this.calificacion = calificacion;
        this.fecha = LocalDateTime.now();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getDetalle() {
        return detalle;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getFechaFormateada() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM HH:mm"));
    }

    /** Texto legible de la acción, ej. "reseñó" / "agregó a su biblioteca". */
    public String getTextoAccion() {
        switch (tipo) {
            case RESENA:
                return "reseñó";
            case AGREGADO_BIBLIOTECA:
                return "agregó a su biblioteca (" + detalle + ")";
            case NUEVO_LIBRO:
                return "añadió un nuevo libro al catálogo";
            default:
                return "";
        }
    }
}
