package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.*;
import model.Paquete;
import utils.ArchivoUtil;

public class ConsultaPaqueteController {

    @FXML
    private TableView<Paquete> tvPaquete;

    @FXML
    private TableColumn<Paquete, Integer> tcCodigo;

    @FXML
    private TableColumn<Paquete, String> tcDestinatario;

    @FXML
    private TableColumn<Paquete, Double> tcPeso;

    @FXML
    private TableColumn<Paquete, String> tcDestino;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btCargar;


    @FXML
    private void initialize(){

        tcCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tcDestinatario.setCellValueFactory(new PropertyValueFactory<>("destinatario"));
        tcPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        tcDestino.setCellValueFactory(new PropertyValueFactory<>("destino"));

        lblMensaje.setText("");
    }

    @FXML
    private void cargarPaquetes(){

        ArrayList<Paquete> paquetes  = ArchivoUtil.leerListaPaquetes();
        ObservableList<Paquete> datos = FXCollections.observableArrayList(paquetes);
        tvPaquete.setItems(datos);

        lblMensaje.setText("Paquetes registrados: " + paquetes.size());

    }


}
