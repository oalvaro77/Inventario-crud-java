package com.inventario.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLDataException;
import java.sql.SQLException;

public class ConexionDb {
    private static final String URL = "jdbc:mariadb://localhost:3306/inventario_db";
    private  static final String USUARIO = "root";
    private static final String Password = "Admin1234!";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, Password);
    }
}
