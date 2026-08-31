package com.equipo.eventos;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class InventarioController {
    @FXML private TextField txtCodigo, txtNombre, txtPrecio, txtCantidad, txtBuscar;
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto,String> colCodigo, colNombre;
    @FXML private TableColumn<Producto,Double> colPrecio;
    @FXML private TableColumn<Producto,Integer> colCantidad;

    private final ObservableList<Producto> productos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colPrecio.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getPrecio()));
        colCantidad.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getCantidad()));
        tablaProductos.setItems(productos);
    }

    @FXML
    private void guardarProducto(ActionEvent event) {
        if (txtCodigo.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()
                || txtPrecio.getText().trim().isEmpty() || txtCantidad.getText().trim().isEmpty()) {
            alerta("Campos incompletos", "Debe completar todos los campos.");
            return;
        }
        try {
            String codigo=txtCodigo.getText().trim();
            String nombre=txtNombre.getText().trim();
            double precio=Double.parseDouble(txtPrecio.getText().trim());
            int cantidad=Integer.parseInt(txtCantidad.getText().trim());

            if (precio < 0 || cantidad < 0) {
                alerta("Valores inválidos", "Precio y cantidad no pueden ser negativos.");
                return;
            }
            for (Producto p: productos) {
                if (p.getCodigo().equalsIgnoreCase(codigo)) {
                    alerta("Código duplicado", "Ya existe un producto con ese código.");
                    return;
                }
            }
            productos.add(new Producto(codigo,nombre,precio,cantidad));
            limpiar();
        } catch (NumberFormatException e) {
            alerta("Datos inválidos", "Precio debe ser decimal y cantidad debe ser entero.");
        }
    }

    @FXML
    private void buscarProducto(KeyEvent event) {
        if (event.getCode()!= KeyCode.ENTER) return;
        String codigo=txtBuscar.getText().trim();
        if (codigo.isEmpty()) {
            alerta("Búsqueda", "Ingrese un código y presione ENTER.");
            return;
        }
        for (Producto p: productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                tablaProductos.getSelectionModel().select(p);
                tablaProductos.scrollTo(p);
                return;
            }
        }
        alerta("No encontrado", "No existe un producto con ese código.");
    }

    @FXML
    private void limpiarBusqueda(ActionEvent event) {
        txtBuscar.clear();
        tablaProductos.getSelectionModel().clearSelection();
    }

    private void limpiar() {
        txtCodigo.clear(); txtNombre.clear(); txtPrecio.clear(); txtCantidad.clear();
        txtCodigo.requestFocus();
    }

    private void alerta(String titulo,String mensaje) {
        Alert a=new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(titulo); a.setHeaderText(null); a.setContentText(mensaje); a.showAndWait();
    }
}
