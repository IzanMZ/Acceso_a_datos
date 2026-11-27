
package com.ejercicio4.menus;

import java.util.List;
import java.util.Scanner;
import com.ejercicio4.dao.AlumnoDao;
import com.ejercicio4.dao.ProfesorDao;
import com.ejercicio4.dao.AsignaturaDao;
import com.ejercicio4.modelo.Alumno;
import com.ejercicio4.modelo.Profesor;
import com.ejercicio4.modelo.Asignatura;

public class MenuConsultas {

    private static final AlumnoDao alumnoDao = new AlumnoDao();
    private static final ProfesorDao profesorDao = new ProfesorDao();
    private static final AsignaturaDao asignaturaDao = new AsignaturaDao();
    private static final Scanner numer = new Scanner(System.in);

    public static void menuConsultas() {
        int opcion;

        do {
            System.out.println("Consultas DB4O");
            System.out.println("1. Buscar alumnos por nombre (QBE)");
            System.out.println("2. Buscar profesores por apellido (NQ)");
            System.out.println("3. Buscar asignaturas por curso (SODA)");
            System.out.println("0. Volver");

            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> consultaQBE();
                case 2 -> consultaNQ();
                case 3 -> consultaSODA();
                case 0 -> {
                }
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static void consultaQBE() {
        String nombre = leerTexto("Nombre del alumno: ");

        List<Alumno> alumnos = alumnoDao.buscarPorNombreQbe(nombre);

        imprimir(alumnos);
    }

    private static void consultaNQ() {
        String apellido = leerTexto("Apellido del profesor: ");

        List<Profesor> profesores =
                profesorDao.buscarPorApellidoNq(apellido);

        imprimir(profesores);
    }

    private static void consultaSODA() {
        int idCurso = leerEntero("ID del curso: ");

        List<Asignatura> asignaturas =
                asignaturaDao.buscarPorCursoSoda(idCurso);

        imprimir(asignaturas);
    }

    private static void imprimir(List<?> objetos) {
        if (objetos.isEmpty()) {
            System.out.println("Sin resultados");
            return;
        }

        objetos.forEach(System.out::println);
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
