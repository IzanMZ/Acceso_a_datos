
package com.ejercicio4.menus;

import java.util.List;
import java.util.Scanner;
import com.ejercicio4.dao.AlumnoDao;
import com.ejercicio4.dao.AsignaturaDao;
import com.ejercicio4.modelo.Alumno;
import com.ejercicio4.modelo.Asignatura;

public class MenuAlumno {

    private static final AlumnoDao alumnoDao = new AlumnoDao();
    private static final AsignaturaDao asignaturaDao = new AsignaturaDao();
    private static final Scanner numer = new Scanner(System.in);

    public static void menuAlumnos() {
        int opcion;

        do {
            mostrarMenuEntidad("ALUMNOS");
            System.out.println("6. Matricular en asignatura");

            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> imprimir(alumnoDao.buscarTodos());
                case 2 -> imprimirObjeto(alumnoDao.buscarPorId(leerEntero("ID: ")));
                case 3 -> insertarAlumno();
                case 4 -> modificarAlumno();
                case 5 -> eliminarAlumno();
                case 6 -> matricularAlumno();
                case 0 -> {
                }
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static void insertarAlumno() {
        Alumno alumno = new Alumno(
                leerEntero("ID: "),
                leerTexto("Nombre: "),
                leerTexto("Apellidos: ")
        );

        System.out.println(alumnoDao.insertar(alumno)
                ? "Alumno insertado"
                : "Ya existe ese ID");
    }

    private static void modificarAlumno() {
        Alumno alumno = alumnoDao.buscarPorId(leerEntero("ID: "));

        if (alumno == null) {
            System.out.println("No existe");
            return;
        }

        alumno.setNombre(leerTexto("Nombre: "));
        alumno.setApellidos(leerTexto("Apellidos: "));

        alumnoDao.modificar(alumno);

        System.out.println("Alumno modificado");
    }

    private static void eliminarAlumno() {
        boolean eliminado = alumnoDao.eliminar(leerEntero("ID: "));

        System.out.println(eliminado
                ? "Alumno eliminado"
                : "No existe el alumno");
    }

    private static void matricularAlumno() {
        Alumno alumno = alumnoDao.buscarPorId(
                leerEntero("ID del alumno: "));

        Asignatura asignatura = asignaturaDao.buscarPorId(
                leerEntero("ID de la asignatura: "));

        if (alumno == null || asignatura == null) {
            System.out.println("No existe el alumno o la asignatura");
            return;
        }

        boolean matriculado = alumno.getAsignaturas().stream()
                .anyMatch(actual -> actual.getId() == asignatura.getId());

        if (matriculado) {
            System.out.println("El alumno ya está matriculado");
            return;
        }

        alumno.getAsignaturas().add(asignatura);
        asignatura.getAlumnos().add(alumno);

        alumnoDao.modificar(alumno);
        asignaturaDao.modificar(asignatura);

        System.out.println("Matrícula realizada");
    }

    private static void mostrarMenuEntidad(String entidad) {
        System.out.println("\n" + entidad );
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
