package com.ejercicio2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ejercicio2.iFace.IDao;
import com.ejercicio2.modelo.Aula;
import com.ejercicio2.utils.ConnectToDB;

public class AulaDao implements IDao<Aula, Integer> {

    private final Connection connection;

    public AulaDao(String gestor) {
        connection = ConnectToDB.connectToDB(gestor);
    }

    @Override
    public boolean createRecord(Aula model) {

        String sql = "INSERT INTO aula (codigo_aula, piso, numero_pupitres) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getCodigoAula());
            ps.setInt(2, model.getPiso());
            ps.setInt(3, model.getNumeroPupitres());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar aula: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Aula readRecord(Integer idModel) {

        String sql = "SELECT * FROM aula WHERE codigo_aula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Aula(
                            rs.getInt("codigo_aula"),
                            rs.getInt("piso"),
                            rs.getInt("numero_pupitres"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer aula: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Aula model, Integer idModelo) {

        String sql = "UPDATE aula SET piso = ?, numero_pupitres = ? WHERE codigo_aula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, model.getPiso());
            ps.setInt(2, model.getNumeroPupitres());
            ps.setInt(3, idModelo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar aula: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(Aula model, Integer idModel) {

        String sql = "DELETE FROM aula WHERE codigo_aula = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idModel);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar aula: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Aula> readAllRecord() {

        List<Aula> lista = new ArrayList<>();

        String sql = "SELECT * FROM aula ORDER BY codigo_aula";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Aula(
                        rs.getInt("codigo_aula"),
                        rs.getInt("piso"),
                        rs.getInt("numero_pupitres")));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar aulas: " + e.getMessage());
        }

        return lista;
    }
}
