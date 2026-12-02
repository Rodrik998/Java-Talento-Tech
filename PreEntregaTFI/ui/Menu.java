/*package ui;

import java.util.Scanner;
import java.util.List;

import model.Pedido;
import model.Producto;
import util.Validator;
import service.ProductService;
import service.PedidoService;


public class Menu {

    private final Scanner sc;
    private final ProductService service;
    private final PedidoService pedidoService;

    public Menu(Scanner sc, ProductService service, PedidoService pedidoService) {
        this.sc = sc;
        this.service = service;
        this.pedidoService = pedidoService;
    }

    public void mostrarMenu() {
        System.out.println("======= TFI - Gestión de Productos =======");
        System.out.println("1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Buscar producto por ID");
        System.out.println("4) Actualizar producto");
        System.out.println("5) Eliminar producto");
        System.out.println("6) Crear pedido");
        System.out.println("7) Listar pedidos");
        System.out.println("8) Salir");
        System.out.println("==============================================");
    }

    public void agregarProducto() {
        System.out.println("--- Nuevo producto ---");
        String nombre = Validator.leerTexto(sc, "Nombre: ");
        double precio = Validator.leerDouble(sc, "Precio: ");
        int stock = Validator.leerEntero(sc, "Stock: ");
        String categoria = Validator.leerTexto(sc, "Categoría: ");

         
        Producto p = new Producto(nombre,precio,stock,categoria);
        Producto guardado = service.guardar(p);
        
        System.out.println("Producto agregado con el id " + guardado.getID());

    }

    public void listarProductos(){
        List<Producto> lista = service.listarTodos();
        if (lista.isEmpty()){
            System.out.println("No hay productos cargados.");
            return;
        }
    
        System.out.println("--- Catálogo ---");
        for(Producto p : lista){
            p.mostrarProducto();
        }
    }

    public void buscarProducto(){
        int id = Validator.leerEntero(sc, "Ingrese el id del producto: ");

        Producto p = service.obtenerPorId(id);
        System.out.println("Encontrado: " + p);
    }

    public void actualizarProducto() {
        int id = Validator.leerEntero(sc, "Ingrese el ID del producto:");

        Producto actual = service.obtenerPorId(id);
        System.out.println("Datos actuales: " + actual);

        System.out.println("Ingrese los nuevos datos");
        String nombre = Validator.leerTexto(sc, "Nombre: ");
        double precio = Validator.leerDouble(sc, "Precio: ");
        int stock = Validator.leerEntero(sc, "Stock: ");
        String categoria = Validator.leerTexto(sc, "Categoria: ");

        Producto datos = new Producto(nombre, precio, stock, categoria);
        Producto actualizado = service.actualizar(id, datos);

        System.out.println("Producto actualizado: " + actualizado);
    }

    public void eliminarProducto() {
        int id = Validator.leerEntero(sc, "Ingrese el id del producto a eliminar: ");
        service.eliminar(id);
        System.out.println("Producto eliminado.");
    }

    public void crearPedido() {
        pedidoService.crearPedido();
    }

    public void listarPedidos() {
        pedidoService.listarPedidos();
    }

}*/



package ui;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import model.Pedido;
import model.Producto;
import model.LineaPedido;

import util.Validator;
import service.ProductService;
import service.PedidoService;

import exceptions.ProductoNoEncontradoException;

public class Menu {

    private final Scanner sc;
    private final ProductService service;
    private final PedidoService pedidoService;

    public Menu(Scanner sc, ProductService service, PedidoService pedidoService) {
        this.sc = sc;
        this.service = service;
        this.pedidoService = pedidoService;
    }

    public void mostrarMenu() {
        System.out.println("======= TFI - Gestión de Productos =======");
        System.out.println("1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Buscar producto por ID");
        System.out.println("4) Actualizar producto");
        System.out.println("5) Eliminar producto");
        System.out.println("6) Crear pedido");
        System.out.println("7) Listar pedidos");
        System.out.println("8) Salir");
        System.out.println("==============================================");
    }

    public void agregarProducto() {
        System.out.println("--- Nuevo producto ---");
        String nombre = Validator.leerTexto(sc, "Nombre: ");
        double precio = Validator.leerDouble(sc, "Precio: ");
        int stock = Validator.leerEntero(sc, "Stock: ");
        String categoria = Validator.leerTexto(sc, "Categoría: ");

        Producto p = new Producto(nombre, precio, stock, categoria);
        Producto guardado = service.guardar(p);

        System.out.println("Producto agregado con el id " + guardado.getID());
    }

    public void listarProductos() {
        List<Producto> lista = service.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("No hay productos cargados.");
            return;
        }

        System.out.println("--- Catálogo ---");

        for (Producto p : lista) {
            p.mostrarProducto();
        }
    }

    public void buscarProducto() {
        int id = Validator.leerEntero(sc, "Ingrese el id del producto: ");

        Producto p = service.obtenerPorId(id);
        System.out.println("Encontrado: " + p);
    }

    public void actualizarProducto() {
        int id = Validator.leerEntero(sc, "Ingrese el ID del producto:");

        Producto actual = service.obtenerPorId(id);
        System.out.println("Datos actuales: " + actual);

        System.out.println("Ingrese los nuevos datos");
        String nombre = Validator.leerTexto(sc, "Nombre: ");
        double precio = Validator.leerDouble(sc, "Precio: ");
        int stock = Validator.leerEntero(sc, "Stock: ");
        String categoria = Validator.leerTexto(sc, "Categoria: ");

        Producto datos = new Producto(nombre, precio, stock, categoria);
        Producto actualizado = service.actualizar(id, datos);

        System.out.println("Producto actualizado: " + actualizado);
    }

    public void eliminarProducto() {
        int id = Validator.leerEntero(sc, "Ingrese el id del producto a eliminar: ");

        service.eliminar(id);

        System.out.println("Producto eliminado.");
    }

    public void crearPedido() {

        if (service.listarTodos().isEmpty()) {
            System.out.println("No hay productos cargados.");
            return;
        }

        List<LineaPedido> lineas = new ArrayList<>();
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {

            System.out.println("--- Productos disponibles ---");

            for (Producto p : service.listarTodos()) {
                System.out.println(p);
            }

            System.out.print("Ingrese el ID del producto: ");
            int idProd = Validator.leerEntero(sc, "");

            try {
                Producto prod = service.obtenerPorId(idProd);

                System.out.print("Cantidad deseada: ");
                int cant = Validator.leerEntero(sc, "");

                if (cant <= 0) {
                    System.out.println("La cantidad debe ser mayor a 0.");

                } else {

                    LineaPedido existente = buscarLinea(lineas, prod);

                    int cantidadAcumulada = cant;

                    if (existente != null) {
                        cantidadAcumulada += existente.getCantidad();
                    }

                    if (cantidadAcumulada > prod.getStock()) {
                        System.out.println(
                            "Stock insuficiente. Disponible: " + prod.getStock()
                        );

                    } else {
                        lineas.add(new LineaPedido(prod, cant));

                        if (existente != null) {
                            System.out.println("Cantidad actualizada.");
                        } else {
                            System.out.println("Producto agregado al pedido.");
                        }
                    }
                }

            } catch (ProductoNoEncontradoException e) {
                System.out.println("Producto no encontrado.");
            }

            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
        }

        if (lineas.isEmpty()) {
            System.out.println("Pedido cancelado: no se agregaron productos.");
            return;
        }

        try {
            Pedido pedido = pedidoService.crearPedido(lineas);

            System.out.printf("Total del pedido: $%.2f%n", pedido.getTotal());

            System.out.print("¿Confirmar pedido? (s/n): ");
            String confirmar = sc.nextLine();

            if (confirmar.equalsIgnoreCase("s")) {

                pedidoService.confirmarPedido(pedido);

                System.out.println(
                    "Pedido #" + pedido.getId() + " confirmado."
                );

            } else {
                pedidoService.descartarPedido(pedido);
                System.out.println("Pedido descartado.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void listarPedidos() {

        List<Pedido> lista = pedidoService.listarPedidos();

        if (lista.isEmpty()) {
            System.out.println("No hay pedidos realizados.");
            return;
        }

        System.out.println("--- Historial de pedidos ---");

        for (Pedido p : lista) {
            System.out.println(p);
        }
    }

    private LineaPedido buscarLinea(
            List<LineaPedido> lineas, Producto producto) {

        for (LineaPedido linea : lineas) {

            if (linea.getProducto().getID() == producto.getID()) {
                return linea;
            }
        }

        return null;
    }
}
