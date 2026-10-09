/*package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contadorId = 1;

    private int id;
    private List<LineaPedido> Lineas;
    private double total;

    public Pedido() {
        this.id = contadorId++;
        this.Lineas = new ArrayList<>();
        this.total = 0;
    }

    public int getId() { 
        return id; 
    }

    public List<LineaPedido> getLineas() { 
        return Lineas;
    }
    
    public double getTotal() { 
        return total; 
    }

    public void agregarLinea(LineaPedido linea) {
    Lineas.add(linea);
        total += linea.calcularSubtotal();
    }

    public boolean estaVacio() {
        return Lineas.isEmpty();
    }

    @Override
    public String toString(){
        return "ID: " + this.id +
        "\nPedido: " + this.Lineas +
        "\nTotal: %" + total;
    }
}*/
