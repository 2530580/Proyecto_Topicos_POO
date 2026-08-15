package com.bookapp.ui;

import com.bookapp.model.DataStore;
import com.bookapp.model.Libro;
import com.bookapp.model.Usuario;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

import java.time.format.DateTimeFormatter;

/**
 * Contenedor principal de la aplicación: barra de navegación superior
 * (siempre visible, heurística #4: Consistencia y estándares) + barra de
 * estado inferior (heurística #1: Visibilidad del estado del sistema) +
 * área central donde se intercambian las 6 pantallas (Feed, Perfil,
 * Buscador, Detalle de libro, Agregar libro y Configuración).
 */
public class MainView extends BorderPane {

    public static final String FEED = "FEED";
    public static final String PERFIL = "PERFIL";
    public static final String BUSCAR = "BUSCAR";
    public static final String DETALLE = "DETALLE";
    public static final String AGREGAR = "AGREGAR";
    public static final String CONFIG = "CONFIG";

    private StackPane contenedor = new StackPane();
    private Label statusLabel = new Label();

    private FeedView feedView;
    private PerfilView perfilView;
    private BuscadorView buscadorView;
    private LibroDetalleView libroDetalleView;
    private AgregarLibroView agregarLibroView;
    private ConfiguracionView configuracionView;

    private Button navFeedBtn;
    private Button navBuscarBtn;
    private Button navPerfilBtn;
    private HBox barraNav;
    private HBox barraEstado;

    // Estado de navegación, para poder restaurarlo al reconstruir por cambio de tema
    private String pantallaActual = FEED;
    private Usuario usuarioPerfilMostrado;
    private Libro libroDetalleMostrado;

    public MainView() {
        construirContenido();
    }

    /** Crea/recrea todas las vistas hijas y las agrega al contenedor central. */
    private void construirContenido() {
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");

        feedView = new FeedView(this);
        perfilView = new PerfilView(this);
        buscadorView = new BuscadorView(this);
        libroDetalleView = new LibroDetalleView(this);
        agregarLibroView = new AgregarLibroView(this);
        configuracionView = new ConfiguracionView(this);

        contenedor = new StackPane();
        contenedor.getChildren().addAll(feedView, perfilView, buscadorView, libroDetalleView,
                agregarLibroView, configuracionView);
        contenedor.setPadding(new Insets(0));

        barraNav = construirBarraNav();
        barraEstado = construirBarraEstado();

        setTop(barraNav);
        setCenter(contenedor);
        setBottom(barraEstado);

        mostrarPantalla(pantallaActual);
    }

    private HBox construirBarraNav() {
        Label logoIcono = new Label("📚");
        logoIcono.setStyle("-fx-font-size: 20px;");
        Label logoTexto = new Label("Booklyn");
        logoTexto.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: "
                + UIConstants.COLOR_PRIMARIO + "; -fx-font-family: 'Georgia';");
        HBox logo = new HBox(6, logoIcono, logoTexto);
        logo.setAlignment(Pos.CENTER_LEFT);

        navFeedBtn = navBtn("Feed", () -> mostrarPantalla(FEED));
        navBuscarBtn = navBtn("Buscar", () -> mostrarPantalla(BUSCAR));
        navPerfilBtn = navBtn("Mi perfil", () -> mostrarPerfil(DataStore.getInstancia().getUsuarioActual()));
        Button configBtn = navBtn("⚙ Configuración", () -> mostrarPantalla(CONFIG));
        Button agregarBtn = UIConstants.botonPrimario("+ Agregar libro");
        agregarBtn.setOnAction(e -> mostrarFormularioAgregar(null));

        HBox caja = new HBox(6, logo, UIConstants.relleno(), navFeedBtn, navBuscarBtn, navPerfilBtn,
                configBtn, UIConstants.espaciador(0), agregarBtn);
        caja.setAlignment(Pos.CENTER_LEFT);
        caja.setPadding(new Insets(14, 28, 14, 28));
        caja.setStyle("-fx-background-color: " + UIConstants.COLOR_TARJETA + "; "
                + "-fx-effect: dropshadow(gaussian, " + UIConstants.COLOR_SOMBRA + ", 10, 0, 0, 2);");
        return caja;
    }

    private Button navBtn(String texto, Runnable accion) {
        Button b = new Button(texto);
        String base = "-fx-background-color: transparent; -fx-text-fill: " + UIConstants.COLOR_TEXTO_GRIS
                + "; -fx-font-size: 13px; -fx-cursor: hand; -fx-padding: 7 14 7 14; -fx-background-radius: 8;";
        b.setStyle(base);
        b.setOnAction(e -> accion.run());
        return b;
    }

    private HBox construirBarraEstado() {
        Label punto = new Label("●");
        punto.setStyle("-fx-text-fill: " + UIConstants.COLOR_EXITO + "; -fx-font-size: 9px;");
        statusLabel.setStyle(UIConstants.FUENTE_GRIS);
        HBox caja = new HBox(8, punto, statusLabel);
        caja.setAlignment(Pos.CENTER_LEFT);
        caja.setPadding(new Insets(7, 24, 7, 24));
        caja.setStyle("-fx-background-color: " + UIConstants.COLOR_PRIMARIO_CLARO + "; -fx-border-color: "
                + UIConstants.COLOR_BORDE + " transparent transparent transparent; -fx-border-width: 1 0 0 0;");
        return caja;
    }

    /** Muestra una pantalla del StackPane y actualiza el estado visible del sistema. */
    public void mostrarPantalla(String nombre) {
        pantallaActual = nombre;
        feedView.setVisible(FEED.equals(nombre));
        perfilView.setVisible(PERFIL.equals(nombre));
        buscadorView.setVisible(BUSCAR.equals(nombre));
        libroDetalleView.setVisible(DETALLE.equals(nombre));
        agregarLibroView.setVisible(AGREGAR.equals(nombre));
        configuracionView.setVisible(CONFIG.equals(nombre));

        resaltarNav(nombre);

        String hora = java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        Usuario actual = DataStore.getInstancia().getUsuarioActual();
        statusLabel.setText("Conectado como " + actual.getNombre() + " (@" + actual.getUsername()
                + ")   ·   Pantalla: " + nombreLegible(nombre) + "   ·   " + hora);
    }

    private void resaltarNav(String nombre) {
        String base = "-fx-font-size: 13px; -fx-cursor: hand; -fx-padding: 7 14 7 14; -fx-background-radius: 8;";
        navFeedBtn.setStyle(base + estiloNav(FEED.equals(nombre)));
        navBuscarBtn.setStyle(base + estiloNav(BUSCAR.equals(nombre)));
        navPerfilBtn.setStyle(base + estiloNav(PERFIL.equals(nombre)));
    }

    private String estiloNav(boolean activo) {
        return activo
                ? "-fx-background-color: " + UIConstants.COLOR_PRIMARIO_CLARO + "; -fx-text-fill: " + UIConstants.COLOR_PRIMARIO + "; -fx-font-weight: bold;"
                : "-fx-background-color: transparent; -fx-text-fill: " + UIConstants.COLOR_TEXTO_GRIS + ";";
    }

    private String nombreLegible(String nombre) {
        switch (nombre) {
            case FEED: return "Feed principal";
            case PERFIL: return "Perfil";
            case BUSCAR: return "Buscador";
            case DETALLE: return "Detalle de libro";
            case AGREGAR: return "Agregar libro";
            case CONFIG: return "Configuración";
            default: return nombre;
        }
    }

    // ---- Navegación entre pantallas invocada por las vistas hijas ----

    public void mostrarPerfil(Usuario usuario) {
        usuarioPerfilMostrado = usuario;
        perfilView.cargarUsuario(usuario);
        mostrarPantalla(PERFIL);
    }

    public void mostrarLibro(Libro libro) {
        libroDetalleMostrado = libro;
        libroDetalleView.cargarLibro(libro);
        mostrarPantalla(DETALLE);
    }

    /** Abre el formulario de agregar libro/reseña. Si libro != null, viene precargado. */
    public void mostrarFormularioAgregar(Libro libro) {
        agregarLibroView.cargarFormulario(libro);
        mostrarPantalla(AGREGAR);
    }

    public void refrescarFeed() {
        feedView.refrescar();
    }

    public FeedView getFeedView() {
        return feedView;
    }

    /**
     * Cambia entre modo claro/oscuro y reconstruye toda la interfaz para
     * que el nuevo tema se refleje de inmediato en las 6 pantallas
     * (heurística #4: Consistencia y estándares — ninguna pantalla se
     * queda "a medio camino" entre temas).
     */
    public void aplicarTema(boolean oscuro) {
        UIConstants.aplicarTema(oscuro);
        construirContenido();

        // Restaurar el contexto de navegación que tenía el usuario antes del cambio
        if (PERFIL.equals(pantallaActual) && usuarioPerfilMostrado != null) {
            mostrarPerfil(usuarioPerfilMostrado);
        } else if (DETALLE.equals(pantallaActual) && libroDetalleMostrado != null) {
            mostrarLibro(libroDetalleMostrado);
        } else {
            mostrarPantalla(pantallaActual);
        }
    }
}
