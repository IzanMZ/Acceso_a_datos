package com.ejercicio2.menu;

import java.time.LocalDate;
import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuProfesor {
    private final String gestor;
    private final IDao<Profesor, String> profesores;

    public MenuProfesor(String gestor) {
        this.gestor = gestor;
        profesores = DaoFactory.getDao(DaoFactory.DaoType.PROFESOR, gestor);
    }

    public void mostrar() {
        submenu("PROFESOR",
                () -> listar(profesores.readAllRecord()),
                () -> mostrarUno(profesores.readRecord(Entrada.leerTexto("DNI: "))),
                this::crearProfesor, this::modificarProfesor, this::eliminarProfesor);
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

    private void crearProfesor() {
        System.out.println("\n Crear profesor");

        String dni = Entrada.leerTexto("DNI: ");

        Profesor profesorExistente = profesores.readRecord(dni);

        if (profesorExistente != null) {
            System.out.println("Ese DNI ya está registrado.");
            return;
        }

        String nombre = Entrada.leerTexto("Nombre: ");
        String apellidos = Entrada.leerTexto("Apellidos: ");
        String direccion = Entrada.leerTexto("Dirección: ");

        LocalDate fecha = LocalDate.parse(
                Entrada.leerTexto("Fecha de nacimiento (AAAA-MM-DD): "));

        String codigoPostal = Entrada.leerTexto("Código postal: ");
        String telefono = Entrada.leerTexto("Teléfono: ");

        Profesor profesor = new Profesor(
                dni, nombre, apellidos, direccion,
                fecha, codigoPostal, telefono);

        if (profesores.createRecord(profesor)) {
            System.out.println("Profesor creado correctamente.");
        } else {
            System.out.println("No se ha podido crear el profesor.");
        }
    }

    private void modificarProfesor() {
        System.out.println("\n Modificar profesor");

        String dni = Entrada.leerTexto("DNI del profesor a modificar: ");

        Profesor profesor = profesores.readRecord(dni);

        if (profesor == null) {
            System.out.println("Ese profesor no está registrado.");
            return;
        }

        System.out.println("Profesor encontrado: " + profesor);

        profesor.setNombre(Entrada.leerTexto("Nuevo nombre: "));
        profesor.setApellidos(Entrada.leerTexto("Nuevos apellidos: "));
        profesor.setDireccion(Entrada.leerTexto("Nueva dirección: "));

        LocalDate fecha = LocalDate.parse(
                Entrada.leerTexto("Nueva fecha de nacimiento (AAAA-MM-DD): "));

        profesor.setFechaNacimiento(fecha);

        profesor.setCodigoPostal(
                Entrada.leerTexto("Nuevo código postal: "));

        profesor.setTelefono(
                Entrada.leerTexto("Nuevo teléfono: "));

        if (profesores.update(profesor, dni)) {
            System.out.println("Profesor modificado correctamente.");
        } else {
            System.out.println("No se ha podido modificar el profesor.");
        }
    }

    private void eliminarProfesor() {
        System.out.println("\n Eliminar profesor");

        String dni = Entrada.leerTexto("DNI del profesor a eliminar: ");

        Profesor profesor = profesores.readRecord(dni);

        if (profesor == null) {
            System.out.println("Ese profesor no está registrado.");
            return;
        }

        System.out.println("Profesor encontrado: " + profesor);

        if (profesores.delete(profesor, dni)) {
            System.out.println("Profesor eliminado correctamente.");
        } else {
            System.out.println("No se ha podido eliminar el profesor.");
        }
    }
}
