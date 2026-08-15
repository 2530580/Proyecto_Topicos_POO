package com.bookapp.ui;

import com.bookapp.model.DataStore;
import com.bookapp.model.EntradaBiblioteca;
import com.bookapp.model.Libro;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Pantalla 4: Formulario para agregar un libro (nuevo o existente) y
 * dejar una calificación / reseña.
 *
 * Heurísticas aplicadas aquí:
 *  - #5 Prevención de errores: los campos obligatorios se validan ANTES
 *    de guardar y el botón deshabilita acciones inválidas.
 *  - #9 Ayudar a reconocer, diagnosticar y recuperarse de errores:
 *    mensajes de error específicos junto a cada campo, en rojo.
 *  - #3 Control y libertad del usuario: botón "Cancelar" que regresa sin
 *    guardar cambios.
 */
public class AgregarLibroView extends VBox {

    private final MainView mainView;

    private final RadioButton libroExistenteRadio = new RadioButton("Libro existente en el catálogo");
    private final RadioButton libroNuevoRadio = new RadioButton("Es un libro nuevo");

    private final ComboBox<Libro> comboLibros = new ComboBox<>();
    private final Label errorLibroExistente = errorLabel();

    private final TextField tituloField = new TextField();
    private final Label errorTitulo = errorLabel();
    private final TextField autorField = new TextField();
    private final Label errorAutor = errorLabel();
    private final TextField generoField = new TextField();

    private final VBox seccionLibroExistente = new VBox(6);
    private final VBox seccionLibroNuevo = new VBox(6);

    private final ToggleGroup grupoEstrellas = new ToggleGroup();
    private final HBox filaEstrellas = new HBox(4);
    private final Label errorCalificacion = errorLabel();
    private final TextArea comentarioArea = new TextArea();

    private final ComboBox<String> estadoBiblioteca = new ComboBox<>();

    private final Button guardarBtn = UIConstants.botonPrimario("Guardar");

    public AgregarLibroView(MainView mainView) {
        this.mainView = mainView;
        setPadding(new Insets(24));
        setSpacing(16);
        setStyle("-fx-background-color: " + UIConstants.COLOR_FONDO + ";");
        construirUI();
    }

    private void construirUI() {
        Button volverBtn = UIConstants.botonTexto("← Volver");
        volverBtn.setOnAction(e -> mainView.mostrarPantalla(MainView.FEED));

        Label titulo = UIConstants.titulo("Agregar libro y calificación");
        Label subtitulo = UIConstants.textoGris("Comparte lo que estás leyendo con tu comunidad");

        VBox formulario = new VBox(18);
        formulario.setMaxWidth(560);
        formulario.setStyle(UIConstants.ESTILO_TARJETA);
        formulario.setPadding(new Insets(26));

        // --- Selección: libro existente vs. libro nuevo ---
        ToggleGroup grupoTipo = new ToggleGroup();
        libroExistenteRadio.setToggleGroup(grupoTipo);
        libroNuevoRadio.setToggleGroup(grupoTipo);
        libroExistenteRadio.setSelected(true);
        libroExistenteRadio.setStyle(UIConstants.FUENTE_NORMAL);
        libroNuevoRadio.setStyle(UIConstants.FUENTE_NORMAL);

        libroExistenteRadio.selectedProperty().addListener((obs, old, seleccionado) -> {
            seccionLibroExistente.setVisible(seleccionado);
            seccionLibroExistente.setManaged(seleccionado);
            seccionLibroNuevo.setVisible(!seleccionado);
            seccionLibroNuevo.setManaged(!seleccionado);
            limpiarErrores();
            actualizarEstadoGuardar();
        });

        comboLibros.setPromptText("Selecciona un libro del catálogo...");
        comboLibros.setMaxWidth(Double.MAX_VALUE);
        comboLibros.valueProperty().addListener((obs, old, val) -> {
            if (val != null) {
                errorLibroExistente.setText("");
            }
            actualizarEstadoGuardar();
        });
        seccionLibroExistente.getChildren().addAll(
                campoConEtiqueta("Libro *", comboLibros, errorLibroExistente)
        );

        tituloField.setPromptText("Ej. Cien años de soledad");
        tituloField.textProperty().addListener((obs, old, val) -> {
            if (!val.trim().isEmpty()) {
                errorTitulo.setText("");
            }
            actualizarEstadoGuardar();
        });
        autorField.setPromptText("Ej. Gabriel García Márquez");
        autorField.textProperty().addListener((obs, old, val) -> {
            if (!val.trim().isEmpty()) {
                errorAutor.setText("");
            }
            actualizarEstadoGuardar();
        });
        generoField.setPromptText("Ej. Ciencia ficción");
        seccionLibroNuevo.getChildren().addAll(
                campoConEtiqueta("Título del libro *", tituloField, errorTitulo),
                campoConEtiqueta("Autor *", autorField, errorAutor),
                campoConEtiqueta("Género (opcional)", generoField, null)
        );
        seccionLibroNuevo.setVisible(false);
        seccionLibroNuevo.setManaged(false);

        VBox seccionTipoLibro = new VBox(10, libroExistenteRadio, seccionLibroExistente,
                libroNuevoRadio, seccionLibroNuevo);

        // --- Calificación con estrellas ---
        for (int i = 1; i <= 5; i++) {
            ToggleButton estrella = new ToggleButton("☆");
            estrella.setUserData(i);
            estrella.setToggleGroup(grupoEstrellas);
            estrella.setStyle("-fx-font-size: 28px; -fx-background-color: transparent; -fx-text-fill: "
                    + UIConstants.COLOR_ESTRELLA + "; -fx-cursor: hand; -fx-padding: 0 2 0 2;");
            estrella.setOnMouseEntered(e -> previsualizarEstrellas((int) estrella.getUserData()));
            estrella.setOnMouseExited(e -> actualizarEstrellas());
            estrella.selectedProperty().addListener((obs, old, sel) -> actualizarEstrellas());
            filaEstrellas.getChildren().add(estrella);
        }
        grupoEstrellas.selectedToggleProperty().addListener((obs, old, sel) -> {
            actualizarEstrellas();
            if (sel != null) {
                errorCalificacion.setText("");
            }
            actualizarEstadoGuardar();
        });

        comentarioArea.setPromptText("¿Qué te pareció? (opcional)");
        comentarioArea.setPrefRowCount(3);
        comentarioArea.setWrapText(true);
        comentarioArea.setStyle("-fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: "
                + UIConstants.COLOR_BORDE + ";");

        estadoBiblioteca.getItems().addAll(EntradaBiblioteca.LEIDO, EntradaBiblioteca.LEYENDO, EntradaBiblioteca.POR_LEER);
        estadoBiblioteca.setValue(EntradaBiblioteca.LEIDO);
        estadoBiblioteca.setMaxWidth(Double.MAX_VALUE);
        estadoBiblioteca.setStyle("-fx-background-radius: 8; -fx-border-radius: 8;");

        VBox seccionCalificacion = new VBox(8,
                UIConstants.subtitulo("Tu calificación"),
                filaEstrellas, errorCalificacion,
                UIConstants.textoGris("Comentario"),
                comentarioArea,
                UIConstants.textoGris("Agregar a mi biblioteca como"),
                estadoBiblioteca);

        Label botonesEtiqueta = new Label("* Campos obligatorios");
        botonesEtiqueta.setStyle(UIConstants.FUENTE_GRIS);

        Button cancelarBtn = UIConstants.botonSecundario("Cancelar");
        cancelarBtn.setOnAction(e -> {
            limpiarFormulario();
            mainView.mostrarPantalla(MainView.FEED);
        });

        guardarBtn.setOnAction(e -> {
            UIConstants.animarPop(guardarBtn);
            guardar();
        });

        HBox filaBotones = new HBox(10, cancelarBtn, guardarBtn);
        filaBotones.setAlignment(Pos.CENTER_RIGHT);

        formulario.getChildren().addAll(
                UIConstants.subtitulo("¿Qué libro quieres agregar?"),
                seccionTipoLibro,
                new javafx.scene.control.Separator(),
                seccionCalificacion,
                botonesEtiqueta,
                filaBotones
        );

        ScrollPane scroll = new ScrollPane(formulario);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        getChildren().addAll(volverBtn, titulo, subtitulo, scroll);

        actualizarEstadoGuardar();
    }

    /**
     * H5 (Prevención de errores) en su forma más estricta: en vez de esperar a que
     * el usuario presione "Guardar" para decirle qué falta, el botón permanece
     * deshabilitado mientras el formulario no sea válido, y se reactiva de inmediato
     * en cuanto los campos obligatorios quedan completos.
     */
    private void actualizarEstadoGuardar() {
        boolean libroValido = libroExistenteRadio.isSelected()
                ? comboLibros.getValue() != null
                : (!tituloField.getText().trim().isEmpty() && !autorField.getText().trim().isEmpty());
        boolean calificacionValida = grupoEstrellas.getSelectedToggle() != null;
        guardarBtn.setDisable(!(libroValido && calificacionValida));
    }

    private void actualizarEstrellas() {
        Toggle seleccionado = grupoEstrellas.getSelectedToggle();
        int valor = seleccionado == null ? 0 : (int) seleccionado.getUserData();
        pintarEstrellas(valor);
    }

    /** Vista previa al pasar el mouse sobre una estrella, antes de confirmar el clic. */
    private void previsualizarEstrellas(int valor) {
        pintarEstrellas(valor);
    }

    private void pintarEstrellas(int valor) {
        for (javafx.scene.Node nodo : filaEstrellas.getChildren()) {
            if (nodo instanceof ToggleButton) {
                ToggleButton tb = (ToggleButton) nodo;
                int valorBoton = (int) tb.getUserData();
                tb.setText(valorBoton <= valor ? "★" : "☆");
            }
        }
    }

    /** Prepara el formulario. Si se pasa un libro, viene precargado desde la vista de detalle
     *  (heurística #6: reconocer en vez de recordar — el usuario no debe re-escribir el libro). */
    public void cargarFormulario(Libro libroPrecargado) {
        limpiarFormulario();

        comboLibros.getItems().setAll(DataStore.getInstancia().getLibros());

        if (libroPrecargado != null) {
            libroExistenteRadio.setSelected(true);
            comboLibros.setValue(libroPrecargado);
            comboLibros.setDisable(true);
            libroNuevoRadio.setDisable(true);
        } else {
            comboLibros.setDisable(false);
            libroNuevoRadio.setDisable(false);
        }
    }

    private void limpiarFormulario() {
        tituloField.clear();
        autorField.clear();
        generoField.clear();
        comentarioArea.clear();
        comboLibros.setValue(null);
        grupoEstrellas.selectToggle(null);
        estadoBiblioteca.setValue(EntradaBiblioteca.LEIDO);
        libroExistenteRadio.setSelected(true);
        limpiarErrores();
    }

    private void limpiarErrores() {
        errorLibroExistente.setText("");
        errorTitulo.setText("");
        errorAutor.setText("");
        errorCalificacion.setText("");
    }

    /** Valida el formulario y, si todo es correcto, guarda los datos (prevención de errores). */
    private void guardar() {
        limpiarErrores();
        boolean valido = true;

        Libro libro = null;

        if (libroExistenteRadio.isSelected()) {
            libro = comboLibros.getValue();
            if (libro == null) {
                errorLibroExistente.setText("Selecciona un libro del catálogo.");
                valido = false;
            }
        } else {
            if (tituloField.getText().trim().isEmpty()) {
                errorTitulo.setText("El título es obligatorio.");
                valido = false;
            }
            if (autorField.getText().trim().isEmpty()) {
                errorAutor.setText("El autor es obligatorio.");
                valido = false;
            }
        }

        Toggle seleccionado = grupoEstrellas.getSelectedToggle();
        if (seleccionado == null) {
            errorCalificacion.setText("Selecciona una calificación de 1 a 5 estrellas.");
            valido = false;
        }

        if (!valido) {
            return; // Se detiene aquí: el usuario ve los mensajes de error junto a cada campo
        }

        if (libroNuevoRadio.isSelected()) {
            String[] paleta = {"#5B3CC4", "#C4783C", "#2EA05A", "#466EA0", "#C83232", "#8A5B8A"};
            String color = paleta[Math.abs(tituloField.getText().hashCode()) % paleta.length];
            String genero = generoField.getText().trim().isEmpty() ? "General" : generoField.getText().trim();
            libro = DataStore.getInstancia().registrarLibroNuevo(
                    tituloField.getText().trim(), autorField.getText().trim(), genero, color);
        }

        int calificacion = (int) grupoEstrellas.getSelectedToggle().getUserData();
        String comentario = comentarioArea.getText().trim().isEmpty()
                ? "Sin comentarios adicionales." : comentarioArea.getText().trim();

        DataStore.getInstancia().registrarResena(libro, calificacion, comentario, estadoBiblioteca.getValue());

        mainView.refrescarFeed();
        mostrarConfirmacion(libro.getTitulo());

        Libro libroGuardado = libro;
        limpiarFormulario();
        mainView.mostrarLibro(libroGuardado); // visibilidad del resultado: vamos directo al libro actualizado
    }

    private void mostrarConfirmacion(String tituloLibro) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Guardado con éxito");
        alerta.setHeaderText(null);
        alerta.setContentText("\"" + tituloLibro + "\" se agregó a tu biblioteca y tu reseña ya es visible en el feed.");
        alerta.showAndWait();
    }

    /**
     * Envuelve un campo (TextField, ComboBox, etc.) con una etiqueta FIJA arriba
     * (no depende del placeholder, que desaparece al escribir) y, si aplica,
     * el label de error debajo.
     *
     * Reglas UX de campos aplicadas aquí:
     *  - Etiqueta siempre arriba del campo.
     *  - Jerarquía visual: la etiqueta es más pequeña y gris que el dato
     *    que el usuario ingresa (el campo en sí usa la fuente normal).
     */
    private VBox campoConEtiqueta(String etiqueta, javafx.scene.control.Control campo, Label error) {
        Label lbl = new Label(etiqueta);
        lbl.setStyle(UIConstants.FUENTE_GRIS + "-fx-font-weight: bold;");
        if (campo instanceof javafx.scene.control.ComboBox
                || campo instanceof TextField) {
            campo.setMaxWidth(Double.MAX_VALUE);
        }
        VBox caja = error != null ? new VBox(4, lbl, campo, error) : new VBox(4, lbl, campo);
        return caja;
    }

    private static Label errorLabel() {
        Label l = new Label();
        l.setStyle(UIConstants.FUENTE_ERROR);
        return l;
    }
}
