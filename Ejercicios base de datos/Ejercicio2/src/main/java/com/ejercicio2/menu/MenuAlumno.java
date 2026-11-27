package com.ejercicio2.menu;

import java.time.LocalDate;
import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuAlumno {
    private final String gestor;
    private final IDao<Alumno, String> alumnos;

    public MenuAlumno(String gestor) {
        this.gestor = gestor;
        alumnos = DaoFactory.getDao(DaoFactory.DaoType.ALUMNO, gestor);
    }

    public void mostrar() {
        submenu("ALUMNO",
                () -> listar(alumnos.readAllRecord()),
                () -> mostrarUno(alumnos.readRecord(Entrada.leerTexto("DNI: "))),
                this::crearAlumno, this::modificarAlumno, this::eliminarAlumno);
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
            System.out.println("\n" + titulo );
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

    private void crearAlumno() {

        System.out.println("\n Crear alumno");

        String dni = Entrada.leerTexto("DNI: ");

        Alumno alumnoExistente = alumnos.readRecord(dni);

        if (alumnoExistente != null) {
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

        Alumno alumno = new Alumno(
                dni, nombre, apellidos, direccion,
                fecha, codigoPostal, telefono);

        if (alumnos.createRecord(alumno)) {
            System.out.println("Alumno creado correctamente.");
        } else {
            System.out.println("No se ha podido crear el alumno.");
        }
    }

    private void modificarAlumno() {

        System.out.println("\n Modificar alumno");

        String dni = Entrada.leerTexto("DNI del alumno a modificar: ");

        Alumno alumno = alumnos.readRecord(dni);

        if (alumno == null) {
            System.out.println("Ese DNI no está registrado.");
            return;
        }

        System.out.println("Alumno encontrado: " + alumno);

        alumno.setNombre(Entrada.leerTexto("Nuevo nombre: "));
        alumno.setApellidos(Entrada.leerTexto("Nuevos apellidos: "));
        alumno.setDireccion(Entrada.leerTexto("Nueva dirección: "));

        LocalDate fecha = LocalDate.parse(
                Entrada.leerTexto("Nueva fecha de nacimiento (AAAA-MM-DD): "));

        alumno.setFechaNacimiento(fecha);

        alumno.setCodigoPostal(Entrada.leerTexto("Nuevo código postal: "));
        alumno.setTelefono(Entrada.leerTexto("Nuevo teléfono: "));

        if (alumnos.update(alumno, dni)) {
            System.out.println("Alumno modificado correctamente.");
        } else {
            System.out.println("No se ha podido modificar el alumno.");
        }
    }

    private void eliminarAlumno() {

        System.out.println("\n Eliminar alumno");

        String dni = Entrada.leerTexto("DNI del alumno a eliminar: ");

        Alumno alumno = alumnos.readRecord(dni);

        if (alumno == null) {
            System.out.println("Ese DNI no está registrado.");
            return;
        }

        System.out.println("Alumno encontrado: " + alumno);

        if (alumnos.delete(alumno, dni)) {
            System.out.println("Alumno eliminado correctamente.");
        } else {
            System.out.println("No se ha podido eliminar el alumno.");
        }
    }
}
