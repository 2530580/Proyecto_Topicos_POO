package com.bookapp;

import com.bookapp.ui.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Punto de entrada de la aplicación "Booklyn".
 * Avance con 5 pantallas: Feed, Perfil, Detalle de libro, Agregar libro
 * y Buscador, cumpliendo al menos 5 heurísticas de Nielsen (ver README).
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        MainView mainView = new MainView();
        Scene scene = new Scene(mainView, 1024, 720);

        stage.setTitle("Booklyn - Tu comunidad lectora");
        stage.setScene(scene);
        stage.setMinWidth(880);
        stage.setMinHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
