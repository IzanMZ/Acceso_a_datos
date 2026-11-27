package com.ejercicio2.menu;

import java.time.LocalTime;
import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuHorario {
    private final String gestor;
    private final IDao<Horario, Integer> horarios;
    private final IDao<Asignatura, Integer> asignaturas;
    private final IDao<Aula, Integer> aulas;

    public MenuHorario(String gestor) {
        this.gestor = gestor;
        horarios = DaoFactory.getDao(DaoFactory.DaoType.HORARIO, gestor);
        asignaturas = DaoFactory.getDao(DaoFactory.DaoType.ASIGNATURA, gestor);
        aulas = DaoFactory.getDao(DaoFactory.DaoType.AULA, gestor);
    }

    public void mostrar() {
        submenu("HORARIO",
                () -> listar(horarios.readAllRecord()),
                () -> mostrarUno(horarios.readRecord(Entrada.leerEntero("ID del horario: "))),
                this::crearHorario, this::modificarHorario, this::eliminarHorario);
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

    private void crearHorario() {
        System.out.println("\n Crear horario");

        int codigoAsignatura = Entrada.leerEntero("Código de la asignatura: ");

        Asignatura asignatura = asignaturas.readRecord(codigoAsignatura);

        if (asignatura == null) {
            System.out.println("Esa asignatura no está registrada.");
            return;
        }

        int codigoAula = Entrada.leerEntero("Código del aula: ");

        Aula aula = aulas.readRecord(codigoAula);

        if (aula == null) {
            System.out.println("Esa aula no está registrada.");
            return;
        }

        int mes = Entrada.leerEntero("Mes (1-12): ");
        int dia = Entrada.leerEntero("Día (1-31): ");

        LocalTime hora = LocalTime.parse(
                Entrada.leerTexto("Hora (HH:mm): "));

        Horario horario = new Horario(
                0, codigoAsignatura, codigoAula, mes, dia, hora);

        if (horarios.createRecord(horario)) {
            System.out.println("Horario creado correctamente.");
        } else {
            System.out.println("No se ha podido crear el horario.");
        }
    }

    private void modificarHorario() {
        System.out.println("\n Modificar horario");

        int id = Entrada.leerEntero("ID del horario a modificar: ");

        Horario horario = horarios.readRecord(id);

        if (horario == null) {
            System.out.println("Ese horario no está registrado.");
            return;
        }

        System.out.println("Horario encontrado: " + horario);

        int codigoAsignatura = Entrada.leerEntero("Nuevo código de asignatura: ");

        Asignatura asignatura = asignaturas.readRecord(codigoAsignatura);

        if (asignatura == null) {
            System.out.println("Esa asignatura no está registrada.");
            return;
        }

        int codigoAula = Entrada.leerEntero("Nuevo código de aula: ");

        Aula aula = aulas.readRecord(codigoAula);

        if (aula == null) {
            System.out.println("Esa aula no está registrada.");
            return;
        }

        int mes = Entrada.leerEntero("Nuevo mes: ");
        int dia = Entrada.leerEntero("Nuevo día: ");

        LocalTime hora = LocalTime.parse(
                Entrada.leerTexto("Nueva hora (HH:mm): "));

        horario.setCodigoAsignatura(codigoAsignatura);
        horario.setCodigoAula(codigoAula);
        horario.setMes(mes);
        horario.setDia(dia);
        horario.setHora(hora);

        if (horarios.update(horario, id)) {
            System.out.println("Horario modificado correctamente.");
        } else {
            System.out.println("No se ha podido modificar el horario.");
        }
    }

    private void eliminarHorario() {
        System.out.println("\n Eliminar horario");

        int id = Entrada.leerEntero("ID del horario a eliminar: ");

        Horario horario = horarios.readRecord(id);

        if (horario == null) {
            System.out.println("Ese horario no está registrado.");
            return;
        }

        System.out.println("Horario encontrado: " + horario);

        if (horarios.delete(horario, id)) {
            System.out.println("Horario eliminado correctamente.");
        } else {
            System.out.println("No se ha podido eliminar el horario.");
        }
    }
}
