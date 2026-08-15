package com.bookapp.ui;

import com.bookapp.model.ActividadFeed;
import com.bookapp.model.DataStore;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Pantalla 1: Feed principal con actividad reciente.
 *
 * Heurísticas aplicadas aquí:
 *  - #1 Visibilidad del estado del sistema: etiqueta "Actualizado a las..."
 *  - #6 Reconocer antes que recordar: cada tarjeta muestra toda la info
 *    relevante (usuario, libro, calificación) sin que el usuario deba recordarla.
 */
public class FeedView extends VBox {

    private final MainView mainView;
    private final VBox listaActividad = new VBox(12);
    private final Label ultimaActualizacion = new Label();

    public FeedView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(16);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");

        Label titulo = UIConstants.titulo("Feed principal");
        Label subtitulo = UIConstants.textoGris("Actividad reciente de tu comunidad lectora");

        Button refrescarBtn = UIConstants.botonSecundario("⟳ Actualizar");
        refrescarBtn.setOnAction(e -> refrescar());

        ultimaActualizacion.setStyle(UIConstants.FUENTE_GRIS);

        HBox encabezado = new HBox(12, iconoTitulo(titulo, subtitulo), UIConstants.relleno(), refrescarBtn);
        encabezado.setAlignment(Pos.CENTER_LEFT);

        listaActividad.setPadding(new Insets(4, 0, 24, 0));
        ScrollPane scroll = new ScrollPane(listaActividad);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        getChildren().addAll(encabezado, ultimaActualizacion, scroll);

        refrescar();
    }

    private VBox iconoTitulo(Label titulo, Label subtitulo) {
        VBox caja = new VBox(2, titulo, subtitulo);
        return caja;
    }

    /** Reconstruye la lista de actividad y actualiza el indicador de estado del sistema. */
    public void refrescar() {
        listaActividad.getChildren().clear();
        List<ActividadFeed> feed = DataStore.getInstancia().getFeed();

        if (feed.isEmpty()) {
            listaActividad.getChildren().add(UIConstants.textoGris("Todavía no hay actividad. ¡Agrega tu primer libro!"));
        } else {
            for (ActividadFeed actividad : feed) {
                listaActividad.getChildren().add(construirTarjeta(actividad));
            }
        }

        String hora = java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        ultimaActualizacion.setText("Última actualización: " + hora);
    }

    private VBox construirTarjeta(ActividadFeed actividad) {
        VBox tarjeta = new VBox(8);
        UIConstants.hacerInteractiva(tarjeta, UIConstants.ESTILO_TARJETA);
        tarjeta.setOnMouseClicked(e -> mainView.mostrarLibro(actividad.getLibro()));

        Button nombreUsuarioBtn = UIConstants.botonTexto(actividad.getUsuario().getNombre());
        nombreUsuarioBtn.setStyle(nombreUsuarioBtn.getStyle() + "-fx-padding: 0;");
        nombreUsuarioBtn.setOnAction(e -> {
            e.consume();
            mainView.mostrarPerfil(actividad.getUsuario());
        });

        Label iconoTipo = new Label(iconoParaTipo(actividad.getTipo()));
        iconoTipo.setStyle("-fx-font-size: 13px;");
        Label accion = new Label(actividad.getTextoAccion());
        accion.setStyle(UIConstants.FUENTE_GRIS);
        HBox filaAccion = new HBox(4, iconoTipo, accion);
        filaAccion.setAlignment(Pos.CENTER_LEFT);

        HBox encabezadoTarjeta = new HBox(10,
                UIConstants.avatar(actividad.getUsuario().getIniciales(), 36),
                new VBox(1, nombreUsuarioBtn, filaAccion));
        encabezadoTarjeta.setAlignment(Pos.CENTER_LEFT);

        Button tituloLibroBtn = UIConstants.botonTexto(actividad.getLibro().getTitulo());
        tituloLibroBtn.setStyle(tituloLibroBtn.getStyle() + "-fx-padding: 0; -fx-font-size: 14px;");
        tituloLibroBtn.setOnAction(e -> {
            e.consume();
            mainView.mostrarLibro(actividad.getLibro());
        });

        Label autor = UIConstants.textoGris("de " + actividad.getLibro().getAutor());

        VBox filaLibro = new VBox(2, tituloLibroBtn, autor);

        VBox contenido = new VBox(6, filaLibro);
        contenido.setPadding(new Insets(0, 0, 0, 46));

        if (actividad.getTipo() == ActividadFeed.Tipo.RESENA) {
            Label estrellas = new Label(UIConstants.estrellas(actividad.getCalificacion()));
            estrellas.setStyle("-fx-text-fill: " + UIConstants.COLOR_ESTRELLA + "; -fx-font-size: 14px;");
            Label comentario = new Label("\u201C" + actividad.getDetalle() + "\u201D");
            comentario.setStyle(UIConstants.FUENTE_NORMAL + "-fx-font-style: italic;");
            comentario.setWrapText(true);
            VBox tarjetaComentario = new VBox(6, estrellas, comentario);
            tarjetaComentario.setStyle("-fx-background-color: " + UIConstants.COLOR_PRIMARIO_CLARO
                    + "; -fx-background-radius: 8; -fx-padding: 10;");
            contenido.getChildren().add(tarjetaComentario);
        }

        Label tiempo = UIConstants.textoGris("🕒 " + actividad.getFechaFormateada());
        contenido.getChildren().add(tiempo);

        tarjeta.getChildren().addAll(encabezadoTarjeta, contenido);
        return tarjeta;
    }

    private String iconoParaTipo(ActividadFeed.Tipo tipo) {
        switch (tipo) {
            case RESENA: return "⭐";
            case AGREGADO_BIBLIOTECA: return "📖";
            case NUEVO_LIBRO: return "✨";
            default: return "";
        }
    }
}
