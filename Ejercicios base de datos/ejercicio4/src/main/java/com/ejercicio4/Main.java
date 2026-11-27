
package com.ejercicio4;

import java.util.Scanner;

import com.ejercicio4.conexion.ConexionDb4o;
import com.ejercicio4.menus.MenuAlumno;
import com.ejercicio4.menus.MenuProfesor;
import com.ejercicio4.menus.MenuAsignaturas;
import com.ejercicio4.menus.MenuCurso;
import com.ejercicio4.menus.MenuConsultas;

public class Main {

    private static final Scanner numer = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            menuPrincipal();
        } finally {
            ConexionDb4o.cerrar();
        }
    }

    private static void menuPrincipal() {
        int opcion;

        do {
            System.out.println("\nACADEMIA Raimon");
            System.out.println("1. Gestionar alumnos");
            System.out.println("2. Gestionar profesores");
            System.out.println("3. Gestionar asignaturas");
            System.out.println("4. Gestionar cursos");
            System.out.println("5. Consultas Db4o");
            System.out.println("0. Salir");

            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> MenuAlumno.menuAlumnos();
                case 2 -> MenuProfesor.menuProfesores();
                case 3 -> MenuAsignaturas.menuAsignaturas();
                case 4 -> MenuCurso.menuCursos();
                case 5 -> MenuConsultas.menuConsultas();
                case 0 -> System.out.println("Hasta pronto");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                return Integer.parseInt(numer.nextLine().trim());
            } catch (NumberFormatException error) {
                System.out.println("Escribe un número entero");
            }
        }
    }
}
