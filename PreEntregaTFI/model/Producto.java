package model;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;

        public Producto(String nombre,double precio,int stock,String categoria){
                this.nombre = nombre;
                this.precio = precio;
                this.stock = stock;
                this.categoria = categoria;
            }

    
        public Producto(){
        }

        public int getID(){
            return this.id;
        }

        public void setID(int id){
            this.id = id;
        }

        public String getNombre(){
            return this.nombre;
        }

        public void setNombre(String nombre){
            this.nombre = nombre;
        }

        public double getPrecio(){
            return this.precio;
        }

        public void setPrecio(double precio){
            this.precio = precio;
        }

        public int getStock(){
            return this.stock;
        }

        public void setStock(int stock){
            this.stock = stock;
        }

        public String getCategoria(){
            return this.categoria;
        }

        public void setCategoria(String categoria){
            this.categoria = categoria;
        }

        @Override
        public String toString(){
            return "ID: " + this.id +
            "\nProducto: " + this.nombre + 
            "\nPrecio: " + this.precio + 
            "\nStock: " + this.stock + 
            "\nCategoria: " + this.categoria;
        }

        public void mostrarProducto(){
            System.out.println(this.id +
            "\nProducto: " + this.nombre +
            "\nPrecio: $" + this.precio +
            "\nStock: " + this.stock +
            "\nCategoria: " + this.categoria);
        }

    }


