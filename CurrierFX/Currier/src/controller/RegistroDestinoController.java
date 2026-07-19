package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ListView;
import java.util.*;
import model.Destino;
import utils.ArchivoUtil;

public class RegistroDestinoController {

    @FXML
    private TextField txtDestino;

    @FXML
    private Label lblMensaje;

    @FXML
    ListView<String> lvDestino;

    @FXML
    private Button btGuardar;

    @FXML
    private Button btCargar;

    private boolean guardado = false;

    @FXML
    private void initialize(){
        lblMensaje.setText("Esperando información");
    }

    @FXML
    private void guardarDestino(){

        if(guardado){
            return;
        }

        String nombreDestino = txtDestino.getText().trim();
        if(nombreDestino.isEmpty()){

            lblMensaje.setText("Debe de ingresar un destino");
            return;
        }

        Destino destino = new Destino(nombreDestino);
        guardado = true;
            
        ArchivoUtil.guardarDestino(destino);
        lblMensaje.setText("Destino guardado correctamente " + nombreDestino);
        txtDestino.clear();
        
    }

    @FXML
    private void cargarDestino(){

        lvDestino.getItems().clear();

        ArrayList<Destino> destinos = ArchivoUtil.leerListaDestinos();

            for(Destino d : destinos){

                lvDestino.getItems().add(d.getNombre());
            }

        lblMensaje.setText("Destinos cargados: " + destinos.size());
    }
    
}


