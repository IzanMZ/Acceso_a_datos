package com.ejercicio2.menu;

import java.util.List;
import com.ejercicio2.factory.DaoFactory;
import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.*;
import com.ejercicio2.utils.Entrada;

public class MenuAula {
    private final String gestor;
    private final IDao<Aula, Integer> aulas;

    public MenuAula(String gestor) {
        this.gestor = gestor;
        aulas = DaoFactory.getDao(DaoFactory.DaoType.AULA, gestor);
    }

    public void mostrar() {
        submenu("AULA",
                () -> listar(aulas.readAllRecord()),
                () -> mostrarUno(aulas.readRecord(Entrada.leerEntero("Código del aula: "))),
                this::crearAula, this::modificarAula, this::eliminarAula);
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

    private void crearAula() {

        System.out.println("\n Crear aula");

        int codigo = Entrada.leerEntero("Código del aula: ");

        Aula aulaExistente = aulas.readRecord(codigo);

        if (aulaExistente != null) {
            System.out.println("Ese código de aula ya está registrado.");
            return;
        }

        int piso = Entrada.leerEntero("Piso: ");
        int pupitres = Entrada.leerEntero("Número de pupitres: ");

        Aula aula = new Aula(codigo, piso, pupitres);

        if (aulas.createRecord(aula)) {
            System.out.println("Aula creada correctamente.");
        } else {
            System.out.println("No se ha podido crear el aula.");
        }
    }

    private void modificarAula() {

        System.out.println("\n Modificar aula");

        int codigo = Entrada.leerEntero("Código del aula a modificar: ");

        Aula aula = aulas.readRecord(codigo);

        if (aula == null) {
            System.out.println("Ese código de aula no está registrado.");
            return;
        }

        System.out.println("Aula encontrada: " + aula);

        aula.setPiso(Entrada.leerEntero("Nuevo piso: "));
        aula.setNumeroPupitres(
                Entrada.leerEntero("Nuevo número de pupitres: "));

        if (aulas.update(aula, codigo)) {
            System.out.println("Aula modificada correctamente.");
        } else {
            System.out.println("No se ha podido modificar el aula.");
        }
    }

    private void eliminarAula() {

        System.out.println("\n Eliminar aula");

        int codigo = Entrada.leerEntero("Código del aula a eliminar: ");

        Aula aula = aulas.readRecord(codigo);

        if (aula == null) {
            System.out.println("Ese código de aula no está registrado.");
            return;
        }

        System.out.println("Aula encontrada: " + aula);

        if (aulas.delete(aula, codigo)) {
            System.out.println("Aula eliminada correctamente.");
        } else {
            System.out.println("No se ha podido eliminar el aula.");
        }
    }
}
