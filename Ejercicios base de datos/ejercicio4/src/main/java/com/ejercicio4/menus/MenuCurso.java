
package com.ejercicio4.menus;

import java.util.List;
import java.util.Scanner;
import com.ejercicio4.dao.CursoDao;
import com.ejercicio4.modelo.Curso;

public class MenuCurso {

    private static final CursoDao cursoDao = new CursoDao();
    private static final Scanner numer = new Scanner(System.in);

    public static void menuCursos() {
        int opcion;

        do {
            mostrarMenuEntidad("CURSOS");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> imprimir(cursoDao.buscarTodos());
                case 2 -> imprimirObjeto(cursoDao.buscarPorId(leerEntero("ID: ")));
                case 3 -> insertarCurso();
                case 4 -> modificarCurso();
                case 5 -> eliminarCurso();
                case 0 -> {
                }
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    private static void insertarCurso() {
        Curso curso = new Curso(
                leerEntero("ID: "),
                leerTexto("Nombre: "));

        System.out.println(cursoDao.insertar(curso)
                ? "Curso insertado"
                : "Ya existe ese ID");
    }

    private static void modificarCurso() {
        Curso curso = cursoDao.buscarPorId(leerEntero("ID: "));

        if (curso == null) {
            System.out.println("No existe");
            return;
        }

        curso.setNombre(leerTexto("Nombre: "));

        cursoDao.modificar(curso);

        System.out.println("Curso modificado");
    }

    private static void eliminarCurso() {
        boolean eliminado = cursoDao.eliminar(leerEntero("ID: "));

        System.out.println(eliminado
                ? "Curso eliminado"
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
