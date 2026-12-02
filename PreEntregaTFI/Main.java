//import java.util.ArrayList;
//import java.util.List;
import java.util.Scanner;

import exceptions.ProductoNoEncontradoException;
import exceptions.StockInsuficienteExeption;
import model.Producto;
//import model.Pedido;
//import model.LineaPedido;
import service.ProductService;
import service.PedidoService;
import ui.Menu;
import util.Validator;


public class Main{
    public static void main(String[] args){
        ProductService service = new ProductService();
        Scanner sc = new Scanner(System.in);
        PedidoService pedidoService = new PedidoService(service.listarTodos(), sc);
        Menu menu = new Menu(sc, service, pedidoService);
        cargarDatosDePrueba(service);

        int opcion;

        do
        {
            menu.mostrarMenu();
            opcion = Validator.leerEntero(sc, "Elija una opción: ");

            try{
                switch (opcion){
                    case 1 -> menu.agregarProducto();
                    case 2 -> menu.listarProductos();
                    case 3 -> menu.buscarProducto();
                    case 4 -> menu.actualizarProducto();
                    case 5 -> menu.eliminarProducto();
                    case 6 -> menu.crearPedido();
                    case 7 -> menu.listarPedidos();
                    case 8 -> System.out.println("Hasta Luego");
                    default -> System.out.println("Elija una opción");
                }
            } 
            catch (ProductoNoEncontradoException | StockInsuficienteExeption e){
                System.out.println(e.getMessage());
            } 
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        } while (opcion != 8);

        sc.close();
    }

    private static void cargarDatosDePrueba(ProductService service){
        service.guardar(new Producto("Coca Cola 2.25L", 4800, 100, "Bebidas"));
        service.guardar(new Producto("Cafe instantaneo 500g", 6500, 10, "Bebidas"));
        service.guardar(new Producto("Yerba 500g", 2000, 15, "Almacen"));
        service.guardar(new Producto("Deshodorante de piso", 2000, 22, "Limpieza"));
        System.out.println("Se cargaron 4 productos de prueba exitosamente");
    }

}