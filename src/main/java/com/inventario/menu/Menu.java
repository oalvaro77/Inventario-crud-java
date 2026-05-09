package com.inventario.menu;

import com.inventario.dao.ProductoDAO;
import com.inventario.model.Producto;

import javax.swing.*;
import java.sql.ClientInfoStatus;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final ProductoDAO dao = new ProductoDAO();
    private final Scanner sc = new Scanner(System.in);

    public void mostrar(){
        int opcion;
        do{
            System.out.println("\n==== INVENTARIO ====");
            System.out.println("1. Listar productos");
            System.out.println("2. Agregar producto");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion){
                case 1 -> listar();
                case 2 -> agregar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case  0 -> System.out.println("Hasta luego");
                default -> System.out.println("Opcion invalida");
                
            }
        }while (opcion != 0);
    }

    private void agregar() {
        sc.nextLine();
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Precio");
        double precio = sc.nextDouble();
        System.out.println("Cantidad: ");
        int cantidad = sc.nextInt();
        dao.crear(new Producto(nombre, precio, cantidad));
    }

    private void listar() {

        List<Producto> lista = dao.listarTodos();
        if (lista.isEmpty()){
            System.out.println("No hay productos.");
        }else {
            lista.forEach(System.out::println);
        }
    }

    private void actualizar(){
        System.out.println("ID a actualizar: ");
        int id = sc.nextInt();
        Producto p = dao.buscarPorId(id);
        if (p == null) {
            System.out.println("No encontrado.");
            return;
        }

        sc.nextLine();
        System.out.println("Nuevo nombre [" + p.getNombre() + "]: ");
        String nombre = sc.nextLine();
        System.out.println("Nuevo precio [" + p.getPrecio() + "]: ");
        double precio = sc.nextDouble();
        System.out.println("Nueva cantidad [" + p.getCantidad() + "]: ");
        int cantidad = sc.nextInt();

        p.setNombre(nombre);
        p.setPrecio(precio);
        p.setCandidad(cantidad);
        dao.actualizar(p);


    }

    private void  eliminar(){

        System.out.println("ID a eliminar: ");
        int id = sc.nextInt();
        dao.eliminar(id);
    }
}
