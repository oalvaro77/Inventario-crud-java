package com.inventario;

import com.inventario.db.ConexionDb;
import com.inventario.menu.Menu;

import java.sql.Connection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {

//        try {
//            Connection con = ConexionDb.getConexion();
//            System.out.println("Conexion exitosa");
//            con.close();
//        } catch (Exception e){
//            System.out.println("Error en la conexion" + e.getMessage());
//        }
        new Menu().mostrar();



    }

}
