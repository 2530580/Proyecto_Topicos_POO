package com.bookapp.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Almacén de datos en memoria (simula una base de datos para este avance).
 * Implementado como Singleton para que todas las pantallas compartan el
 * mismo estado de la aplicación.
 */
public class DataStore {

    private static DataStore instancia;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Libro> libros = new ArrayList<>();
    private final List<ActividadFeed> feed = new ArrayList<>();
    private Usuario usuarioActual;

    private DataStore() {
        cargarDatosDeEjemplo();
    }

    public static DataStore getInstancia() {
        if (instancia == null) {
            instancia = new DataStore();
        }
        return instancia;
    }

    private void cargarDatosDeEjemplo() {
        Usuario ana = new Usuario("ana_lee", "Ana Torres", "Amante de la ciencia ficción y el café.");
        Usuario carlos = new Usuario("carlosreads", "Carlos Ruiz", "Leyendo un libro a la vez, sin prisa.");
        Usuario yo = new Usuario("yo_lector", "Tú", "Bienvenido a tu biblioteca personal.");
        usuarios.addAll(Arrays.asList(ana, carlos, yo));
        usuarioActual = yo;

        Libro l1 = new Libro("Cien años de soledad", "Gabriel García Márquez", "Realismo mágico", "#D68F50");
        Libro l2 = new Libro("Dune", "Frank Herbert", "Ciencia ficción", "#C4783C");
        Libro l3 = new Libro("1984", "George Orwell", "Distopía", "#5A5A6E");
        Libro l4 = new Libro("El nombre del viento", "Patrick Rothfuss", "Fantasía", "#466EA0");
        Libro l5 = new Libro("Sapiens", "Yuval Noah Harari", "Ensayo", "#5B8A5B");
        libros.addAll(Arrays.asList(l1, l2, l3, l4, l5));

        l1.agregarResena(new Resena(ana, l1, 5, "Una obra maestra, cada relectura descubro algo nuevo."));
        l2.agregarResena(new Resena(carlos, l2, 4, "Denso al inicio pero engancha por completo."));
        l3.agregarResena(new Resena(ana, l3, 5, "Vigente hoy más que nunca."));
        l3.agregarResena(new Resena(carlos, l3, 4, "Un clásico que todos deberían leer."));

        ana.agregarABiblioteca(new EntradaBiblioteca(l1, EntradaBiblioteca.LEIDO));
        ana.agregarABiblioteca(new EntradaBiblioteca(l3, EntradaBiblioteca.LEIDO));
        carlos.agregarABiblioteca(new EntradaBiblioteca(l2, EntradaBiblioteca.LEYENDO));
        carlos.agregarABiblioteca(new EntradaBiblioteca(l3, EntradaBiblioteca.LEIDO));
        yo.agregarABiblioteca(new EntradaBiblioteca(l4, EntradaBiblioteca.POR_LEER));
        yo.agregarABiblioteca(new EntradaBiblioteca(l5, EntradaBiblioteca.LEYENDO));

        feed.add(new ActividadFeed(ana, l1, ActividadFeed.Tipo.RESENA, "Una obra maestra...", 5));
        feed.add(new ActividadFeed(carlos, l2, ActividadFeed.Tipo.AGREGADO_BIBLIOTECA, EntradaBiblioteca.LEYENDO, 0));
        feed.add(new ActividadFeed(ana, l3, ActividadFeed.Tipo.RESENA, "Vigente hoy más que nunca.", 5));
        feed.add(new ActividadFeed(carlos, l3, ActividadFeed.Tipo.RESENA, "Un clásico que todos deberían leer.", 4));
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    /** Feed ordenado del más reciente al más antiguo. */
    public List<ActividadFeed> getFeed() {
        List<ActividadFeed> copia = new ArrayList<>(feed);
        Collections.reverse(copia);
        return copia;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public Libro registrarLibroNuevo(String titulo, String autor, String genero, String colorPortada) {
        Libro libro = new Libro(titulo, autor, genero, colorPortada);
        libros.add(libro);
        return libro;
    }

    public void registrarResena(Libro libro, int calificacion, String comentario, String estadoBiblioteca) {
        Resena resena = new Resena(usuarioActual, libro, calificacion, comentario);
        libro.agregarResena(resena);
        usuarioActual.agregarABiblioteca(new EntradaBiblioteca(libro, estadoBiblioteca));
        feed.add(new ActividadFeed(usuarioActual, libro, ActividadFeed.Tipo.RESENA, comentario, calificacion));
    }

    public List<Libro> buscarLibros(String consulta) {
        String q = consulta.toLowerCase().trim();
        List<Libro> resultado = new ArrayList<>();
        if (q.isEmpty()) {
            return resultado;
        }
        for (Libro l : libros) {
            if (l.getTitulo().toLowerCase().contains(q)
                    || l.getAutor().toLowerCase().contains(q)
                    || l.getGenero().toLowerCase().contains(q)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Usuario> buscarUsuarios(String consulta) {
        String q = consulta.toLowerCase().trim();
        List<Usuario> resultado = new ArrayList<>();
        if (q.isEmpty()) {
            return resultado;
        }
        for (Usuario u : usuarios) {
            if (u.getNombre().toLowerCase().contains(q) || u.getUsername().toLowerCase().contains(q)) {
                resultado.add(u);
            }
        }
        return resultado;
    }
}
