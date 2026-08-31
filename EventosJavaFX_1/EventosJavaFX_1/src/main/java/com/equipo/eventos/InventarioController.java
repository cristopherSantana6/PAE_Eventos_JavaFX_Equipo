package com.equipo.eventos;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class InventarioController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtBuscar;
    @FXML private Button btnGuardar;

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colCantidad;

    private final ObservableList<Producto> productos =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCodigo()));

        colNombre.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombre()));

        colPrecio.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getPrecio()));

        colCantidad.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getCantidad()));

        tablaProductos.setItems(productos);
    }

    @FXML
    private void guardarProducto(ActionEvent event) {
        if (txtCodigo.getText().trim().isEmpty()
                || txtNombre.getText().trim().isEmpty()
                || txtPrecio.getText().trim().isEmpty()
                || txtCantidad.getText().trim().isEmpty()) {
            mostrarAlerta("Campos incompletos",
                    "Debe completar todos los campos.");
            return;
        }

        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            if (precio < 0 || cantidad < 0) {
                mostrarAlerta("Valores inválidos",
                        "El precio y la cantidad no pueden ser negativos.");
                return;
            }

            for (Producto producto : productos) {
                if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                    mostrarAlerta("Código duplicado",
                            "Ya existe un producto con ese código.");
                    return;
                }
            }

            productos.add(new Producto(codigo, nombre, precio, cantidad));
            limpiarCampos();

        } catch (NumberFormatException e) {
            mostrarAlerta("Datos inválidos",
                    "Precio debe ser decimal y cantidad debe ser un número entero.");
        }
    }

    @FXML
    private void buscarProducto(KeyEvent event) {
        if (event.getCode() != KeyCode.ENTER) {
            return;
        }

        String codigoBuscado = txtBuscar.getText().trim();

        if (codigoBuscado.isEmpty()) {
            mostrarAlerta("Búsqueda",
                    "Ingrese un código para buscar.");
            return;
        }

        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                tablaProductos.getSelectionModel().select(producto);
                tablaProductos.scrollTo(producto);
                return;
            }
        }

        mostrarAlerta("No encontrado",
                "No existe un producto con ese código.");
    }

    @FXML
    private void limpiarBusqueda(ActionEvent event) {
        txtBuscar.clear();
        tablaProductos.getSelectionModel().clearSelection();
    }

    private void limpiarCampos() {
        txtCodigo.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtCantidad.clear();
        txtCodigo.requestFocus();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
