package com.ejercicio2.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Profesor;
import com.ejercicio2.utils.ConnectToDB;

public class ProfesorDao implements IDao<Profesor, String> {

    private final Connection connection;

    public ProfesorDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    private Profesor mapear(ResultSet rs) throws SQLException {

        Date fecha = rs.getDate("fecha_nacimiento");

        return new Profesor(
                rs.getString("dni"),
                rs.getString("nombre"),
                rs.getString("apellidos"),
                rs.getString("direccion"),
                fecha != null ? fecha.toLocalDate() : null,
                rs.getString("codigo_postal"),
                rs.getString("telefono"));
    }

    @Override
    public boolean createRecord(Profesor model) {

        String sql = """
                INSERT INTO profesor
                (dni, nombre, apellidos, direccion, fecha_nacimiento, codigo_postal, telefono)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, model.getDni());
            ps.setString(2, model.getNombre());
            ps.setString(3, model.getApellidos());
            ps.setString(4, model.getDireccion());
            ps.setDate(5, model.getFechaNacimiento() != null ? Date.valueOf(model.getFechaNacimiento()) : null);
            ps.setString(6, model.getCodigoPostal());
            ps.setString(7, model.getTelefono());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar profesor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Profesor readRecord(String idModel) {

        String sql = "SELECT * FROM profesor WHERE dni = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer profesor: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Profesor model, String idModelo) {

        String sql = """
                UPDATE profesor
                SET nombre = ?, apellidos = ?, direccion = ?, fecha_nacimiento = ?,
                    codigo_postal = ?, telefono = ?
                WHERE dni = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, model.getNombre());
            ps.setString(2, model.getApellidos());
            ps.setString(3, model.getDireccion());
            ps.setDate(4, model.getFechaNacimiento() != null ? Date.valueOf(model.getFechaNacimiento()) : null);
            ps.setString(5, model.getCodigoPostal());
            ps.setString(6, model.getTelefono());
            ps.setString(7, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar profesor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Profesor model, String idModel) {

        String sql = "DELETE FROM profesor WHERE dni = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar profesor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Profesor> readAllRecord() {

        List<Profesor> lista = new ArrayList<>();

        String sql = "SELECT * FROM profesor ORDER BY apellidos, nombre";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar profesor: " + e.getMessage());
        }

        return lista;
    }
}
