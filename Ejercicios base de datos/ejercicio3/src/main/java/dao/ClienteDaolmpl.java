package dao;

import database.ConexionDB;
import model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaolmpl implements IDao<Cliente, Integer> {

    public ClienteDaolmpl() {
        try {
            crearTabla();
        } catch (SQLException e) {
            throw new RuntimeException("Error al crear tabla cliente", e);
        }
    }

    private void crearTabla() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS cliente (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    email TEXT NOT NULL,
                    telefono TEXT NOT NULL
                )
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                Statement st = con.createStatement()) {

            st.executeUpdate(sql);
        }
    }

    @Override
    public List<Cliente> listar() throws SQLException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionDB.getInstancia().conectar();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getString("telefono"));

                lista.add(c);
            }
        }

        return lista;
    }

    @Override
    public Cliente buscarPorId(Integer id) throws SQLException {

        String sql = "SELECT * FROM cliente WHERE id = ?";

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("telefono"));
                }
            }
        }

        return null;
    }

    @Override
    public boolean insertar(Cliente cliente) throws SQLException {

        String sql = """
                INSERT INTO cliente (nombre, email, telefono)
                VALUES (?, ?, ?)
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefono());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean modificar(Cliente cliente) throws SQLException {

        String sql = """
                UPDATE cliente
                SET nombre = ?, email = ?, telefono = ?
                WHERE id = ?
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId());

            return ps.executeUpdate() > 0;
        }
    }

  @Override
    public boolean eliminar(Integer id) throws SQLException {

        String sql = "DELETE FROM videojuego WHERE id = ?";

        boolean eliminado;

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            eliminado = ps.executeUpdate() > 0;
        }

        if (eliminado) {
            try (Connection con = ConexionDB.getInstancia().conectar();
                    Statement st = con.createStatement()) {

                st.execute("VACUUM");
            }
        }

        return eliminado;
    }
}
