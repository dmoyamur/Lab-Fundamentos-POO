package Cine;

import java.util.Scanner;

public class Sala {
    String id;
    String tipo;
    int capacidad;
    int ocupados;

    public Sala() {
    }

    public Sala(String id, String tipo, int capacidad, int ocupados) {
        this.id = id;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.ocupados = ocupados;
    }

    public boolean ocuparAsientos(){
        if (ocupados < capacidad) {
            ocupados++;
            return true;
        } else {
            return false;
        }
    }

    public void estadoSala(){
        System.out.println("--- ESTADO ACTUAL DE LA SALA ---");
        System.out.println("Id: "+id);
        System.out.println("Tipo: "+ tipo);
        System.out.println("Capacidad "+ capacidad+" sillas");
        System.out.println("Ocupadas: "+ocupados+" sillas");
    }



}
