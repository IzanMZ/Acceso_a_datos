package com.ejercicio2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Curso;
import com.ejercicio2.utils.ConnectToDB;

public class CursoDao implements IDao<Curso, Integer> {

    private final Connection connection;

    public CursoDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    @Override
    public boolean createRecord(Curso model) {

        String sql = "INSERT INTO curso (codigo_curso, nombre) VALUES (?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getCodigoCurso());
            ps.setString(2, model.getNombre());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar curso: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Curso readRecord(Integer idModel) {

        String sql = "SELECT * FROM curso WHERE codigo_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Curso(rs.getInt("codigo_curso"), rs.getString("nombre"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer curso: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Curso model, Integer idModelo) {

        String sql = "UPDATE curso SET nombre = ? WHERE codigo_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, model.getNombre());
            ps.setInt(2, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar curso: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Curso model, Integer idModel) {

        String sql = "DELETE FROM curso WHERE codigo_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            // Si el curso tiene asignaturas la clave foránea impide borrarlo
            System.out.println("Error al eliminar curso: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Curso> readAllRecord() {

        List<Curso> lista = new ArrayList<>();

        String sql = "SELECT * FROM curso ORDER BY codigo_curso";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Curso(rs.getInt("codigo_curso"), rs.getString("nombre")));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar cursos: " + e.getMessage());
        }

        return lista;
    }
}
