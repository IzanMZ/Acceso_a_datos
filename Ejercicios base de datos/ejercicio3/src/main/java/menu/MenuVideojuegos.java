package menu;

import java.util.Scanner;
import java.sql.SQLException;
import java.util.List;

import dao.IDao;
import factory.DaoFactory;
import model.Videojuego;

public class MenuVideojuegos {

    private Scanner numer = new Scanner(System.in);

    private IDao<Videojuego, Integer> dao = DaoFactory.crearVideojuegoDao();

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n VIDEOJUEGOS ");
            System.out.println("1. Añadir videojuego");
            System.out.println("2. Listar videojuegos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Modificar videojuego");
            System.out.println("5. Eliminar videojuego");
            System.out.println("0. Volver");

            System.out.print("Opción: ");
            opcion = Integer.parseInt(numer.nextLine());

            try {
                switch (opcion) {

                    case 1:
                        String nombre = leerTexto("Nombre: ");
                        String genero = leerTexto("Género: ");
                        double precio = leerDouble("Precio: ");
                        int stock = leerEntero("Stock: ");

                        Videojuego nuevo = new Videojuego(nombre, genero, precio, stock);

                        dao.insertar(nuevo);
                        System.out.println("Videojuego añadido.");
                        break;
                    case 2:
                        List<Videojuego> lista = dao.listar();
                        lista.forEach(System.out::println);
                        break;

                    case 3:
                        int id = leerEntero("ID: ");
                        System.out.println(dao.buscarPorId(id));
                        break;

                    case 4:
                        int idModificar = leerEntero("ID: ");
                        Videojuego v = dao.buscarPorId(idModificar);

                        if (v != null) {
                            v.setNombre(leerTexto("Nuevo nombre: "));
                            v.setGenero(leerTexto("Nuevo género: "));
                            v.setPrecio(leerDouble("Nuevo precio: "));
                            v.setStock(leerEntero("Nuevo stock: "));

                            dao.modificar(v);
                            System.out.println("Videojuego modificado.");
                        } else {
                            System.out.println("Videojuego no encontrado.");
                        }
                        break;

                    case 5:
                        int idEliminar = leerEntero("ID: ");

                        if (dao.eliminar(idEliminar)) {
                            System.out.println("Videojuego eliminado.");
                        } else {
                            System.out.println("Videojuego no encontrado.");
                        }
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return numer.nextLine();
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(numer.nextLine());
    }

    private double leerDouble(String mensaje) {
        System.out.print(mensaje);
        return Double.parseDouble(numer.nextLine().replace(",", "."));
    }
}
