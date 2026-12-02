package service;

import java.util.ArrayList;
import java.util.List;

import service.ProductService;

import model.Producto;
import util.Validator;
import exceptions.ProductoNoEncontradoException;


public class ProductService {
    private List <Producto> productos = new ArrayList<>();
    private ProductService productService;

    private static int contadorID = 1;

    public Producto guardar (Producto p){
        Validator.validarNombre(p.getNombre());
        Validator.validarPrecio(p.getPrecio());
        Validator.validarStock(p.getStock());
        Validator.validarCategoria(p.getCategoria());

        p.setID(contadorID);
        contadorID++;

        productos.add(p);
        return p;
    }

    public List<Producto> listarTodos(){
        return productos;
    }

    public Producto obtenerPorId(int id){
        for(Producto p : productos){
            if(p.getID() == id){
                return p;
            }
        } 
        throw new ProductoNoEncontradoException("No se encontró un producto con ese ID" + id);
    }

    public Producto actualizar(int id,Producto datos){
    
    Producto p = obtenerPorId(id);

    Validator.validarNombre(datos.getNombre());
    Validator.validarPrecio(datos.getPrecio());
    Validator.validarStock(datos.getStock());
    Validator.validarCategoria(datos.getCategoria());

    p.setNombre(datos.getNombre());
    p.setPrecio(datos.getPrecio());
    p.setStock(datos.getStock());
    p.setCategoria(datos.getCategoria());

    return p;
    }


    public void eliminar(int id){
    Producto p = obtenerPorId(id);
    productos.remove(p);
    }

}
