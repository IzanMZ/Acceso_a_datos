package menu;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.List;

import dao.IDao;
import factory.DaoFactory;
import model.Cliente;

public class MenuClientes {

    private Scanner numer = new Scanner(System.in);

    private IDao<Cliente, Integer> dao = DaoFactory.crearClienteDao();

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n CLIENTES ");
            System.out.println("1. Añadir cliente ");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Modificar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver");

            System.out.print("Opcion: ");
            opcion = Integer.parseInt(numer.nextLine());

            try {
                switch (opcion) {

                    case 1:
                        String nombre = leerTexto("Nombre: ");
                        String email = leerTexto("Email: ");
                        String telefono = leerTexto("Teléfono: ");

                        Cliente nuevo = new Cliente(nombre, email, telefono);

                        dao.insertar(nuevo);
                        System.out.println("Cliente añadido.");
                        break;

                    case 2:
                        List<Cliente> lista = dao.listar();
                        lista.forEach(System.out::println);
                        break;

                    case 3:
                        int id = leerEntero("ID: ");
                        System.out.println(dao.buscarPorId(id));
                        break;

                    case 4:
                        int idModificar = leerEntero("ID: ");
                        Cliente c = dao.buscarPorId(idModificar);

                        if (c != null) {
                            c.setNombre(leerTexto("Nuevo nombre: "));
                            c.setEmail(leerTexto("Nuevo email: "));
                            c.setTelefono(leerTexto("Nuevo teléfono: "));

                            dao.modificar(c);
                            System.out.println("Cliente modificado.");
                        } else {
                            System.out.println("Cliente no encontrado.");
                        }
                        break;

                    case 5:
                        int idEliminar = leerEntero("ID: ");

                        if (dao.eliminar(idEliminar)) {
                            System.out.println("Cliente eliminado.");
                        } else {
                            System.out.println("Cliente no encontrado.");
                        }
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opcion no valida.");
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
}
