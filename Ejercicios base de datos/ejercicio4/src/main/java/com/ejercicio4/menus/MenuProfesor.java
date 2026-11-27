
package com.ejercicio4.menus;

import java.util.List;
import java.util.Scanner;
import com.ejercicio4.dao.ProfesorDao;
import com.ejercicio4.modelo.Profesor;

public class MenuProfesor {

    private static final ProfesorDao profesorDao = new ProfesorDao();
    private static final Scanner numer = new Scanner(System.in);

    public static void menuProfesores() {
        int opcion;

        do {
            mostrarMenuEntidad("PROFESORES");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> imprimir(profesorDao.buscarTodos());
                case 2 -> imprimirObjeto(profesorDao.buscarPorId(leerEntero("ID: ")));
                case 3 -> insertarProfesor();
                case 4 -> modificarProfesor();
                case 5 -> eliminarProfesor();
                case 0 -> {
                }
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static void insertarProfesor() {
        Profesor profesor = new Profesor(
                leerEntero("ID: "),
                leerTexto("Nombre: "),
                leerTexto("Apellidos: "));

        System.out.println(profesorDao.insertar(profesor)
                ? "Profesor insertado"
                : "Ya existe ese ID");
    }

    private static void modificarProfesor() {
        Profesor profesor = profesorDao.buscarPorId(leerEntero("ID: "));

        if (profesor == null) {
            System.out.println("No existe");
            return;
        }

        profesor.setNombre(leerTexto("Nombre: "));
        profesor.setApellidos(leerTexto("Apellidos: "));

        profesorDao.modificar(profesor);

        System.out.println("Profesor modificado");
    }

    private static void eliminarProfesor() {
        boolean eliminado = profesorDao.eliminar(leerEntero("ID: "));

        System.out.println(eliminado
                ? "Profesor eliminado"
                : "No existe o tiene asignaturas asociadas");
    }

    private static void mostrarMenuEntidad(String entidad) {
        System.out.println("\n" + entidad);
        System.out.println("1. Listar");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Insertar");
        System.out.println("4. Modificar");
        System.out.println("5. Eliminar");
        System.out.println("0. Volver");
    }

    private static void imprimir(List<?> objetos) {
        if (objetos.isEmpty()) {
            System.out.println("Sin resultados");
            return;
        }

        objetos.forEach(System.out::println);
    }

    private static void imprimirObjeto(Object objeto) {
        System.out.println(objeto == null ? "No existe" : objeto);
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

    private static String leerTexto(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = numer.nextLine().trim();
        } while (texto.isEmpty());

        return texto;
    }
}
