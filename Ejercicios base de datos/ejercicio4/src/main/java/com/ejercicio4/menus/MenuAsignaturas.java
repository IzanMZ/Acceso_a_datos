package com.ejercicio4.menus;

import java.util.List;
import java.util.Scanner;
import com.ejercicio4.dao.AsignaturaDao;
import com.ejercicio4.dao.ProfesorDao;
import com.ejercicio4.dao.CursoDao;
import com.ejercicio4.modelo.Asignatura;
import com.ejercicio4.modelo.Profesor;
import com.ejercicio4.modelo.Curso;

public class MenuAsignaturas {

    private static final AsignaturaDao asignaturaDao = new AsignaturaDao();
    private static final ProfesorDao profesorDao = new ProfesorDao();
    private static final CursoDao cursoDao = new CursoDao();
    private static final Scanner numer = new Scanner(System.in);

    public static void menuAsignaturas() {
        int opcion;

        do {
            mostrarMenuEntidad("ASIGNATURAS");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> imprimir(asignaturaDao.buscarTodos());
                case 2 -> imprimirObjeto(asignaturaDao.buscarPorId(leerEntero("ID: ")));
                case 3 -> insertarAsignatura();
                case 4 -> modificarAsignatura();
                case 5 -> eliminarAsignatura();
                case 0 -> {
                }
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static void insertarAsignatura() {
        int id = leerEntero("ID: ");
        String nombre = leerTexto("Nombre: ");

        Profesor profesor = profesorDao.buscarPorId(
                leerEntero("ID del profesor: "));

        Curso curso = cursoDao.buscarPorId(
                leerEntero("ID del curso: "));

        if (profesor == null || curso == null) {
            System.out.println("No existe el profesor o el curso");
            return;
        }

        Asignatura asignatura = new Asignatura(
                id, nombre, profesor, curso);

        System.out.println(asignaturaDao.insertar(asignatura)
                ? "Asignatura insertada"
                : "Ya existe ese ID");
    }

    private static void modificarAsignatura() {
        Asignatura asignatura = asignaturaDao.buscarPorId(
                leerEntero("ID de la asignatura: "));

        if (asignatura == null) {
            System.out.println("No existe");
            return;
        }

        String nombre = leerTexto("Nuevo nombre: ");

        Profesor profesor = profesorDao.buscarPorId(
                leerEntero("ID del profesor: "));

        Curso curso = cursoDao.buscarPorId(
                leerEntero("ID del curso: "));

        if (profesor == null || curso == null) {
            System.out.println("No existe el profesor o el curso");
            return;
        }

        asignatura.setNombre(nombre);
        asignatura.setProfesor(profesor);
        asignatura.setCurso(curso);

        asignaturaDao.modificar(asignatura);

        System.out.println("Asignatura modificada");
    }

    private static void eliminarAsignatura() {
        boolean eliminado = asignaturaDao.eliminar(leerEntero("ID: "));

        System.out.println(eliminado
                ? "Asignatura eliminada"
                : "No existe la asignatura");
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
