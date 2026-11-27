package com.ejercicio2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Horario;
import com.ejercicio2.utils.ConnectToDB;


public class HorarioDao implements IDao<Horario, Integer> {

    private final Connection connection;

    public HorarioDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    private Horario mapear(ResultSet rs) throws SQLException {

        return new Horario(
                rs.getInt("id_horario"),
                rs.getInt("codigo_asignatura"),
                rs.getInt("codigo_aula"),
                rs.getInt("mes"),
                rs.getInt("dia"),
                rs.getTime("hora").toLocalTime());
    }

    @Override
    public boolean createRecord(Horario model) {

        String sql = """
                INSERT INTO horario (codigo_asignatura, codigo_aula, mes, dia, hora)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getCodigoAsignatura());
            ps.setInt(2, model.getCodigoAula());
            ps.setInt(3, model.getMes());
            ps.setInt(4, model.getDia());
            ps.setTime(5, Time.valueOf(model.getHora()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar horario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Horario readRecord(Integer idModel) {

        String sql = "SELECT * FROM horario WHERE id_horario = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer horario: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Horario model, Integer idModelo) {

        String sql = """
                UPDATE horario
                SET codigo_asignatura = ?, codigo_aula = ?, mes = ?, dia = ?, hora = ?
                WHERE id_horario = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getCodigoAsignatura());
            ps.setInt(2, model.getCodigoAula());
            ps.setInt(3, model.getMes());
            ps.setInt(4, model.getDia());
            ps.setTime(5, Time.valueOf(model.getHora()));
            ps.setInt(6, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar horario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Horario model, Integer idModel) {

        String sql = "DELETE FROM horario WHERE id_horario = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar horario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Horario> readAllRecord() {

        List<Horario> lista = new ArrayList<>();

        String sql = "SELECT * FROM horario ORDER BY mes, dia, hora";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar horarios: " + e.getMessage());
        }

        return lista;
    }
}
