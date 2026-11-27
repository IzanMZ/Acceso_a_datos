package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static ConexionDB instancia;

    private final String URL = "jdbc:sqlite:ejercicio3/tienda_videojuegos.db";

    private ConexionDB() {
    }

    public static ConexionDB getInstancia() {

        if (instancia == null) {
            instancia = new ConexionDB();
        }

        return instancia;
    }


    public Connection conectar() throws SQLException {

        return DriverManager.getConnection(URL);
    }
}
