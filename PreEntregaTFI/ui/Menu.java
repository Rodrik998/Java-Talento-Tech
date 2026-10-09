package ui;

import java.util.Scanner;
import java.util.List;

//import model.Pedido;
import model.Producto;
import util.Validator;
import service.ProductService;
//import service.PedidoService;


public class Menu {

    private final Scanner sc;
    private final ProductService service;
    //private final PedidoService pedidoService;

    public Menu(Scanner sc, ProductService service) {
        this.sc = sc;
        this.service = service;
        //this.pedidoService = pedidoService;
    }

    public void mostrarMenu() {
        System.out.println("======= TFI - Gestión de Productos =======");
        System.out.println("1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Buscar producto por ID");
        System.out.println("4) Actualizar producto");
        System.out.println("5) Eliminar producto");
        System.out.println("6) Crear pedido (No funciona)");
        System.out.println("7) Listar pedidos (No funciona)");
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

    /*public void crearPedido() {
    pedidoService.crearPedido(sc);
    }

    public void listarPedidos() {
        pedidoService.listarPedidos();
    }*/

}