/*package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private static int contadorId = 1;

    private int id;
    private List<LineaPedido> lineas;
    private double total;

    public Pedido() {
        this.id = contadorId++;
        this.lineas = new ArrayList<>();
        this.total = 0;
    }

    public int getId() {
        return id;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public double getTotal() {
        return total;
    }

    public void agregarLinea(LineaPedido linea) {
        lineas.add(linea);
        total += linea.calcularSubtotal();
    }

    public boolean estaVacio() {
        return lineas.isEmpty();
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nPedido: " + lineas +
                "\nTotal: $" + String.format("%.2f", total);
    }
}*/

package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private static int contadorId = 1;

    private int id;
    private List<LineaPedido> lineas;
    private double total;
    private EstadoPedido estado;

    public Pedido() {
        this.id = contadorId++;
        this.lineas = new ArrayList<>();
        this.total = 0;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public double getTotal() {
        return total;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void agregarLinea(LineaPedido linea) {
        lineas.add(linea);
        total += linea.calcularSubtotal();
    }

    public boolean estaVacio() {
        return lineas.isEmpty();
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nEstado: " + estado +
                "\nPedido: " + lineas +
                "\nTotal: $" + String.format("%.2f", total);
    }
}
