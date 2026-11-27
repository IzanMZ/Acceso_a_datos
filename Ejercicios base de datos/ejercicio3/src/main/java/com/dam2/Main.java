
package com.dam2;

import java.util.Scanner;

import menu.MenuClientes;
import menu.MenuVentas;
import menu.MenuVideojuegos;

public class Main {

    private static Scanner numer = new Scanner(System.in);

    private static MenuVideojuegos menuVideojuegos = new MenuVideojuegos();
    private static MenuClientes menuClientes = new MenuClientes();
    private static MenuVentas menuVentas = new MenuVentas();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n Tienda de videojuegos");
            System.out.println("1. Gestionar videojuegos");
            System.out.println("2. Gestionar clientes");
            System.out.println("3. Gestionar ventas");
            System.out.println("0. Salir");

            System.out.print("Selecciona una opcion: ");

            try {
                opcion = Integer.parseInt(numer.nextLine());

                switch (opcion) {

                    case 1:
                        menuVideojuegos.mostrar();
                        break;

                    case 2:
                        menuClientes.mostrar();
                        break;

                    case 3:
                        menuVentas.mostrar();
                        break;

                    case 0:
                        System.out.println("Saliendo de la aplicacion...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido.");
                opcion = -1;
            }

        } while (opcion != 0);

    }
}
