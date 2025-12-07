package Cine;

import java.util.Scanner;

public class Pelicula {
    String titulo;
    String genero;
    int duracion;
    int entradasDisponibles;

    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, int duracion, int entradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.entradasDisponibles = entradasDisponibles;
    }


    public boolean venderEntrada() {
        if (entradasDisponibles>0) {
            entradasDisponibles --;
            return true;
        } else {
            return false;
        }

    }

    public void mostrarInformacion(){
    System.out.println("--- INFORMACION GENERAL DE LA PELICULA ---");
    System.out.println("Película: "+titulo);
    System.out.println("Género: "+ genero);
    System.out.println("Duración "+ duracion+" min");
    System.out.println("Sillas Disponibles: "+entradasDisponibles);
}
}

