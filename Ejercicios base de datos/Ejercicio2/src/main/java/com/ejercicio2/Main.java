package com.ejercicio2;

import com.ejercicio2.menu.MenuAcademia;
import com.ejercicio2.utils.ConnectToDB;
import com.ejercicio2.utils.Entrada;

public class Main {

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("Academia base de datos embebidas");
            System.out.println("Elige el gestor de base de datos:");
            System.out.println("1. Apache Derby");
            System.out.println("2. HSQLDB");
            System.out.println("3. H2");
            System.out.println("0. Salir");

            opcion = Entrada.leerEntero("Opción: ");

            String gestor = switch (opcion) {
                case 1 -> "DERBY";
                case 2 -> "HSQLDB";
                case 3 -> "H2";
                default -> null;
            };

            if (gestor != null) {
                try {
                    new MenuAcademia(gestor).mostrar();
                } catch (RuntimeException e) {
                    System.out.println("No se ha podido usar " + gestor + ": " + e.getMessage());
                } finally {
                    ConnectToDB.getInstance(gestor).closeConnection();
                }

            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        ConnectToDB.apagarDerby();
        System.out.println("Fin del programa.");
    }
}
