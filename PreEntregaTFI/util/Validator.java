package util;

import java.util.InputMismatchException;
import java.util.Scanner;

import exceptions.StockInsuficienteExeption;

public class Validator {
    public static void validarNombre(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("No se ingresó un nombre válido.");
        }
    }

    public static void validarPrecio(double precio){
        if(precio < 0){
            throw new  IllegalArgumentException("El precio tiene que ser igual o mayor que 0");
        }
    }

    public static void validarStock(int stock){
        if(stock < 0){
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
    }

    public static void validarCategoria(String categoria){
        if(categoria == null || categoria.isBlank()){
            throw new IllegalArgumentException("No se ingreso una categoria al producto");
        }
    }

    public static int leerEntero(Scanner sc , String mensaje){
        while(true){
            System.out.println(mensaje);
            try {
                int valor = sc.nextInt();
                sc.nextLine(); 
                return valor;
                } 
            catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número entero.Intente nuevamente.");
                sc.nextLine();
            }
        }
    }

    public static double leerDouble(Scanner sc , String mensaje){
        while(true){
            System.out.println(mensaje);
            try {
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            }
            catch (Exception e) {
                System.out.println("Se debe ingresar un número decimal.");
                sc.nextLine();
            }
        }
    }

    public static String leerTexto(Scanner sc , String mensaje){
        System.out.println(mensaje);
        return sc.nextLine();
    }

}
