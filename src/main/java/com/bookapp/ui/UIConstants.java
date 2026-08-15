package com.bookapp.ui;

import javafx.animation.ScaleTransition;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.util.Duration;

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
 *
 * Capa de "pulido visual": sombras suaves, degradados sutiles en
 * acentos, micro-interacciones (hover / press) y una paleta con más
 * carácter que un simple gris plano, para que la app se sienta viva
 * y no como un formulario sin terminar.
 */
public final class UIConstants {

    private UIConstants() {
    }

    // ---- Paleta CLARA ----
    private static final String CLARO_PRIMARIO = "#6D3CE0";
    private static final String CLARO_PRIMARIO_OSCURO = "#5527B8";
    private static final String CLARO_PRIMARIO_CLARO = "#F0EAFC";
    private static final String CLARO_ACENTO = "#FF7A59";
    private static final String CLARO_FONDO = "#F5F4FB";
    private static final String CLARO_TARJETA = "#FFFFFF";
    private static final String CLARO_TEXTO = "#201F2B";
    private static final String CLARO_TEXTO_GRIS = "#75748A";
    private static final String CLARO_EXITO = "#22A06B";
    private static final String CLARO_ERROR = "#E14545";
    private static final String CLARO_ESTRELLA = "#FFB020";
    private static final String CLARO_BORDE = "#E6E3F5";
    private static final String CLARO_SOMBRA = "rgba(93, 58, 187, 0.16)";

    // ---- Paleta OSCURA ----
    private static final String OSCURO_PRIMARIO = "#9D7EFF";
    private static final String OSCURO_PRIMARIO_OSCURO = "#7A5AE0";
    private static final String OSCURO_PRIMARIO_CLARO = "#332A57";
    private static final String OSCURO_ACENTO = "#FF9270";
    private static final String OSCURO_FONDO = "#131019";
    private static final String OSCURO_TARJETA = "#1E1A2B";
    private static final String OSCURO_TEXTO = "#F3F1FA";
    private static final String OSCURO_TEXTO_GRIS = "#A6A2C0";
    private static final String OSCURO_EXITO = "#54D394";
    private static final String OSCURO_ERROR = "#F0756F";
    private static final String OSCURO_ESTRELLA = "#FFC94D";
    private static final String OSCURO_BORDE = "#332C4A";
    private static final String OSCURO_SOMBRA = "rgba(0, 0, 0, 0.45)";

    private static boolean modoOscuro = false;

    public static String COLOR_PRIMARIO = CLARO_PRIMARIO;
    public static String COLOR_PRIMARIO_OSCURO = CLARO_PRIMARIO_OSCURO;
    public static String COLOR_PRIMARIO_CLARO = CLARO_PRIMARIO_CLARO;
    public static String COLOR_ACENTO = CLARO_ACENTO;
    public static String COLOR_FONDO = CLARO_FONDO;
    public static String COLOR_TARJETA = CLARO_TARJETA;
    public static String COLOR_TEXTO = CLARO_TEXTO;
    public static String COLOR_TEXTO_GRIS = CLARO_TEXTO_GRIS;
    public static String COLOR_EXITO = CLARO_EXITO;
    public static String COLOR_ERROR = CLARO_ERROR;
    public static String COLOR_ESTRELLA = CLARO_ESTRELLA;
    public static String COLOR_BORDE = CLARO_BORDE;
    public static String COLOR_SOMBRA = CLARO_SOMBRA;

    public static String FUENTE_TITULO;
    public static String FUENTE_SUBTITULO;
    public static String FUENTE_NORMAL;
    public static String FUENTE_GRIS;
    public static String FUENTE_ERROR;
    public static String ESTILO_TARJETA;
    public static String ESTILO_TARJETA_PLANA;
    public static String GRADIENTE_PRIMARIO;

    static {
        recalcularEstilosDerivados();
    }

    private static void recalcularEstilosDerivados() {
        FUENTE_TITULO = "-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_SUBTITULO = "-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_NORMAL = "-fx-font-size: 13px; -fx-text-fill: " + COLOR_TEXTO + ";";
        FUENTE_GRIS = "-fx-font-size: 12px; -fx-text-fill: " + COLOR_TEXTO_GRIS + ";";
        FUENTE_ERROR = "-fx-font-size: 11px; -fx-text-fill: " + COLOR_ERROR + ";";

        GRADIENTE_PRIMARIO = "linear-gradient(to bottom right, " + COLOR_PRIMARIO + ", " + COLOR_PRIMARIO_OSCURO + ")";

        // Tarjeta "elevada": sombra suave que le da profundidad sin caer en el look plano.
        ESTILO_TARJETA = "-fx-background-color: " + COLOR_TARJETA + "; -fx-background-radius: 14; "
                + "-fx-border-color: " + COLOR_BORDE + "; -fx-border-radius: 14; "
                + "-fx-padding: 16; "
                + "-fx-effect: dropshadow(gaussian, " + COLOR_SOMBRA + ", 16, 0, 0, 4);";

        // Variante sin sombra, para elementos anidados dentro de otra tarjeta.
        ESTILO_TARJETA_PLANA = "-fx-background-color: " + COLOR_TARJETA + "; -fx-background-radius: 10; "
                + "-fx-border-color: " + COLOR_BORDE + "; -fx-border-radius: 10; -fx-padding: 12;";
    }

    public static boolean isModoOscuro() {
        return modoOscuro;
    }

    /** Aplica el tema indicado y recalcula todos los estilos derivados. */
    public static void aplicarTema(boolean oscuro) {
        modoOscuro = oscuro;
        if (oscuro) {
            COLOR_PRIMARIO = OSCURO_PRIMARIO;
            COLOR_PRIMARIO_OSCURO = OSCURO_PRIMARIO_OSCURO;
            COLOR_PRIMARIO_CLARO = OSCURO_PRIMARIO_CLARO;
            COLOR_ACENTO = OSCURO_ACENTO;
            COLOR_FONDO = OSCURO_FONDO;
            COLOR_TARJETA = OSCURO_TARJETA;
            COLOR_TEXTO = OSCURO_TEXTO;
            COLOR_TEXTO_GRIS = OSCURO_TEXTO_GRIS;
            COLOR_EXITO = OSCURO_EXITO;
            COLOR_ERROR = OSCURO_ERROR;
            COLOR_ESTRELLA = OSCURO_ESTRELLA;
            COLOR_BORDE = OSCURO_BORDE;
            COLOR_SOMBRA = OSCURO_SOMBRA;
        } else {
            COLOR_PRIMARIO = CLARO_PRIMARIO;
            COLOR_PRIMARIO_OSCURO = CLARO_PRIMARIO_OSCURO;
            COLOR_PRIMARIO_CLARO = CLARO_PRIMARIO_CLARO;
            COLOR_ACENTO = CLARO_ACENTO;
            COLOR_FONDO = CLARO_FONDO;
            COLOR_TARJETA = CLARO_TARJETA;
            COLOR_TEXTO = CLARO_TEXTO;
            COLOR_TEXTO_GRIS = CLARO_TEXTO_GRIS;
            COLOR_EXITO = CLARO_EXITO;
            COLOR_ERROR = CLARO_ERROR;
            COLOR_ESTRELLA = CLARO_ESTRELLA;
            COLOR_BORDE = CLARO_BORDE;
            COLOR_SOMBRA = CLARO_SOMBRA;
        }
        recalcularEstilosDerivados();
    }

    /** Botón principal (acción destacada) — degradado + sombra + leve "lift" al pasar el mouse. */
    public static Button botonPrimario(String texto) {
        Button b = new Button(texto);
        String estiloBase = "-fx-background-color: " + GRADIENTE_PRIMARIO + "; -fx-text-fill: white; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 10 20 10 20;"
                + "-fx-cursor: hand; -fx-effect: dropshadow(gaussian, " + COLOR_SOMBRA + ", 10, 0, 0, 3);";
        String estiloHover = estiloBase + "-fx-effect: dropshadow(gaussian, " + COLOR_SOMBRA + ", 16, 0, 0, 6);";
        b.setStyle(estiloBase);
        b.setOnMouseEntered(e -> {
            b.setStyle(estiloHover);
            b.setTranslateY(-1);
        });
        b.setOnMouseExited(e -> {
            b.setStyle(estiloBase);
            b.setTranslateY(0);
        });
        return b;
    }

    /** Botón secundario (acciones de menor jerarquía, ej. "Cancelar"). */
    public static Button botonSecundario(String texto) {
        Button b = new Button(texto);
        String base = "-fx-background-color: " + COLOR_PRIMARIO_CLARO + "; -fx-text-fill: " + COLOR_PRIMARIO + "; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 9 18 9 18;"
                + "-fx-cursor: hand;";
        b.setStyle(base);
        b.setOnMouseEntered(e -> b.setStyle(base + "-fx-opacity: 0.85;"));
        b.setOnMouseExited(e -> b.setStyle(base));
        return b;
    }

    /** Botón de texto simple, usado por ejemplo para "Volver". */
    public static Button botonTexto(String texto) {
        Button b = new Button(texto);
        String base = "-fx-background-color: transparent; -fx-text-fill: " + COLOR_PRIMARIO + "; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 4 6 4 0;";
        b.setStyle(base);
        b.setOnMouseEntered(e -> b.setStyle(base + "-fx-underline: true;"));
        b.setOnMouseExited(e -> b.setStyle(base));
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

    /** Círculo de avatar con iniciales y un leve degradado, coloreado de forma determinística por texto. */
    public static javafx.scene.layout.StackPane avatar(String iniciales, double tamano) {
        String[][] paleta = {
                {"#7B4FE0", "#5527B8"}, {"#FF9256", "#E0672E"}, {"#33C489", "#1E9463"},
                {"#5B8EE0", "#3A63B0"}, {"#E85C6B", "#C43040"}, {"#B767C4", "#8A3F97"}
        };
        int idx = Math.abs(iniciales.hashCode()) % paleta.length;
        javafx.scene.shape.Circle circulo = new javafx.scene.shape.Circle(tamano / 2);
        circulo.setFill(javafx.scene.paint.Paint.valueOf(
                "linear-gradient(to bottom right, " + paleta[idx][0] + ", " + paleta[idx][1] + ")"));
        circulo.setEffect(new javafx.scene.effect.DropShadow(6, javafx.scene.paint.Color.web(paleta[idx][1], 0.35)));
        Label texto = new Label(iniciales);
        texto.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: " + (tamano * 0.38) + "px;");
        javafx.scene.layout.StackPane stack = new javafx.scene.layout.StackPane(circulo, texto);
        stack.setMinSize(tamano, tamano);
        stack.setMaxSize(tamano, tamano);
        return stack;
    }

    /**
     * Aplica un efecto "elevar al pasar el mouse" a cualquier nodo que ya tenga
     * ESTILO_TARJETA (o similar): sombra más marcada + leve desplazamiento hacia
     * arriba, para dar retroalimentación de que el elemento es interactivo
     * (refuerza H1: visibilidad del estado / affordance de clic).
     */
    public static void hacerInteractiva(javafx.scene.Node nodo, String estiloBase) {
        String estiloHover = estiloBase.replace(
                "dropshadow(gaussian, " + COLOR_SOMBRA + ", 16, 0, 0, 4)",
                "dropshadow(gaussian, " + COLOR_SOMBRA + ", 22, 0, 0, 8)");
        nodo.setStyle(estiloBase);
        nodo.setCursor(javafx.scene.Cursor.HAND);
        nodo.setOnMouseEntered(e -> {
            nodo.setStyle(estiloHover + "-fx-border-color: " + COLOR_PRIMARIO + ";");
            nodo.setTranslateY(-2);
        });
        nodo.setOnMouseExited(e -> {
            nodo.setStyle(estiloBase);
            nodo.setTranslateY(0);
        });
    }

    /** Pequeña animación de "pop" usada al confirmar una acción (ej. guardar reseña). */
    public static void animarPop(javafx.scene.Node nodo) {
        ScaleTransition st = new ScaleTransition(Duration.millis(160), nodo);
        st.setFromX(0.94);
        st.setFromY(0.94);
        st.setToX(1);
        st.setToY(1);
        st.play();
    }

    /** Insignia/"chip" pequeño de color, usado por ejemplo para el estado de biblioteca o el género. */
    public static Label chip(String texto) {
        Label l = new Label(texto);
        l.setStyle("-fx-background-color: " + COLOR_PRIMARIO_CLARO + "; -fx-text-fill: " + COLOR_PRIMARIO + "; "
                + "-fx-font-size: 11px; -fx-font-weight: bold; -fx-background-radius: 20; -fx-padding: 3 10 3 10;");
        return l;
    }
}
