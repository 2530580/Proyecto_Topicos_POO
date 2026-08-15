package com.bookapp.ui;

import com.bookapp.model.DataStore;
import com.bookapp.model.Usuario;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Pantalla 6: Configuración de la cuenta y apariencia de la app.
 *
 * Es la pantalla que resuelve el "desafío principal de diseño" del equipo:
 * un sistema de componentes completo con modo oscuro/claro alternable,
 * consistente en todas las pantallas (heurística #4).
 *
 * Heurísticas aplicadas aquí:
 *  - #2 Correspondencia entre el sistema y el mundo real: se usa el
 *    lenguaje y el ícono (☀ / 🌙) que el usuario ya reconoce de otras
 *    apps para referirse al modo claro/oscuro, en vez de tecnicismos.
 *  - #10 Ayuda y documentación: breve texto explicativo bajo cada
 *    control para que el usuario entienda el efecto del cambio sin
 *    tener que probarlo a ciegas.
 *  - #1 Visibilidad del estado del sistema: el toggle siempre refleja
 *    con claridad (texto + ícono) el modo activo en este momento.
 */
public class ConfiguracionView extends VBox {

    private final MainView mainView;
    private final ToggleButton toggleTema = new ToggleButton();

    public ConfiguracionView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(16);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");
        construirUI();
    }

    private void construirUI() {
        Button volverBtn = UIConstants.botonTexto("← Volver");
        volverBtn.setOnAction(e -> mainView.mostrarPantalla(MainView.FEED));

        Label titulo = UIConstants.titulo("Configuración");
        Label subtitulo = UIConstants.textoGris("Personaliza tu experiencia en Booklyn");

        VBox tarjetaApariencia = seccionApariencia();
        VBox tarjetaCuenta = seccionCuenta();

        getChildren().addAll(volverBtn, titulo, subtitulo, UIConstants.espaciador(4),
                tarjetaApariencia, tarjetaCuenta);
    }

    private VBox seccionApariencia() {
        Label encabezado = UIConstants.subtitulo("🎨 Apariencia");

        Label ayudaTema = UIConstants.textoGris(
                "El modo oscuro reduce el brillo de la pantalla; útil en ambientes con poca luz. "
                        + "El cambio se aplica de inmediato a toda la app.");
        ayudaTema.setWrapText(true);

        actualizarTextoToggle();
        toggleTema.setSelected(UIConstants.isModoOscuro());
        toggleTema.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 20; "
                + "-fx-padding: 11 22 11 22; -fx-cursor: hand; -fx-background-color: "
                + (UIConstants.isModoOscuro() ? UIConstants.GRADIENTE_PRIMARIO : UIConstants.COLOR_PRIMARIO_CLARO)
                + "; -fx-text-fill: " + (UIConstants.isModoOscuro() ? "white" : UIConstants.COLOR_PRIMARIO) + ";");
        toggleTema.setOnAction(e -> {
            mainView.aplicarTema(toggleTema.isSelected());
            // La vista se reconstruye desde MainView; este listener no necesita hacer más.
        });

        HBox filaToggle = new HBox(12, toggleTema);
        filaToggle.setAlignment(Pos.CENTER_LEFT);

        VBox contenido = new VBox(10, filaToggle, ayudaTema);

        VBox tarjeta = new VBox(12, encabezado, contenido);
        tarjeta.setStyle(UIConstants.ESTILO_TARJETA);
        tarjeta.setMaxWidth(560);
        return tarjeta;
    }

    private void actualizarTextoToggle() {
        toggleTema.setText(UIConstants.isModoOscuro() ? "🌙  Modo oscuro activado" : "☀  Modo claro activado");
    }

    private VBox seccionCuenta() {
        Usuario actual = DataStore.getInstancia().getUsuarioActual();
        Label encabezado = UIConstants.subtitulo("👤 Cuenta");

        Label nombre = new Label(actual.getNombre() + "  (@" + actual.getUsername() + ")");
        nombre.setStyle(UIConstants.FUENTE_NORMAL);

        Label ayudaCuenta = UIConstants.textoGris(
                "Sesión activa en este dispositivo. Próximamente: notificaciones y privacidad.");
        ayudaCuenta.setWrapText(true);

        HBox filaCuenta = new HBox(12, UIConstants.avatar(actual.getIniciales(), 40), nombre);
        filaCuenta.setAlignment(Pos.CENTER_LEFT);

        VBox tarjeta = new VBox(10, encabezado, filaCuenta, ayudaCuenta);
        tarjeta.setStyle(UIConstants.ESTILO_TARJETA);
        tarjeta.setMaxWidth(560);
        return tarjeta;
    }
}
