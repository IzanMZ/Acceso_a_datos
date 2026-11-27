package com.ejercicio2.menu;

import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuCurso {
    private final String gestor;
    private final IDao<Curso, Integer> cursos;

    public MenuCurso(String gestor) {
        this.gestor = gestor;
        cursos = DaoFactory.getDao(DaoFactory.DaoType.CURSO, gestor);
    }

    public void mostrar() {
        submenu("CURSO",
                () -> listar(cursos.readAllRecord()),
                () -> mostrarUno(cursos.readRecord(Entrada.leerEntero("Código del curso: "))),
                this::crearCurso, this::modificarCurso, this::eliminarCurso);
    }

    private <T> void listar(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }
        for (T elemento : lista)
            System.out.println(elemento);
    }

    private <T> void mostrarUno(T elemento) {
        if (elemento == null)
            System.out.println("No se ha encontrado el registro.");
        else
            System.out.println(elemento);
    }

    private void submenu(String titulo, Runnable listar, Runnable buscar, Runnable crear, Runnable modificar,
            Runnable eliminar) {
        int opcion;
        do {
            System.out.println("\n===== " + titulo + " =====");
            System.out.println("1. Listar todos\n2. Buscar uno\n3. Crear\n4. Modificar\n5. Eliminar\n0. Volver");
            opcion = Entrada.leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> listar.run();
                case 2 -> buscar.run();
                case 3 -> crear.run();
                case 4 -> modificar.run();
                case 5 -> eliminar.run();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void crearCurso() {
        System.out.println("\n Crear curso");

        int codigo = Entrada.leerEntero("Código del curso: ");

        Curso cursoExistente = cursos.readRecord(codigo);

        if (cursoExistente != null) {
            System.out.println("Ese código de curso ya está registrado.");
            return;
        }

        String nombre = Entrada.leerTexto("Nombre del curso: ");

        Curso curso = new Curso(codigo, nombre);

        if (cursos.createRecord(curso)) {
            System.out.println("Curso creado correctamente.");
        } else {
            System.out.println("No se ha podido crear el curso.");
        }
    }

    private void modificarCurso() {
        System.out.println("\n Modificar curso");

        int codigo = Entrada.leerEntero("Código del curso a modificar: ");

        Curso curso = cursos.readRecord(codigo);

        if (curso == null) {
            System.out.println("Ese curso no está registrado.");
            return;
        }

        System.out.println("Curso encontrado: " + curso);

        String nombre = Entrada.leerTexto("Nuevo nombre del curso: ");

        curso.setNombre(nombre);

        if (cursos.update(curso, codigo)) {
            System.out.println("Curso modificado correctamente.");
        } else {
            System.out.println("No se ha podido modificar el curso.");
        }
    }

    private void eliminarCurso() {
        System.out.println("\n Elimiar curso");

        int codigo = Entrada.leerEntero("Código del curso a eliminar: ");

        Curso curso = cursos.readRecord(codigo);

        if (curso == null) {
            System.out.println("Ese curso no está registrado.");
            return;
        }

        System.out.println("Curso encontrado: " + curso);

        if (cursos.delete(curso, codigo)) {
            System.out.println("Curso eliminado correctamente.");
        } else {
            System.out.println("No se ha podido eliminar el curso.");
        }
    }
}
