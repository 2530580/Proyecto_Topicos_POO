package com.bookapp.ui;

import com.bookapp.model.DataStore;
import com.bookapp.model.Libro;
import com.bookapp.model.Usuario;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;

/**
 * Pantalla 5: Buscador de libros y usuarios.
 *
 * Heurísticas aplicadas aquí:
 *  - #1 Visibilidad del estado del sistema: la etiqueta de resultados
 *    indica en todo momento cuántos resultados hay y para qué búsqueda.
 *  - #6 Reconocer antes que recordar: cuando el campo está vacío se
 *    muestran sugerencias (libros populares) en vez de una pantalla en blanco.
 *  - #7 Flexibilidad y eficiencia de uso: la búsqueda filtra en tiempo
 *    real a medida que el usuario escribe, sin necesidad de botón "Buscar".
 */
public class BuscadorView extends VBox {

    private final MainView mainView;
    private final TextField campoBusqueda = new TextField();
    private final Label etiquetaResultados = new Label();
    private final VBox resultadosLibros = new VBox(10);
    private final VBox resultadosUsuarios = new VBox(10);

    public BuscadorView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(16);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");

        Label titulo = UIConstants.titulo("Buscar");
        Label subtitulo = UIConstants.textoGris("Encuentra libros por título, autor o género, o busca a otros lectores");

        campoBusqueda.setPromptText("🔍  Escribe para buscar libros o usuarios...");
        campoBusqueda.setStyle("-fx-font-size: 14px; -fx-padding: 12 14 12 14; -fx-background-radius: 10; "
                + "-fx-background-color: " + UIConstants.COLOR_TARJETA + "; "
                + "-fx-border-color: " + UIConstants.COLOR_BORDE + "; -fx-border-radius: 10; "
                + "-fx-effect: dropshadow(gaussian, " + UIConstants.COLOR_SOMBRA + ", 10, 0, 0, 3);");
        campoBusqueda.textProperty().addListener((obs, old, nuevo) -> actualizarResultados(nuevo));

        etiquetaResultados.setStyle(UIConstants.FUENTE_GRIS);

        VBox seccionLibros = new VBox(8, UIConstants.subtitulo("Libros"), resultadosLibros);
        VBox seccionUsuarios = new VBox(8, UIConstants.subtitulo("Usuarios"), resultadosUsuarios);
        VBox contenedorResultados = new VBox(20, seccionLibros, seccionUsuarios);

        ScrollPane scroll = new ScrollPane(contenedorResultados);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        getChildren().addAll(titulo, subtitulo, campoBusqueda, etiquetaResultados, scroll);

        actualizarResultados("");
    }

    private void actualizarResultados(String consulta) {
        resultadosLibros.getChildren().clear();
        resultadosUsuarios.getChildren().clear();

        if (consulta == null || consulta.trim().isEmpty()) {
            etiquetaResultados.setText("Sugeridos para ti");
            List<Libro> populares = DataStore.getInstancia().getLibros();
            int limite = Math.min(3, populares.size());
            for (int i = 0; i < limite; i++) {
                resultadosLibros.getChildren().add(construirFilaLibro(populares.get(i)));
            }
            resultadosUsuarios.getChildren().add(UIConstants.textoGris("Escribe un nombre para buscar lectores."));
            return;
        }

        List<Libro> libros = DataStore.getInstancia().buscarLibros(consulta);
        List<Usuario> usuarios = DataStore.getInstancia().buscarUsuarios(consulta);

        int totalResultados = libros.size() + usuarios.size();
        etiquetaResultados.setText(totalResultados + " resultado(s) para \"" + consulta + "\"");

        if (libros.isEmpty()) {
            resultadosLibros.getChildren().add(UIConstants.textoGris("Sin coincidencias en libros."));
        } else {
            for (Libro l : libros) {
                resultadosLibros.getChildren().add(construirFilaLibro(l));
            }
        }

        if (usuarios.isEmpty()) {
            resultadosUsuarios.getChildren().add(UIConstants.textoGris("Sin coincidencias en usuarios."));
        } else {
            for (Usuario u : usuarios) {
                resultadosUsuarios.getChildren().add(construirFilaUsuario(u));
            }
        }
    }

    private HBox construirFilaLibro(Libro libro) {
        javafx.scene.layout.StackPane portada = new javafx.scene.layout.StackPane();
        portada.setMinSize(44, 58);
        portada.setMaxSize(44, 58);
        portada.setStyle("-fx-background-color: linear-gradient(to bottom right, " + libro.getColorPortada()
                + ", derive(" + libro.getColorPortada() + ", -25%)); -fx-background-radius: 6;");
        Label inicial = new Label(libro.getInicialPortada());
        inicial.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
        portada.getChildren().add(inicial);

        Label titulo = new Label(libro.getTitulo());
        titulo.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-weight: bold;");
        Label detalle = UIConstants.textoGris(libro.getAutor());
        HBox filaDetalle = new HBox(6, detalle, UIConstants.chip(libro.getGenero()));
        filaDetalle.setAlignment(Pos.CENTER_LEFT);
        VBox textos = new VBox(3, titulo, filaDetalle);

        HBox fila = new HBox(14, portada, textos);
        fila.setAlignment(Pos.CENTER_LEFT);
        UIConstants.hacerInteractiva(fila, UIConstants.ESTILO_TARJETA);
        fila.setOnMouseClicked(e -> mainView.mostrarLibro(libro));
        return fila;
    }

    private HBox construirFilaUsuario(Usuario usuario) {
        Label nombre = new Label(usuario.getNombre());
        nombre.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-weight: bold;");
        Label username = UIConstants.textoGris("@" + usuario.getUsername());
        VBox textos = new VBox(2, nombre, username);

        HBox fila = new HBox(12, UIConstants.avatar(usuario.getIniciales(), 42), textos);
        fila.setAlignment(Pos.CENTER_LEFT);
        UIConstants.hacerInteractiva(fila, UIConstants.ESTILO_TARJETA);
        fila.setOnMouseClicked(e -> mainView.mostrarPerfil(usuario));
        return fila;
    }
}
