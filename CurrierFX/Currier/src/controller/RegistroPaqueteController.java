package controller;

import java.util.ArrayList;

import javafx.application.Platform;
import javafx.fxml.*;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

import utils.*;
import model.*;

public class RegistroPaqueteController {

    @FXML
    private Label lblTitulo;

    @FXML
    private  TextField txtCodigo;

    @FXML
    private TextField txtDestinatario;

    @FXML 
    private TextField txtPeso;

    @FXML
    private Button btCargar;

    @FXML
    private Button btGuardar;

    @FXML
    private ComboBox<String> cmbDestino;

    @FXML
    private Label lblMensaje;

    @FXML
    private ProgressBar progresoBar;

    private boolean guardado = false;


    @FXML
    private void initialize(){

        lblTitulo.setText("Registrar Paquete");

        txtCodigo.setPromptText("Ingrese el codigo del paquete");
        txtDestinatario.setPromptText("Ingrese el nombre del destinatario");
        txtPeso.setPromptText("Ingrese el peso del paquete");

        progresoBar.setProgress(0);

        cargarDestinos();
    }

    @FXML

    private void cargarDestinos(){

        cmbDestino.getItems().clear();

        ArrayList<Destino> destinos = ArchivoUtil.leerListaDestinos();

        for(Destino d : destinos){
            cmbDestino.getItems().add(d.getNombre());
        }

        lblMensaje.setText("Destinos cargados: " + destinos.size());

    }

    @FXML

    private void guardarPaquete(){

        if(guardado){
            return;
        }
        String codigoTxt = txtCodigo.getText();
        String destinatario = txtDestinatario.getText();
        String pesoTxt = txtPeso.getText();
        String destino = cmbDestino.getValue();

        if(codigoTxt == null || codigoTxt.isEmpty() || destinatario == null || destinatario.isEmpty()
        || pesoTxt == null || pesoTxt.isEmpty() || destino == null){

            lblMensaje.setText("No debe dejar ningún campo vacío");
            return;
        }

        int codigo = 0;
        double peso = 0.0;

        try{

           codigo = Integer.parseInt(codigoTxt);
           peso = Double.parseDouble(pesoTxt);
                     
        }catch(NumberFormatException e){

        System.out.println("Error: Debe ingresar un valor numerico");
        }

        Paquete paquete = new Paquete(codigo, destinatario, peso, destino);
        guardado = true;

        progresoBar.setProgress(0);
        lblMensaje.setText("Guardando paquete...");

        Thread carga = new Thread(() -> {

            try{

                for(int i = 1; i <= 10 ; i++){

                    Thread.sleep(200);
                    double avance = i / 10.0;
                    Platform.runLater(() -> progresoBar.setProgress(avance));
                }

                ArchivoUtil.guardarPaquete(paquete);
                Platform.runLater(() ->{

                    lblMensaje.setText("Paquetes guardados: " + paquete.getCodigo());
                    txtCodigo.clear();
                    txtPeso.clear();
                    txtDestinatario.clear();
                    cmbDestino.setValue(null);
                    guardado = false;

                });
            }catch(InterruptedException e){

                Platform.runLater(() -> {
                    lblMensaje.setText("Error al guardar: " + e.getMessage());
                    guardado = false;

                });
            }

        });
        carga.setDaemon(true);
        carga.start();
    }    


    @FXML
    private void ventanaRegistroPaquetes(){


    }

    @FXML 
    private void ventanaRegistroDestinos(){

        Navegacion.abrirVentana("/view/registro_destino.fxml", "Registrar Destino");
    }

    @FXML
    private void ventanaConsultaPaquetes(){

        Navegacion.abrirVentana("/view/consulta_paquete.fxml", "Consulta de paquetes");
    }

    @FXML
    private void ventanaConsultaDestinos(){

        Navegacion.abrirVentana("/view/consulta_destino.fxml","Consulta de destinos");
    }

    @FXML
    private void salir(){

        Platform.exit();
    }
}
