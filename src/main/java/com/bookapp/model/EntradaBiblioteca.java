package com.bookapp.model;

/**
 * Relaciona un libro con el estado en que se encuentra dentro
 * de la biblioteca personal de un usuario.
 */
public class EntradaBiblioteca {

    public static final String POR_LEER = "Por leer";
    public static final String LEYENDO = "Leyendo";
    public static final String LEIDO = "Leído";

    private final Libro libro;
    private String estado;

    public EntradaBiblioteca(Libro libro, String estado) {
        this.libro = libro;
        this.estado = estado;
    }

    public Libro getLibro() {
        return libro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
