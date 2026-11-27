package com.ejercicio2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Asignatura;
import com.ejercicio2.modelo.Curso;
import com.ejercicio2.modelo.Profesor;
import com.ejercicio2.utils.ConnectToDB;

public class AsignaturaDao implements IDao<Asignatura, Integer> {

    private final Connection connection;

    private static final String SELECT_BASE = """
            SELECT a.codigo_asignatura, a.nombre, a.horas_semanales,
                   p.dni, p.nombre AS nombre_profesor, p.apellidos,
                   c.codigo_curso, c.nombre AS nombre_curso
            FROM asignatura a
            JOIN profesor p ON p.dni = a.dni_profesor
            JOIN curso c ON c.codigo_curso = a.codigo_curso
            """;

    public AsignaturaDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    private Asignatura mapear(ResultSet rs) throws SQLException {

        Profesor profesor = new Profesor();
        profesor.setDni(rs.getString("dni"));
        profesor.setNombre(rs.getString("nombre_profesor"));
        profesor.setApellidos(rs.getString("apellidos"));

        Curso curso = new Curso(rs.getInt("codigo_curso"), rs.getString("nombre_curso"));

        return new Asignatura(
                rs.getInt("codigo_asignatura"),
                rs.getString("nombre"),
                rs.getInt("horas_semanales"),
                profesor,
                curso);
    }

    @Override
    public boolean createRecord(Asignatura model) {

        String sql = """
                INSERT INTO asignatura
                (codigo_asignatura, nombre, horas_semanales, dni_profesor, codigo_curso)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getCodigoAsignatura());
            ps.setString(2, model.getNombre());
            ps.setInt(3, model.getHorasSemanales());
            ps.setString(4, model.getProfesor().getDni());
            ps.setInt(5, model.getCurso().getCodigoCurso());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar asignatura: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Asignatura readRecord(Integer idModel) {

        String sql = SELECT_BASE + " WHERE a.codigo_asignatura = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer asignatura: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Asignatura model, Integer idModelo) {

        String sql = """
                UPDATE asignatura
                SET nombre = ?, horas_semanales = ?, dni_profesor = ?, codigo_curso = ?
                WHERE codigo_asignatura = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, model.getNombre());
            ps.setInt(2, model.getHorasSemanales());
            ps.setString(3, model.getProfesor().getDni());
            ps.setInt(4, model.getCurso().getCodigoCurso());
            ps.setInt(5, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar asignatura: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Asignatura model, Integer idModel) {

        String sql = "DELETE FROM asignatura WHERE codigo_asignatura = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar asignatura: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Asignatura> readAllRecord() {

        List<Asignatura> lista = new ArrayList<>();

        String sql = SELECT_BASE + " ORDER BY a.codigo_asignatura";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar asignaturas: " + e.getMessage());
        }

        return lista;
    }
}
