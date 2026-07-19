package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import java.util.*;
import javafx.scene.control.Button;

import model.Destino;
import utils.ArchivoUtil;

public class ConsultaDestinoController {
    
    @FXML
    private ListView<String> lvDestino;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btCargar;

    @FXML
    private void initialize(){

        lblMensaje.setText("Pusle el botón para ver los destnos registrados ");
    }

    @FXML
    private void cargarDestino(){

        lvDestino.getItems().clear();

        ArrayList<Destino> destinos = ArchivoUtil.leerListaDestinos();
        for(Destino d : destinos){
            lvDestino.getItems().add(d.getNombre());
        }
        lblMensaje.setText("Destinos guardados: " + destinos.size());

    }


}
