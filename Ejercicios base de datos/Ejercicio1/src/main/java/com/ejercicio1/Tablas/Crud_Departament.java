package com.ejercicio1.Tablas;

import java.sql.Connection;
import java.sql.Statement;
import com.ejercicio1.BaseDeDatos.Departamento;
import com.ejercicio1.BaseDeDatos.Conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Crud_Departament {

    public void crearTabla() {
        String sql = """
                CREATE TABLE IF NOT EXISTS departamento (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre VARCHAR(15),
                    ubicacion VARCHAR(15)
                )
                """;

        try (Connection con = Conexion.conectar();
                Statement st = con.createStatement()) {

            st.execute(sql);

        } catch (SQLException e) {
            System.out.println("Error al crear tabla: " + e.getMessage());
        }
    }

    public void crear(String nombre, String ubicacion) {

        String sql = """
                INSERT INTO departamento (nombre, ubicacion)
                VALUES (?, ?)
                """;

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, ubicacion);

            ps.executeUpdate();

            System.out.println("Departamento añadido.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void consultar() {

        String sql = "SELECT * FROM departamento";

        try (Connection con = Conexion.conectar();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Departamento departamento = new Departamento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("ubicacion"));

                System.out.println(departamento);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void modificar(int id, String nombre, String ubicacion) {
        String sql = """
                UPDATE departamento
                SET nombre = ?, ubicacion = ?
                WHERE id = ?
                """;

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, ubicacion);
            ps.setInt(3, id);

            int filas = ps.executeUpdate();

            System.out.println(filas > 0
                    ? "Departamento modificado."
                    : "Departamento inexistente.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM departamento WHERE id = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            System.out.println(filas > 0
                    ? "Departamento eliminado."
                    : "Departamento inexistente.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
