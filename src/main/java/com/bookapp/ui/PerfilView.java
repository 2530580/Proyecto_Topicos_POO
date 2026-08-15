package com.bookapp.ui;

import com.bookapp.model.DataStore;
import com.bookapp.model.EntradaBiblioteca;
import com.bookapp.model.Libro;
import com.bookapp.model.Usuario;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

/**
 * Pantalla 2: Perfil del usuario con biblioteca personal.
 *
 * Heurísticas aplicadas aquí:
 *  - #6 Reconocer antes que recordar: la biblioteca siempre se muestra
 *    agrupada en las mismas 3 categorías fijas (Por leer / Leyendo / Leído),
 *    el usuario no tiene que recordar en qué estado dejó cada libro.
 *  - #3 Control y libertad del usuario: botón "Volver a mi perfil" al
 *    visitar el perfil de otra persona.
 */
public class PerfilView extends VBox {

    private final MainView mainView;
    private Usuario usuarioMostrado;

    private final VBox encabezadoUsuario = new VBox(6);
    private final VBox contenidoBiblioteca = new VBox(18);
    private final Button volverBtn;

    public PerfilView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(18);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");

        volverBtn = UIConstants.botonTexto("← Volver a mi perfil");
        volverBtn.setOnAction(e -> cargarUsuario(DataStore.getInstancia().getUsuarioActual()));
        volverBtn.setVisible(false);
        volverBtn.setManaged(false);

        ScrollPane scroll = new ScrollPane(contenidoBiblioteca);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        getChildren().addAll(volverBtn, encabezadoUsuario, scroll);
    }

    /** Carga la información de un usuario (propio o de otra persona) en la pantalla. */
    public void cargarUsuario(Usuario usuario) {
        this.usuarioMostrado = usuario;
        boolean esUsuarioActual = usuario == DataStore.getInstancia().getUsuarioActual();
        volverBtn.setVisible(!esUsuarioActual);
        volverBtn.setManaged(!esUsuarioActual);

        construirEncabezado();
        construirBiblioteca();
    }

    private void construirEncabezado() {
        encabezadoUsuario.getChildren().clear();

        Label nombre = UIConstants.titulo(usuarioMostrado.getNombre());
        Label username = UIConstants.textoGris("@" + usuarioMostrado.getUsername());
        Label bio = new Label(usuarioMostrado.getBio());
        bio.setStyle(UIConstants.FUENTE_NORMAL);
        bio.setWrapText(true);

        VBox textos = new VBox(4, nombre, username, bio);

        HBox caja = new HBox(16, UIConstants.avatar(usuarioMostrado.getIniciales(), 64), textos);
        caja.setAlignment(Pos.CENTER_LEFT);
        caja.setStyle(UIConstants.ESTILO_TARJETA);
        caja.setPadding(new Insets(18));

        encabezadoUsuario.getChildren().add(caja);
    }

    private void construirBiblioteca() {
        contenidoBiblioteca.getChildren().clear();

        List<EntradaBiblioteca> biblioteca = usuarioMostrado.getBiblioteca();

        String[] categorias = {EntradaBiblioteca.LEYENDO, EntradaBiblioteca.POR_LEER, EntradaBiblioteca.LEIDO};
        for (String categoria : categorias) {
            List<EntradaBiblioteca> deEstaCategoria = new ArrayList<>();
            for (EntradaBiblioteca e : biblioteca) {
                if (e.getEstado().equals(categoria)) {
                    deEstaCategoria.add(e);
                }
            }

            Label tituloCategoria = UIConstants.subtitulo(categoria + " (" + deEstaCategoria.size() + ")");

            if (deEstaCategoria.isEmpty()) {
                VBox seccion = new VBox(8, tituloCategoria, UIConstants.textoGris("Aún no hay libros aquí."));
                contenidoBiblioteca.getChildren().add(seccion);
                continue;
            }

            FlowPane fila = new FlowPane(14, 14);
            for (EntradaBiblioteca entrada : deEstaCategoria) {
                fila.getChildren().add(construirTarjetaLibro(entrada.getLibro()));
            }

            VBox seccion = new VBox(8, tituloCategoria, fila);
            contenidoBiblioteca.getChildren().add(seccion);
        }
    }

    private VBox construirTarjetaLibro(Libro libro) {
        javafx.scene.layout.StackPane portada = new javafx.scene.layout.StackPane();
        portada.setMinSize(90, 120);
        portada.setMaxSize(90, 120);
        portada.setStyle("-fx-background-color: " + libro.getColorPortada() + "; -fx-background-radius: 6;");
        Label inicial = new Label(libro.getInicialPortada());
        inicial.setStyle("-fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        portada.getChildren().add(inicial);

        Label titulo = new Label(libro.getTitulo());
        titulo.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-weight: bold;");
        titulo.setWrapText(true);
        titulo.setMaxWidth(90);

        VBox caja = new VBox(6, portada, titulo);
        caja.setMaxWidth(90);
        caja.setStyle("-fx-cursor: hand;");
        caja.setOnMouseClicked(e -> mainView.mostrarLibro(libro));
        return caja;
    }
}
