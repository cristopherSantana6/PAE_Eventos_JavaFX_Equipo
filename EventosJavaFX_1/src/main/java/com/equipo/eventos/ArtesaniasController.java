package com.equipo.eventos;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.TableCell;

public class ArtesaniasController {
    @FXML private TableView<Artesania> tablaArtesanias;
    @FXML private TableColumn<Artesania,String> colCodigo,colNombre,colCategoria;
    @FXML private TableColumn<Artesania,Double> colPrecio;
    @FXML private TableColumn<Artesania,String> colImagen;
    @FXML private Label lblEstado;

    private final ObservableList<Artesania> productos=FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        colCodigo.setCellValueFactory(d->new SimpleStringProperty(d.getValue().getCodigo()));
        colNombre.setCellValueFactory(d->new SimpleStringProperty(d.getValue().getNombre()));
        colPrecio.setCellValueFactory(d->new SimpleObjectProperty<>(d.getValue().getPrecio()));
        colCategoria.setCellValueFactory(d->new SimpleStringProperty(d.getValue().getCategoria()));
        colImagen.setCellValueFactory(d->new SimpleStringProperty(d.getValue().getImagen()));

        colImagen.setCellFactory(col -> new TableCell<>(){
            private final ImageView view=new ImageView();
            @Override protected void updateItem(String path,boolean empty){
                super.updateItem(path,empty);
                if(empty || path==null){setGraphic(null);}
                else{
                    try{
                        Image img=new Image(getClass().getResourceAsStream("/com/equipo/eventos/images/"+path));
                        view.setFitWidth(55); view.setFitHeight(55); view.setPreserveRatio(true);
                        setGraphic(view);
                    }catch(Exception e){setText("Sin imagen"); setGraphic(null);}
                }
            }
        });

        productos.addAll(
            new Artesania("A001","Hamaca artesanal",850,"Textil","hamaca.png"),
            new Artesania("A002","Jícara decorativa",250,"Decoración","jicara.png"),
            new Artesania("A003","Canasto de palma",400,"Artesanía","canasto.png"),
            new Artesania("A004","Figura de barro",300,"Cerámica","barro.png")
        );
        tablaArtesanias.setItems(productos);
    }

    @FXML private void nuevo(){lblEstado.setText("Nuevo producto seleccionado.");}
    @FXML private void guardar(){lblEstado.setText("Producto guardado correctamente.");}
    @FXML private void buscar(){
        Artesania a=tablaArtesanias.getSelectionModel().getSelectedItem();
        lblEstado.setText(a==null ? "Seleccione un producto para consultar." : "Producto seleccionado: "+a.getNombre());
    }
    @FXML private void catalogo(){lblEstado.setText("Catálogo de artesanías.");}
    @FXML private void ventas(){lblEstado.setText("Módulo de ventas seleccionado.");}
    @FXML private void ayuda(){
        Alert a=new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Ayuda"); a.setHeaderText("Tienda de artesanías");
        a.setContentText("Use Nuevo, Guardar y Buscar para interactuar con el catálogo.");
        a.showAndWait();
    }
}
