/*
package model;

import java.util.ArrayList;
import java.util.List;

import model.Pedido;

public class LineaPedido {
    private Producto producto;
    private int cantidad;

    public LineaPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { 
        return producto; 
    }

    public int getCantidad() { 
        return cantidad; 
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("  - %s x%d = $%.2f",
                producto.getNombre(), cantidad, calcularSubtotal());
    }
}*/
