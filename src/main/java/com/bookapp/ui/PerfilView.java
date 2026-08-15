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

        HBox caja = new HBox(18, UIConstants.avatar(usuarioMostrado.getIniciales(), 72), textos);
        caja.setAlignment(Pos.CENTER_LEFT);
        caja.setStyle("-fx-background-color: " + UIConstants.COLOR_PRIMARIO_CLARO + "; -fx-background-radius: 14; "
                + "-fx-border-color: " + UIConstants.COLOR_BORDE + "; -fx-border-radius: 14; "
                + "-fx-effect: dropshadow(gaussian, " + UIConstants.COLOR_SOMBRA + ", 16, 0, 0, 4);");
        caja.setPadding(new Insets(20));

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

            HBox tituloCategoria = new HBox(8, UIConstants.subtitulo(iconoCategoria(categoria) + " " + categoria),
                    UIConstants.chip(String.valueOf(deEstaCategoria.size())));
            tituloCategoria.setAlignment(Pos.CENTER_LEFT);

            if (deEstaCategoria.isEmpty()) {
                VBox seccion = new VBox(8, tituloCategoria, UIConstants.textoGris("Aún no hay libros aquí."));
                contenidoBiblioteca.getChildren().add(seccion);
                continue;
            }

            FlowPane fila = new FlowPane(16, 16);
            for (EntradaBiblioteca entrada : deEstaCategoria) {
                fila.getChildren().add(construirTarjetaLibro(entrada.getLibro()));
            }

            VBox seccion = new VBox(10, tituloCategoria, fila);
            contenidoBiblioteca.getChildren().add(seccion);
        }
    }

    private String iconoCategoria(String categoria) {
        switch (categoria) {
            case EntradaBiblioteca.LEYENDO: return "📖";
            case EntradaBiblioteca.POR_LEER: return "🕒";
            case EntradaBiblioteca.LEIDO: return "✅";
            default: return "";
        }
    }

    private VBox construirTarjetaLibro(Libro libro) {
        javafx.scene.layout.StackPane portada = new javafx.scene.layout.StackPane();
        portada.setMinSize(92, 124);
        portada.setMaxSize(92, 124);
        portada.setStyle("-fx-background-color: linear-gradient(to bottom right, " + libro.getColorPortada()
                + ", derive(" + libro.getColorPortada() + ", -30%)); -fx-background-radius: 8; "
                + "-fx-effect: dropshadow(gaussian, " + UIConstants.COLOR_SOMBRA + ", 8, 0, 0, 3);");
        Label inicial = new Label(libro.getInicialPortada());
        inicial.setStyle("-fx-text-fill: white; -fx-font-size: 30px; -fx-font-weight: bold;");
        portada.getChildren().add(inicial);

        Label titulo = new Label(libro.getTitulo());
        titulo.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-weight: bold;");
        titulo.setWrapText(true);
        titulo.setMaxWidth(92);

        VBox caja = new VBox(8, portada, titulo);
        caja.setMaxWidth(92);
        caja.setStyle("-fx-cursor: hand;");
        caja.setCursor(javafx.scene.Cursor.HAND);
        caja.setOnMouseEntered(e -> portada.setTranslateY(-3));
        caja.setOnMouseExited(e -> portada.setTranslateY(0));
        caja.setOnMouseClicked(e -> mainView.mostrarLibro(libro));
        return caja;
    }
}
