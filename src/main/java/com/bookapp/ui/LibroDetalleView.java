package com.bookapp.ui;

import com.bookapp.model.Libro;
import com.bookapp.model.Resena;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Pantalla 3: Vista de libro con reseñas.
 *
 * Heurísticas aplicadas aquí:
 *  - #3 Control y libertad del usuario: botón "← Volver" siempre visible
 *    para salir de la pantalla sin perder el contexto anterior.
 *  - #8 Diseño estético y minimalista: solo se muestra la información
 *    relevante del libro, sin ruido visual adicional.
 */
public class LibroDetalleView extends VBox {

    private final MainView mainView;
    private final VBox contenido = new VBox(20);
    private Libro libroActual;

    public LibroDetalleView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(16);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");

        Button volverBtn = UIConstants.botonTexto("← Volver");
        volverBtn.setOnAction(e -> mainView.mostrarPantalla(MainView.FEED));

        ScrollPane scroll = new ScrollPane(contenido);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        getChildren().addAll(volverBtn, scroll);
    }

    public void cargarLibro(Libro libro) {
        this.libroActual = libro;
        contenido.getChildren().clear();
        contenido.getChildren().addAll(construirEncabezado(libro), construirSeccionResenas(libro));
    }

    private VBox construirEncabezado(Libro libro) {
        StackPane portada = new StackPane();
        portada.setMinSize(140, 195);
        portada.setMaxSize(140, 195);
        portada.setStyle("-fx-background-color: linear-gradient(to bottom right, " + libro.getColorPortada()
                + ", derive(" + libro.getColorPortada() + ", -30%)); -fx-background-radius: 10; "
                + "-fx-effect: dropshadow(gaussian, " + UIConstants.COLOR_SOMBRA + ", 14, 0, 0, 5);");
        Label inicial = new Label(libro.getInicialPortada());
        inicial.setStyle("-fx-text-fill: white; -fx-font-size: 50px; -fx-font-weight: bold;");
        portada.getChildren().add(inicial);

        Label titulo = UIConstants.titulo(libro.getTitulo());
        titulo.setWrapText(true);
        Label autor = new Label("de " + libro.getAutor());
        autor.setStyle(UIConstants.FUENTE_NORMAL);
        HBox filaGenero = new HBox(UIConstants.chip(libro.getGenero()));
        filaGenero.setAlignment(Pos.CENTER_LEFT);

        Label estrellas = new Label(UIConstants.estrellas(libro.getCalificacionPromedio()));
        estrellas.setStyle("-fx-text-fill: " + UIConstants.COLOR_ESTRELLA + "; -fx-font-size: 19px;");
        Label promedio = UIConstants.textoGris(String.format("%.1f de 5  ·  %d reseña(s)",
                libro.getCalificacionPromedio(), libro.getResenas().size()));
        HBox filaCalificacion = new HBox(8, estrellas, promedio);
        filaCalificacion.setAlignment(Pos.CENTER_LEFT);

        Button calificarBtn = UIConstants.botonPrimario("★ Calificar / reseñar este libro");
        calificarBtn.setOnAction(e -> mainView.mostrarFormularioAgregar(libro));

        VBox textos = new VBox(8, titulo, autor, filaGenero, filaCalificacion,
                UIConstants.espaciador(4), calificarBtn);

        HBox caja = new HBox(22, portada, textos);
        caja.setAlignment(Pos.TOP_LEFT);
        caja.setStyle(UIConstants.ESTILO_TARJETA);
        caja.setPadding(new Insets(20));
        return new VBox(caja);
    }

    private VBox construirSeccionResenas(Libro libro) {
        Label titulo = UIConstants.subtitulo("Reseñas de la comunidad");
        VBox lista = new VBox(12);

        if (libro.getResenas().isEmpty()) {
            lista.getChildren().add(UIConstants.textoGris("Todavía no hay reseñas. ¡Sé el primero en calificarlo!"));
        } else {
            for (Resena r : libro.getResenas()) {
                lista.getChildren().add(construirTarjetaResena(r));
            }
        }

        return new VBox(10, titulo, lista);
    }

    private VBox construirTarjetaResena(Resena resena) {
        Label nombre = new Label(resena.getUsuario().getNombre());
        nombre.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-weight: bold;");
        Label fecha = UIConstants.textoGris(resena.getFechaFormateada());
        HBox encabezado = new HBox(10,
                UIConstants.avatar(resena.getUsuario().getIniciales(), 30),
                nombre, UIConstants.relleno(), fecha);
        encabezado.setAlignment(Pos.CENTER_LEFT);

        Label estrellas = new Label(resena.getEstrellas());
        estrellas.setStyle("-fx-text-fill: " + UIConstants.COLOR_ESTRELLA + "; -fx-font-size: 13px;");

        Label comentario = new Label(resena.getComentario());
        comentario.setStyle(UIConstants.FUENTE_NORMAL);
        comentario.setWrapText(true);

        VBox tarjeta = new VBox(8, encabezado, estrellas, comentario);
        tarjeta.setStyle(UIConstants.ESTILO_TARJETA_PLANA);
        return tarjeta;
    }
}
