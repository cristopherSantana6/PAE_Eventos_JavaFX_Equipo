package com.equipo.eventos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class CafeController {
    @FXML private TableView<Lote> tablaLotes;
    @FXML private TableColumn<Lote,String> colCodigo;
    @FXML private TableColumn<Lote,String> colProductor;
    @FXML private TableColumn<Lote,Double> colPeso;
    @FXML private TableColumn<Lote,String> colCalidad;

    private final ObservableList<Lote> lotes = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colProductor.setCellValueFactory(new PropertyValueFactory<>("productor"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colCalidad.setCellValueFactory(new PropertyValueFactory<>("calidad"));

        lotes.addAll(
            new Lote("L001","Juan Pérez",50,"Premium"),
            new Lote("L002","María López",40,"Comercial"),
            new Lote("L003","Carlos García",65,"Premium")
        );
        tablaLotes.setItems(lotes);

        tablaLotes.setOnMouseClicked(this::seleccionarLote);

        MenuItem editar = new MenuItem("Editar");
        MenuItem eliminar = new MenuItem("Eliminar");

        editar.setOnAction(e -> editarLote());
        eliminar.setOnAction(e -> eliminarLote());

        tablaLotes.setContextMenu(new ContextMenu(editar, eliminar));
    }

    private void seleccionarLote(MouseEvent event) {
        if (event.getClickCount() == 1) {
            Lote lote = tablaLotes.getSelectionModel().getSelectedItem();
            if (lote != null) {
                mostrarDetalles(lote);
            }
        }
    }

    private void mostrarDetalles(Lote lote) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Detalle del lote");
        alerta.setHeaderText("Lote " + lote.getCodigo());
        alerta.setContentText(
            "Productor: " + lote.getProductor() +
            "\nPeso: " + lote.getPeso() + " kg" +
            "\nCalidad: " + lote.getCalidad()
        );
        alerta.showAndWait();
    }

    private void editarLote() {
        Lote seleccionado = tablaLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un lote para editar.");
            return;
        }
        mostrarMensaje("Función de edición preparada para el lote " + seleccionado.getCodigo() + ".");
    }

    private void eliminarLote() {
        Lote seleccionado = tablaLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un lote para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("Eliminar lote " + seleccionado.getCodigo());
        confirmacion.setContentText("¿Está seguro de que desea eliminar este lote?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            lotes.remove(seleccionado);
        }
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
