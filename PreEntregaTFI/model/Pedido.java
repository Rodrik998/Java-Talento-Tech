package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contadorId = 1;

    private int id;
    private List<LineaPedido>Pedido;
    private double total;

    public Pedido() {
        this.id = contadorId++;
        this.Pedido = new ArrayList<>();
        this.total = 0;
    }

    public int getId() { return id; }
    public List<LineaPedido> gePedido() { return Pedido; }
    public double getTotal() { return total; }

    public void agregarLinea(LineaPedido linea) {
    Pedido.add(linea);
        total += linea.calcularSubtotal();
    }

    public boolean estaVacio() {
        return Pedido.isEmpty();
    }

    @Override
    public String toString(){
        return "ID: " + this.id +
        "\nPedido: " + this.Pedido +
        "\nTotal: %" + total;
    }
}
