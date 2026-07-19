package model;

public class Paquete {

    private int codigo;
    private String destinatario;
    private double peso;
    private String destino;


    public Paquete(int codigo, String desinatario, double peso, String destino){

        this.codigo = codigo;
        this.destinatario = desinatario;
        this.peso = peso;
        this.destino = destino;
    }

    public int getCodigo(){
        return codigo;
    }
    public String getDestinatario(){
        return destinatario;
    }
    public double getPeso(){
        return peso;
    }
    public String getDestino(){
        return destino;
    }

    @Override
    public String toString(){
        return codigo + "-" + destinatario + "-" + 
        peso + "-" + destino;
    }
    
}
