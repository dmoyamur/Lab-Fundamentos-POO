package Cafeteria;

import(producto)

public class Pedido {
    int pedido;
    Producto nombre;
    cant cantPedido;
    boolean entregado;

    public Pedido() {
    }

    public Pedido(int pedido, Producto nombre, cant cantPedido, boolean entregado) {
        this.pedido = pedido;
        this.nombre = nombre;
        this.cantPedido = cantPedido;
        this.entregado = entregado;
    }


}
