package com.bookapp.ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

/**
 * Estilos y componentes reutilizables para que TODAS las pantallas
 * mantengan la misma apariencia (heurística #4 de Nielsen: Consistencia
 * y estándares).
 *
 * Soporta modo claro/oscuro (heurística #2: correspondencia con
 * convenciones que el usuario ya conoce de otras apps, y respeta su
 * preferencia de sistema). Los colores YA NO son "final": al llamar
 * aplicarTema(...) se reasignan y las pantallas se reconstruyen desde
 * MainView para reflejar el cambio.
 */
public final class UIConstants {

    private UIConstants() {
    }

    // ---- Paleta CLARA ----
    private static final String CLARO_PRIMARIO = "#5B3CC4";
    private static final String CLARO_PRIMARIO_CLARO = "#EFEAFB";
    private static final String CLARO_FONDO = "#F7F7FA";
    private static final String CLARO_TARJETA = "#FFFFFF";
    private static final String CLARO_TEXTO = "#242430";
    private static final String CLARO_TEXTO_GRIS = "#78788A";
    private static final String CLARO_EXITO = "#2EA05A";
    private static final String CLARO_ERROR = "#C83232";
    private static final String CLARO_ESTRELLA = "#FFB400";
    private static final String CLARO_BORDE = "#E4E4EC";

    // ---- Paleta OSCURA ----
    private static final String OSCURO_PRIMARIO = "#8C6FE0";
    private static final String OSCURO_PRIMARIO_CLARO = "#2E2748";
    private static final String OSCURO_FONDO = "#17171F";
    private static final String OSCURO_TARJETA = "#1F1F2B";
    private static final String OSCURO_TEXTO = "#F0F0F5";
    private static final String OSCURO_TEXTO_GRIS = "#A0A0B2";
    private static final String OSCURO_EXITO = "#4FC97F";
    private static final String OSCURO_ERROR = "#E2645F";
    private static final String OSCURO_ESTRELLA = "#FFC94D";
    private static final String OSCURO_BORDE = "#33334A";

    private static boolean modoOscuro = false;

    public static String COLOR_PRIMARIO = CLARO_PRIMARIO;
    public static String COLOR_PRIMARIO_CLARO = CLARO_PRIMARIO_CLARO;
    public static String COLOR_FONDO = CLARO_FONDO;
    public static String COLOR_TARJETA = CLARO_TARJETA;
    public static String COLOR_TEXTO = CLARO_TEXTO;
    public static String COLOR_TEXTO_GRIS = CLARO_TEXTO_GRIS;
    public static String COLOR_EXITO = CLARO_EXITO;
    public static String COLOR_ERROR = CLARO_ERROR;
    public static String COLOR_ESTRELLA = CLARO_ESTRELLA;
    public static String COLOR_BORDE = CLARO_BORDE;

    public static String FUENTE_TITULO;
    public static String FUENTE_SUBTITULO;
    public static String FUENTE_NORMAL;
    public static String FUENTE_GRIS;
    public static String FUENTE_ERROR;
    public static String ESTILO_TARJETA;

    static {
        recalcularEstilosDerivados();
    }

    private static void recalcularEstilosDerivados() {
        FUENTE_TITULO = "-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_SUBTITULO = "-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_NORMAL = "-fx-font-size: 13px; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_GRIS = "-fx-font-size: 12px; -fx-text-fill: " + COLOR_TEXTO_GRIS + ";";
        FUENTE_ERROR = "-fx-font-size: 11px; -fx-text-fill: " + COLOR_ERROR + ";";
        ESTILO_TARJETA = "-fx-background-color: " + COLOR_TARJETA + "; -fx-background-radius: 10; "
                + "-fx-border-color: " + COLOR_BORDE + "; -fx-border-radius: 10; "
                + "-fx-padding: 14;";
    }

    public static boolean isModoOscuro() {
        return modoOscuro;
    }

    /** Aplica el tema indicado y recalcula todos los estilos derivados. */
    public static void aplicarTema(boolean oscuro) {
        modoOscuro = oscuro;
        if (oscuro) {
            COLOR_PRIMARIO = OSCURO_PRIMARIO;
            COLOR_PRIMARIO_CLARO = OSCURO_PRIMARIO_CLARO;
            COLOR_FONDO = OSCURO_FONDO;
            COLOR_TARJETA = OSCURO_TARJETA;
            COLOR_TEXTO = OSCURO_TEXTO;
            COLOR_TEXTO_GRIS = OSCURO_TEXTO_GRIS;
            COLOR_EXITO = OSCURO_EXITO;
            COLOR_ERROR = OSCURO_ERROR;
            COLOR_ESTRELLA = OSCURO_ESTRELLA;
            COLOR_BORDE = OSCURO_BORDE;
        } else {
            COLOR_PRIMARIO = CLARO_PRIMARIO;
            COLOR_PRIMARIO_CLARO = CLARO_PRIMARIO_CLARO;
            COLOR_FONDO = CLARO_FONDO;
            COLOR_TARJETA = CLARO_TARJETA;
            COLOR_TEXTO = CLARO_TEXTO;
            COLOR_TEXTO_GRIS = CLARO_TEXTO_GRIS;
            COLOR_EXITO = CLARO_EXITO;
            COLOR_ERROR = CLARO_ERROR;
            COLOR_ESTRELLA = CLARO_ESTRELLA;
            COLOR_BORDE = CLARO_BORDE;
        }
        recalcularEstilosDerivados();
    }

    /** Botón principal (acción destacada) — mismo estilo en toda la app. */
    public static Button botonPrimario(String texto) {
        Button b = new Button(texto);
        String estiloBase = "-fx-background-color: " + COLOR_PRIMARIO + "; -fx-text-fill: white; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18 9 18;"
                + "-fx-cursor: hand;";
        b.setStyle(estiloBase);
        // Se guarda el estilo base fijo para que el hover siempre parta del mismo punto
        // (evita ir concatenando "-fx-opacity" cada vez que el mouse entra/sale).
        b.setOnMouseEntered(e -> b.setStyle(estiloBase + "-fx-opacity: 0.88;"));
        b.setOnMouseExited(e -> b.setStyle(estiloBase));
        return b;
    }

    /** Botón secundario (acciones de menor jerarquía, ej. "Cancelar"). */
    public static Button botonSecundario(String texto) {
        Button b = new Button(texto);
        b.setStyle("-fx-background-color: " + COLOR_PRIMARIO_CLARO + "; -fx-text-fill: " + COLOR_PRIMARIO + "; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18 9 18;"
                + "-fx-cursor: hand;");
        return b;
    }

    /** Botón de texto simple, usado por ejemplo para "Volver". */
    public static Button botonTexto(String texto) {
        Button b = new Button(texto);
        b.setStyle("-fx-background-color: transparent; -fx-text-fill: " + COLOR_PRIMARIO + "; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;");
        return b;
    }

    public static Label titulo(String texto) {
        Label l = new Label(texto);
        l.setStyle(FUENTE_TITULO);
        return l;
    }

    public static Label subtitulo(String texto) {
        Label l = new Label(texto);
        l.setStyle(FUENTE_SUBTITULO);
        return l;
    }

    public static Label textoGris(String texto) {
        Label l = new Label(texto);
        l.setStyle(FUENTE_GRIS);
        return l;
    }

    public static Label espaciador(double alto) {
        Label l = new Label();
        l.setMinHeight(alto);
        return l;
    }

    public static Region relleno() {
        Region r = new Region();
        javafx.scene.layout.HBox.setHgrow(r, javafx.scene.layout.Priority.ALWAYS);
        return r;
    }

    /** Devuelve una cadena "★★★★☆" según la calificación 0 a 5. */
    public static String estrellas(double calificacion) {
        int redondeado = (int) Math.round(calificacion);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i <= redondeado ? "\u2605" : "\u2606");
        }
        return sb.toString();
    }

    /** Círculo de avatar con iniciales, coloreado de forma determinística por texto. */
    public static javafx.scene.layout.StackPane avatar(String iniciales, double tamano) {
        String[] paleta = {"#5B3CC4", "#C4783C", "#2EA05A", "#466EA0", "#C83232", "#8A5B8A"};
        int idx = Math.abs(iniciales.hashCode()) % paleta.length;
        javafx.scene.shape.Circle circulo = new javafx.scene.shape.Circle(tamano / 2);
        circulo.setFill(javafx.scene.paint.Color.web(paleta[idx]));
        Label texto = new Label(iniciales);
        texto.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: " + (tamano * 0.38) + "px;");
        javafx.scene.layout.StackPane stack = new javafx.scene.layout.StackPane(circulo, texto);
        stack.setMinSize(tamano, tamano);
        stack.setMaxSize(tamano, tamano);
        return stack;
    }
}
