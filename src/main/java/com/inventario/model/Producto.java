package com.inventario.model;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private  int cantidad;

    //Constructor para crear nuevo (la BD asigna el id)
    public Producto(String nombre, double precio, int cantidad ){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //Constructor completo cuando lees desde la bd
    public  Producto(int id, String nombre, double precio, int cantidad){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //getters
    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public  int getCantidad() {return  cantidad;}
    public double getPrecio() {return precio;}

    //Setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public  void setPrecio(double precio){
        this.precio = precio;
    }

    public void setCandidad(int candidad){
        this.cantidad = candidad;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-20s $%.2f  Stock: %d", id, nombre, precio, cantidad);
    }
}
