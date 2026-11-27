package menu;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;

import dao.IDao;
import factory.DaoFactory;
import model.Venta;

public class MenuVentas {

    private Scanner numer = new Scanner(System.in);

    private IDao<Venta, Integer> dao = DaoFactory.crearVentaDao();

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n VENTAS ");
            System.out.println("1. Registrar venta");
            System.out.println("2. Listar ventas");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Modificar venta");
            System.out.println("5. Eliminar venta");
            System.out.println("0. Volver");

            System.out.print("Opcion: ");
            opcion = Integer.parseInt(numer.nextLine());

            try {
                switch (opcion) {

                    case 1:
                        int idVideojuego = leerEntero("ID del videojuego: ");
                        int idCliente = leerEntero("ID del cliente: ");
                        int cantidad = leerEntero("Cantidad: ");
                        LocalDate fecha = leerFecha("Fecha (AAAA-MM-DD): ");

                        Venta nueva = new Venta(
                                idVideojuego,
                                idCliente,
                                cantidad,
                                fecha,
                                0);

                        if (dao.insertar(nueva)) {
                            System.out.println("Venta registrada correctamente.");
                        } else {
                            System.out.println("No se pudo registrar comprueba el videojuego y el stock.");
                        }
                        break;

                    case 2:
                        List<Venta> lista = dao.listar();
                        lista.forEach(System.out::println);
                        break;

                    case 3:
                        int id = leerEntero("ID de venta: ");
                        System.out.println(dao.buscarPorId(id));
                        break;

                    case 4:
                        int idModificar = leerEntero("ID de venta: ");
                        Venta v = dao.buscarPorId(idModificar);

                        if (v != null) {
                            int videojuego = leerEntero("Nuevo ID del videojuego: ");
                            int cliente = leerEntero("Nuevo ID del cliente: ");
                            int nuevaCantidad = leerEntero("Nueva cantidad: ");
                            LocalDate nuevaFecha = leerFecha("Nueva fecha (AAAA-MM-DD): ");

                            Venta modificada = new Venta(
                                    idModificar,
                                    videojuego,
                                    cliente,
                                    nuevaCantidad,
                                    nuevaFecha,
                                    0);

                            if (dao.modificar(modificada)) {
                                System.out.println("Venta modificada correctamente.");
                            } else {
                                System.out.println("No se pudo modificar la venta.");
                            }

                        } else {
                            System.out.println("Venta no encontrada.");
                        }
                        break;

                    case 5:
                        int idEliminar = leerEntero("ID de venta: ");

                        if (dao.eliminar(idEliminar)) {
                            System.out.println("Venta eliminada.");
                        } else {
                            System.out.println("Venta no encontrada.");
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

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(numer.nextLine());
    }

    private LocalDate leerFecha(String mensaje) {
        System.out.print(mensaje);
        return LocalDate.parse(numer.nextLine());
    }
}
