package com.ejercicio1;

import java.util.Scanner;

import com.ejercicio1.BaseDeDatos.CreacionBaseDatos;
import com.ejercicio1.Tablas.Crud_Departament;

public class Main {
    public static void main(String[] args) {
        Scanner numer = new Scanner(System.in);
        CreacionBaseDatos.crearBD();

        Crud_Departament departamento = new Crud_Departament();
        departamento.crearTabla();

        int opcion;

        do {
            System.out.println("Menu Department");
            System.out.println("1. Crear departamento");
            System.out.println("2. Consultar departamento");
            System.out.println("3. Modificar departamento");
            System.out.println("4. Eliminar Department");
            System.out.println("0. Salir");

            opcion = numer.nextInt();

            switch (opcion) {
                case 1:

                    System.out.println("Nombre: ");
                    String nombre = numer.next();

                    System.out.println("Ubicacion: ");
                    String ubicacion = numer.next();

                    departamento.crear( nombre, ubicacion);
                    break;

                case 2:
                    departamento.consultar();

                    break;

                case 3:
                    System.out.println("Id del departamento");
                    int IDmodifica = numer.nextInt();

                    System.out.println("Nuevo nombre del departamento");
                    String nuevoNombre = numer.next();

                    System.out.println("Nueva ubicacion");
                    String nuevaUbicaion = numer.next();

                    departamento.modificar(IDmodifica, nuevoNombre, nuevaUbicaion);
                    break;

                case 4:
                    System.out.println("Id del departamento");
                    int idEliminar = numer.nextInt();

                    departamento.eliminar(idEliminar);
                     break;

                case 0:
                    System.out.println("Nos fuimos ... ");

                    break;

                default:
                    System.err.println("ERROR ");
                    break;
            }

        } while (opcion != 0);

    }
}