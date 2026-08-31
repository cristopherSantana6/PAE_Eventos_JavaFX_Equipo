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
    @FXML private TableColumn<Lote,String> colCodigo,colProductor,colCalidad;
    @FXML private TableColumn<Lote,Double> colPeso;

    private final ObservableList<Lote> lotes=FXCollections.observableArrayList();

    @FXML
    public void initialize(){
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

        MenuItem editar=new MenuItem("Editar");
        MenuItem eliminar=new MenuItem("Eliminar");
        editar.setOnAction(e->editarLote());
        eliminar.setOnAction(e->eliminarLote());
        tablaLotes.setContextMenu(new ContextMenu(editar,eliminar));
    }

    private void seleccionarLote(MouseEvent event){
        if(event.getClickCount()==1){
            Lote lote=tablaLotes.getSelectionModel().getSelectedItem();
            if(lote!=null) mostrarDetalles(lote);
        }
    }

    private void mostrarDetalles(Lote lote){
        Alert a=new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Detalle del lote");
        a.setHeaderText("Lote "+lote.getCodigo());
        a.setContentText("Productor: "+lote.getProductor()+
                "\nPeso: "+lote.getPeso()+" kg\nCalidad: "+lote.getCalidad());
        a.showAndWait();
    }

    private void editarLote(){
        Lote lote=tablaLotes.getSelectionModel().getSelectedItem();
        if(lote==null){mensaje("Seleccione un lote para editar."); return;}

        TextInputDialog productor=new TextInputDialog(lote.getProductor());
        productor.setTitle("Editar lote");
        productor.setHeaderText("Editar "+lote.getCodigo());
        productor.setContentText("Productor:");
        Optional<String> p=productor.showAndWait();
        if(p.isEmpty() || p.get().trim().isEmpty()) return;

        TextInputDialog peso=new TextInputDialog(String.valueOf(lote.getPeso()));
        peso.setTitle("Editar lote");
        peso.setHeaderText("Editar "+lote.getCodigo());
        peso.setContentText("Peso en kg:");
        Optional<String> w=peso.showAndWait();
        if(w.isEmpty()) return;

        try{
            double nuevoPeso=Double.parseDouble(w.get().trim());
            if(nuevoPeso<0) throw new NumberFormatException();
            lote.setProductor(p.get().trim());
            lote.setPeso(nuevoPeso);
            tablaLotes.refresh();
            mensaje("Lote actualizado correctamente.");
        }catch(NumberFormatException ex){
            mensaje("El peso debe ser un número válido y no negativo.");
        }
    }

    private void eliminarLote(){
        Lote lote=tablaLotes.getSelectionModel().getSelectedItem();
        if(lote==null){mensaje("Seleccione un lote para eliminar."); return;}
        Alert c=new Alert(Alert.AlertType.CONFIRMATION);
        c.setTitle("Confirmar eliminación");
        c.setHeaderText("Eliminar lote "+lote.getCodigo());
        c.setContentText("¿Está seguro de que desea eliminar este lote?");
        Optional<ButtonType> r=c.showAndWait();
        if(r.isPresent() && r.get()==ButtonType.OK) lotes.remove(lote);
    }

    private void mensaje(String texto){
        Alert a=new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null); a.setContentText(texto); a.showAndWait();
    }
}
