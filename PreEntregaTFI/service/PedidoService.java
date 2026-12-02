package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Producto;
import model.Pedido;
import model.LineaPedido;

public class PedidoService {
    private List<Pedido> pedidos = new ArrayList<>();
    private List<Producto> productos;
    private Scanner sc = new Scanner(System.in);

    public PedidoService(List<Producto> productos, Scanner sc) {
        this.productos = productos;
        this.sc = sc;
    }

    public void crearPedido() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados.");
            return;
        }

        Pedido pedido = new Pedido();
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            listarProductos();
            System.out.print("Ingrese el ID del producto: ");
            int idProd = leerEntero();

            Producto prod = buscarProductoPorId(idProd);
            if (prod == null) {
                System.out.println("Producto no encontrado.");
            } else {
                System.out.print("Cantidad deseada: ");
                int cant = leerEntero();

                if (cant <= 0) {
                    System.out.println("La cantidad debe ser mayor a 0.");
                } else if (cant > prod.getStock()) {
                    System.out.println("Stock insuficiente. Disponible: " + prod.getStock());
                } else {
                    // Verificar si ya está en el pedido para acumular
                    LineaPedido existente = buscarLinea(pedido, prod);
                    if (existente != null) {
                        // validar stock acumulado
                        if (existente.getCantidad() + cant > prod.getStock()) {
                            System.out.println("Stock insuficiente (ya agregaste "
                                    + existente.getCantidad() + "). Disponible: " + prod.getStock());
                        } else {
                            // reemplazamos la línea por una nueva con la cantidad sumada
                            pedido.getLineas().remove(existente);
                            pedido.agregarLinea(new LineaPedido(prod, existente.getCantidad() + cant));
                            System.out.println("Cantidad actualizada.");
                        }
                    } else {
                        pedido.agregarLinea(new LineaPedido(prod, cant));
                        System.out.println("Producto agregado al pedido.");
                    }
                }
            }

            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
        }

        if (pedido.estaVacio()) {
            System.out.println("Pedido cancelado: no se agregaron productos.");
            return;
        }

        System.out.printf("Total del pedido: $%.2f%n", pedido.getTotal());
        System.out.print("¿Confirmar pedido? (s/n): ");
        String confirmar = sc.nextLine();

        if (confirmar.equalsIgnoreCase("s")) {
            // Descontar stock
            for (LineaPedido l : pedido.getLineas()) {
                Producto p = l.getProducto();
                p.setStock(p.getStock() - l.getCantidad());
            }
            pedidos.add(pedido);
            System.out.println("Pedido #" + pedido.getId() + " confirmado.");
        } else {
            System.out.println("Pedido descartado.");
        }
    }

    public void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos realizados.");
            return;
        }
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
    }

    private LineaPedido buscarLinea(Pedido pedido, Producto prod) {
        for (LineaPedido l : pedido.getLineas()) {
            if (l.getProducto().getID() == prod.getID()) return l;
        }
        return null;
    }

    private Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getID() == id) return p;
        }
        return null;
    }

    private void listarProductos() {
        System.out.println("--- Productos disponibles ---");
        for (Producto p : productos) {
            System.out.println(p); // asumo que tu toString muestra id, nombre, precio y stock
        }
    }

    private int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }
}
