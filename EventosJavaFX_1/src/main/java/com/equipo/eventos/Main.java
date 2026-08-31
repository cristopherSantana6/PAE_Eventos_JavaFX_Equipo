package com.equipo.eventos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        TabPane tabs = new TabPane();

        Tab inventario = new Tab("Inventario",
                FXMLLoader.load(Main.class.getResource("/com/equipo/eventos/inventario.fxml")));
        Tab cafe = new Tab("Recepción de café",
                FXMLLoader.load(Main.class.getResource("/com/equipo/eventos/cafe.fxml")));
        Tab artesanias = new Tab("Artesanías",
                FXMLLoader.load(Main.class.getResource("/com/equipo/eventos/artesanias.fxml")));

        inventario.setClosable(false);
        cafe.setClosable(false);
        artesanias.setClosable(false);

        tabs.getTabs().addAll(inventario, cafe, artesanias);

        Scene scene = new Scene(tabs, 1000, 700);
        stage.setTitle("Eventos JavaFX");
        stage.setScene(scene);
        stage.setMinWidth(850);
        stage.setMinHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
