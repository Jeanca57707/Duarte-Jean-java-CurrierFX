package utils;

import java.io.*;
import java.util.*;

import model.Destino;
import model.Paquete;

public class ArchivoUtil {

    public static void guardarPaquete(Paquete paquete){

        try(FileWriter archivo = new FileWriter("paquete.txt", true)){
            
            archivo.write(paquete.getCodigo() + "-" + paquete.getDestinatario() + "-"+ 
              paquete.getPeso() + "-" + paquete.getDestino() + "\n");

            archivo.close();

            System.out.println("Paquete Guardado Correctamente");

        }catch(IOException e){
            System.out.println("Error al guardar los datos del paquete " + e.getMessage());
        }
    }

    public static void guardarDestino(Destino destino){

        try(FileWriter destinos = new FileWriter("destino.txt", true)){

            destinos.write(destino.getNombre() + "\n");
            destinos.close();

            System.out.println("Destino Guardado Correctamente");

        }catch(IOException e){
            System.out.println("Error al guardar el destino " + e.getMessage());
        }
    }

    public static ArrayList<Paquete> leerListaPaquetes(){

        ArrayList<Paquete> paquetes = new ArrayList<>();

        try{

            FileReader archivo = new FileReader("paquete.txt");
            BufferedReader lector = new BufferedReader(archivo);

            String linea;

            while((linea = lector.readLine()) != null){

                String[] partes = linea.split("-");

                if(partes.length == 4){

                    int codigo = 0;
                    double peso = 0.0;

                    try{

                       codigo = Integer.parseInt(partes[0]);
                       peso = Double.parseDouble(partes[2]);
                     
                    }catch(NumberFormatException e){

                        System.out.println("Error: Debe ingresar un valor numerico");
                    }

                    String destinatario = partes[1];
                    String destino = partes[3];

                    Paquete paquete = new Paquete(codigo, destinatario, peso, destino);

                    paquetes.add(paquete);  
                }
            }
            archivo.close();
            lector.close();

        }catch(IOException e){

            System.out.println("Error al cargar el archivo. " + e.getMessage());
        }

        return paquetes;
    }


    public static ArrayList<Destino> leerListaDestinos(){

        ArrayList<Destino> destinos = new ArrayList<>();

        try{

            FileReader archivo = new FileReader("destino.txt");
            BufferedReader lector = new BufferedReader(archivo);

            String linea;

            while((linea = lector.readLine()) != null){

                String nombre = linea;
            
                Destino destino = new Destino(nombre);

                destinos.add(destino);  
                
            }
            archivo.close();
            lector.close();

        }catch(IOException e){

            System.out.println("Error al cargar el archivo. " + e.getMessage());
        }

        return destinos;
    }


    
    
}
