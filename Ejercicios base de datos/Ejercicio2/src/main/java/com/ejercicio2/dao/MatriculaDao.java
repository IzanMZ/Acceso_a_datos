package com.ejercicio2.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Matricula;
import com.ejercicio2.utils.ConnectToDB;

public class MatriculaDao implements IDao<Matricula, Integer> {

    private final Connection connection;

    public MatriculaDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    private Matricula mapear(ResultSet rs) throws SQLException {

        BigDecimal nota = rs.getBigDecimal("calificacion");

        return new Matricula(
                rs.getInt("id_matricula"),
                rs.getString("dni_alumno"),
                rs.getInt("codigo_asignatura"),
                nota != null ? nota.doubleValue() : null,
                rs.getString("incidencias"));
    }

    @Override
    public boolean createRecord(Matricula model) {

        String sql = """
                INSERT INTO matricula (dni_alumno, codigo_asignatura, calificacion, incidencias)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, model.getDniAlumno());
            ps.setInt(2, model.getCodigoAsignatura());

            if (model.getCalificacion() != null) {
                ps.setDouble(3, model.getCalificacion());
            } else {
                ps.setNull(3, Types.DECIMAL);
            }

            ps.setString(4, model.getIncidencias());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al matricular: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Matricula readRecord(Integer idModel) {

        String sql = "SELECT * FROM matricula WHERE id_matricula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer matrícula: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Matricula model, Integer idModelo) {

        String sql = "UPDATE matricula SET calificacion = ?, incidencias = ? WHERE id_matricula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            if (model.getCalificacion() != null) {
                ps.setDouble(1, model.getCalificacion());
            } else {
                ps.setNull(1, Types.DECIMAL);
            }

            ps.setString(2, model.getIncidencias());
            ps.setInt(3, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar matrícula: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Matricula model, Integer idModel) {

        String sql = "DELETE FROM matricula WHERE id_matricula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar matrícula: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Matricula> readAllRecord() {

        List<Matricula> lista = new ArrayList<>();

        String sql = "SELECT * FROM matricula ORDER BY id_matricula";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar matrículas: " + e.getMessage());
        }

        return lista;
    }
}
