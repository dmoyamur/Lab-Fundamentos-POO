package Cine;


import org.w3c.dom.ls.LSOutput;

public class Reserva {
    Pelicula pelicula;
    Sala sala;
    String cliente;

    public Reserva() {
    }

    public Reserva(Pelicula pelicula, Sala sala, String cliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.cliente = cliente;
    }

    public void procesarReserva(){
        if (pelicula.venderEntrada() && sala.ocuparAsientos()) {
            System.out.println("Reserva exitosa para " + cliente);
        }else{
            System.out.println("Apreciad@ "+cliente+". Lo sentimos, no contamos con disponibilidad de sala y película");
        }
    }

    public void mostrarDetalles(){
        System.out.println("Película: "+pelicula.titulo);
        System.out.println("Sala: "+sala.id+" - "+sala.tipo+"\n");
    }


}
