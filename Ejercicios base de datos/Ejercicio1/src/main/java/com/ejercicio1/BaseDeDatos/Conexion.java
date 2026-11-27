package com.ejercicio1.BaseDeDatos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = 
    "jdbc:sqlite:C:\\Users\\isard\\Desktop\\Ejercicio1\\actividad01\\act01.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}