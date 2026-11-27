package com.ejercicio1.BaseDeDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreacionBaseDatos {

public static void crearBD() {
    String url = "jdbc:sqlite:C:\\Users\\isard\\Desktop\\Ejercicio1\\actividad01\\act01.db";

    try (Connection con = DriverManager.getConnection(url)) {
        System.out.println("Base de datos creada correctamente.");

    } catch (SQLException e) {
        System.out.println("Error al crear la base de datos: " + e.getMessage());
    }
}
}