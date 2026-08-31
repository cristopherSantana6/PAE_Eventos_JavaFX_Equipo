package com.equipo.eventos;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ArtesaniasController {
    @FXML private TableView<Artesania> tablaArtesanias;
    @FXML private TableColumn<Artesania,String> colCodigo;
    @FXML private TableColumn<Artesania,String> colNombre;
    @FXML private TableColumn<Artesania,Double> colPrecio;
    @FXML private TableColumn<Artesania,String> colCategoria;
    @FXML private Label lblEstado;

    private final ObservableList<Artesania> productos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colPrecio.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getPrecio()));
        colCategoria.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCategoria()));

        productos.addAll(
            new Artesania("A001","Hamaca artesanal",850,"Textil"),
            new Artesania("A002","Jícara decorativa",250,"Decoración"),
            new Artesania("A003","Canasto de palma",400,"Artesanía"),
            new Artesania("A004","Figura de barro",300,"Cerámica")
        );
        tablaArtesanias.setItems(productos);
    }

    @FXML
    private void nuevo(ActionEvent event) {
        lblEstado.setText("Nuevo producto seleccionado.");
    }

    @FXML
    private void guardar(ActionEvent event) {
        lblEstado.setText("Producto guardado correctamente.");
    }

    @FXML
    private void buscar(ActionEvent event) {
        if (tablaArtesanias.getSelectionModel().getSelectedItem() != null) {
            Artesania a = tablaArtesanias.getSelectionModel().getSelectedItem();
            lblEstado.setText("Producto seleccionado: " + a.getNombre());
        } else {
            lblEstado.setText("Seleccione un producto para consultar.");
        }
    }

    @FXML
    private void catalogo(ActionEvent event) {
        lblEstado.setText("Catálogo de artesanías.");
    }

    @FXML
    private void ventas(ActionEvent event) {
        lblEstado.setText("Módulo de ventas seleccionado.");
    }

    @FXML
    private void ayuda(ActionEvent event) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Ayuda");
        alerta.setHeaderText("Tienda de artesanías");
        alerta.setContentText("Use Nuevo, Guardar y Buscar para interactuar con el catálogo.");
        alerta.showAndWait();
    }
}
