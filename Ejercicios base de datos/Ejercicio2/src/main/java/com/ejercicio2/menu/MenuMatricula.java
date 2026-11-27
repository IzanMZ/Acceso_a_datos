package com.ejercicio2.menu;

import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuMatricula {
    private final String gestor;
    private final IDao<Matricula, Integer> matriculas;
    private final IDao<Alumno, String> alumnos;
    private final IDao<Asignatura, Integer> asignaturas;

    public MenuMatricula(String gestor) {
        this.gestor = gestor;
        matriculas = DaoFactory.getDao(DaoFactory.DaoType.MATRICULA, gestor);
        alumnos = DaoFactory.getDao(DaoFactory.DaoType.ALUMNO, gestor);
        asignaturas = DaoFactory.getDao(DaoFactory.DaoType.ASIGNATURA, gestor);
    }

    public void mostrar() {
        submenu("MATRÍCULAS",
                () -> listar(matriculas.readAllRecord()),
                () -> mostrarUno(matriculas.readRecord(Entrada.leerEntero("ID de la matrícula: "))),
                this::crearMatricula, this::modificarMatricula, this::eliminarMatricula);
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

    private void crearMatricula() {
        System.out.println("\n Crear matricula");

        String dni = Entrada.leerTexto("DNI del alumno: ");

        Alumno alumno = alumnos.readRecord(dni);

        if (alumno == null) {
            System.out.println("Ese alumno no está registrado.");
            return;
        }

        int codigoAsignatura = Entrada.leerEntero("Código de la asignatura: ");

        Asignatura asignatura = asignaturas.readRecord(codigoAsignatura);

        if (asignatura == null) {
            System.out.println("Esa asignatura no está registrada.");
            return;
        }

        String textoNota = Entrada.leerTexto("Calificación (dejar vacío si no tiene nota): ");

        Double nota = null;

        if (!textoNota.isEmpty()) {
            nota = Double.parseDouble(textoNota);
        }

        String incidencias = Entrada.leerTexto("Incidencias: ");

        Matricula matricula = new Matricula(
                0, dni, codigoAsignatura, nota, incidencias);

        if (matriculas.createRecord(matricula)) {
            System.out.println("Matrícula creada correctamente.");
        } else {
            System.out.println("No se ha podido crear la matrícula.");
        }
    }

    private void modificarMatricula() {
        System.out.println("\n Modificar matricula");

        int id = Entrada.leerEntero("ID de la matrícula: ");

        Matricula matricula = matriculas.readRecord(id);

        if (matricula == null) {
            System.out.println("Esa matrícula no está registrada.");
            return;
        }

        System.out.println("Matrícula encontrada: " + matricula);

        String textoNota = Entrada.leerTexto("Nueva calificación (vacío si no tiene nota): ");

        Double nota = null;

        if (!textoNota.isEmpty()) {
            nota = Double.parseDouble(textoNota);
        }

        String incidencias = Entrada.leerTexto("Nuevas incidencias: ");

        matricula.setCalificacion(nota);
        matricula.setIncidencias(incidencias);

        if (matriculas.update(matricula, id)) {
            System.out.println("Matrícula modificada correctamente.");
        } else {
            System.out.println("No se ha podido modificar la matrícula.");
        }
    }

    private void eliminarMatricula() {
        System.out.println("\n Elimiar matricula");

        int id = Entrada.leerEntero("ID de la matrícula a eliminar: ");

        Matricula matricula = matriculas.readRecord(id);

        if (matricula == null) {
            System.out.println("Esa matrícula no está registrada.");
            return;
        }

        System.out.println("Matrícula encontrada: " + matricula);

        if (matriculas.delete(matricula, id)) {
            System.out.println("Matrícula eliminada correctamente.");
        } else {
            System.out.println("No se ha podido eliminar la matrícula.");
        }
    }
}
