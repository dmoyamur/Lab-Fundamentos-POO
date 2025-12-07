package Cine;

public class Main {
    public static void main(String[] args) {
        Pelicula pelicula1=new Pelicula("Zootopia 2","Aventura",108,2);
        Sala sala1=new Sala("A1","2D",100,98);

        Reserva reserva1 = new Reserva(pelicula1,sala1,"María");
        Reserva reserva2 = new Reserva(pelicula1,sala1,"Luisa");
        Reserva reserva3 = new Reserva(pelicula1,sala1,"Sofia");
        Reserva reserva4 = new Reserva(pelicula1,sala1,"Andres");

        reserva1.procesarReserva();
        reserva1.mostrarDetalles();
        reserva2.procesarReserva();
        reserva2.mostrarDetalles();
        reserva3.procesarReserva();
        reserva3.mostrarDetalles();
        reserva4.procesarReserva();
        reserva4.mostrarDetalles();

        pelicula1.mostrarInformacion();
        sala1.estadoSala();
    }

}
