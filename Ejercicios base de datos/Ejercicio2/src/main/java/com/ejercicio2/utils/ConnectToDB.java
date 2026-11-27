package com.ejercicio2.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectToDB {

    private static ConnectToDB INSTANCE;

    private final String gestor;
    private Connection connection;

    private ConnectToDB(String gestor) {

        this.gestor = gestor.toUpperCase();

        String url;

        try {
            // Carpeta donde se guardan los ficheros de las tres bases de datos
            Files.createDirectories(Path.of("data"));

            switch (this.gestor) {

                case "DERBY":
                    System.setProperty("derby.stream.error.file", "data/derby.log");
                    url = "jdbc:derby:data/academiaDerby;create=true";
                    connection = DriverManager.getConnection(url);
                    break;

                case "HSQLDB":
                    url = "jdbc:hsqldb:file:data/academiaHSQL;shutdown=true";
                    connection = DriverManager.getConnection(url, "SA", "");
                    break;

                case "H2":
                    url = "jdbc:h2:./data/academiaH2";
                    connection = DriverManager.getConnection(url, "sa", "");
                    break;

                default:
                    throw new IllegalArgumentException("Gestor no valido: " + gestor);
            }

            // Crea las tablas la primera vez que se usa la base de datos
            CrearTablas.crear(connection);

            System.out.println("Conectado a " + this.gestor);

        } catch (SQLException | IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }

    // Singleton: si se pide otro gestor distinto del actual, se cierra la conexión anterior
    public static synchronized ConnectToDB getInstance(String gestor) {

        if (INSTANCE != null && !INSTANCE.gestor.equalsIgnoreCase(gestor)) {
            INSTANCE.closeConnection();
        }

        if (INSTANCE == null) {
            INSTANCE = new ConnectToDB(gestor);
        }

        return INSTANCE;
    }

    // Obtener conexión
    public Connection getConnection() {
        return connection;
    }

    // Cerrar conexión
    public void closeConnection() {

        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }

        } catch (SQLException e) {
            System.err.println("Error cerrando conexión: " + e.getMessage());
        }

        connection = null;
        INSTANCE = null;
    }

    // Derby necesita apagar el motor al terminar el programa
    public static void apagarDerby() {
        try {
            DriverManager.getConnection("jdbc:derby:;shutdown=true");
        } catch (SQLException e) {
            // Derby lanza siempre una excepción (XJ015) cuando se apaga correctamente
        }
    }

    // Lo que usaran los modeloDao para elegir BD
    public static Connection connectToDB(String gestor) {

        Connection con = getInstance(gestor).getConnection();

        if (con == null) {
            throw new IllegalStateException("No se pudo conectar con " + gestor);
        }

        return con;
    }
}
