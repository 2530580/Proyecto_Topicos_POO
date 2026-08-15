package com.bookapp.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un usuario de la comunidad lectora.
 */
public class Usuario {

    private final String username;
    private final String nombre;
    private final String bio;
    private final List<EntradaBiblioteca> biblioteca = new ArrayList<>();

    public Usuario(String username, String nombre, String bio) {
        this.username = username;
        this.nombre = nombre;
        this.bio = bio;
    }

    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }

    public String getBio() {
        return bio;
    }

    public List<EntradaBiblioteca> getBiblioteca() {
        return biblioteca;
    }

    /** Agrega o actualiza el estado de un libro dentro de la biblioteca del usuario. */
    public void agregarABiblioteca(EntradaBiblioteca entrada) {
        for (EntradaBiblioteca e : biblioteca) {
            if (e.getLibro().getId() == entrada.getLibro().getId()) {
                e.setEstado(entrada.getEstado());
                return;
            }
        }
        biblioteca.add(entrada);
    }

    /** Iniciales para el avatar, ej. "Ana Torres" -&gt; "AT". */
    public String getIniciales() {
        String[] partes = nombre.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String parte : partes) {
            if (!parte.isEmpty() && sb.length() < 2) {
                sb.append(Character.toUpperCase(parte.charAt(0)));
            }
        }
        return sb.length() > 0 ? sb.toString() : "?";
    }

    @Override
    public String toString() {
        return nombre + " (@" + username + ")";
    }
}
