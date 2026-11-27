package com.ejercicio2.menu;

import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuAsignatura {
    private final String gestor;
    private final IDao<Asignatura, Integer> asignaturas;
    private final IDao<Profesor, String> profesores;
    private final IDao<Curso, Integer> cursos;

    public MenuAsignatura(String gestor) {
        this.gestor = gestor;
        asignaturas = DaoFactory.getDao(DaoFactory.DaoType.ASIGNATURA, gestor);
        profesores = DaoFactory.getDao(DaoFactory.DaoType.PROFESOR, gestor);
        cursos = DaoFactory.getDao(DaoFactory.DaoType.CURSO, gestor);
    }

    public void mostrar() {
        submenu("ASIGNATURA",
                () -> listar(asignaturas.readAllRecord()),
                () -> mostrarUno(asignaturas.readRecord(Entrada.leerEntero("Código de la asignatura: "))),
                this::crearAsignatura, this::modificarAsignatura, this::eliminarAsignatura);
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
            System.out.println("\n" + titulo);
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

    private void crearAsignatura() {

        System.out.println("\n Crear asignatura");

        int codigo = Entrada.leerEntero("Código de la asignatura: ");

        Asignatura asignaturaExistente = asignaturas.readRecord(codigo);

        if (asignaturaExistente != null) {
            System.out.println("Ese código ya está registrado.");
            return;
        }

        String nombre = Entrada.leerTexto("Nombre: ");
        int horas = Entrada.leerEntero("Horas semanales: ");

        String dniProfesor = Entrada.leerTexto("DNI del profesor: ");

        Profesor profesor = profesores.readRecord(dniProfesor);

        if (profesor == null) {
            System.out.println("Ese profesor no está registrado.");
            return;
        }

        int codigoCurso = Entrada.leerEntero("Código del curso: ");

        Curso curso = cursos.readRecord(codigoCurso);

        if (curso == null) {
            System.out.println("Ese curso no está registrado.");
            return;
        }

        Asignatura asignatura = new Asignatura(
                codigo, nombre, horas, profesor, curso);

        if (asignaturas.createRecord(asignatura)) {
            System.out.println("Asignatura creada correctamente.");
        } else {
            System.out.println("No se ha podido crear la asignatura.");
        }
    }

    private void modificarAsignatura() {

        System.out.println("\n Modificar asignatura");

        int codigo = Entrada.leerEntero("Código de la asignatura: ");

        Asignatura asignatura = asignaturas.readRecord(codigo);

        if (asignatura == null) {
            System.out.println("Esa asignatura no está registrada.");
            return;
        }

        System.out.println("Asignatura encontrada: " + asignatura);

        asignatura.setNombre(Entrada.leerTexto("Nuevo nombre: "));

        asignatura.setHorasSemanales(
                Entrada.leerEntero("Nuevas horas semanales: "));

        String dniProfesor = Entrada.leerTexto("DNI del nuevo profesor: ");

        Profesor profesor = profesores.readRecord(dniProfesor);

        if (profesor == null) {
            System.out.println("Ese profesor no está registrado.");
            return;
        }

        asignatura.setProfesor(profesor);

        int codigoCurso = Entrada.leerEntero("Código del nuevo curso: ");

        Curso curso = cursos.readRecord(codigoCurso);

        if (curso == null) {
            System.out.println("Ese curso no está registrado.");
            return;
        }

        asignatura.setCurso(curso);

        if (asignaturas.update(asignatura, codigo)) {
            System.out.println("Asignatura modificada correctamente.");
        } else {
            System.out.println("No se ha podido modificar la asignatura.");
        }
    }

    private void eliminarAsignatura() {

        System.out.println("\n Eliminar asignatura");

        int codigo = Entrada.leerEntero("Código de la asignatura: ");

        Asignatura asignatura = asignaturas.readRecord(codigo);

        if (asignatura == null) {
            System.out.println("Esa asignatura no está registrada.");
            return;
        }

        System.out.println("Asignatura encontrada: " + asignatura);

        if (asignaturas.delete(asignatura, codigo)) {
            System.out.println("Asignatura eliminada correctamente.");
        } else {
            System.out.println("No se ha podido eliminar la asignatura.");
        }
    }
}
