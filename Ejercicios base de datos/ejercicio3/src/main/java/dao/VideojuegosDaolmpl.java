package dao;

import database.ConexionDB;
import model.Videojuego;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideojuegosDaolmpl implements IDao<Videojuego, Integer> {

    public VideojuegosDaolmpl() {
        try {
            crearTabla();
        } catch (SQLException e) {
            throw new RuntimeException("Error al crear tabla videojuego", e);
        }
    }

    private void crearTabla() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS videojuego (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    genero TEXT NOT NULL,
                    precio REAL NOT NULL,
                    stock INTEGER NOT NULL
                )
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                Statement st = con.createStatement()) {

            st.executeUpdate(sql);
        }
    }

    @Override
    public List<Videojuego> listar() throws SQLException {

        List<Videojuego> lista = new ArrayList<>();

        String sql = "SELECT * FROM videojuego";

        try (Connection con = ConexionDB.getInstancia().conectar();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Videojuego v = new Videojuego(
                        rs.getInt("ID"),
                        rs.getString("nombre"),
                        rs.getString("genero"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"));

                lista.add(v);
            }
        }

        return lista;
    }

    @Override
    public Videojuego buscarPorId(Integer id) throws SQLException {

        String sql = "SELECT * FROM videojuego WHERE id = ?";

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Videojuego(
                            rs.getInt("ID"),
                            rs.getString("nombre"),
                            rs.getString("genero"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"));
                }
            }
        }

        return null;
    }

    @Override
    public boolean insertar(Videojuego videojuego) throws SQLException {

        String sql = """
                INSERT INTO videojuego (nombre, genero, precio, stock)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, videojuego.getNombre());
            ps.setString(2, videojuego.getGenero());
            ps.setDouble(3, videojuego.getPrecio());
            ps.setInt(4, videojuego.getStock());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean modificar(Videojuego videojuego) throws SQLException {

        String sql = """
                UPDATE videojuego
                SET nombre = ?, genero = ?, precio = ?, stock = ?
                WHERE id = ?
                """;

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, videojuego.getNombre());
            ps.setString(2, videojuego.getGenero());
            ps.setDouble(3, videojuego.getPrecio());
            ps.setInt(4, videojuego.getStock());
            ps.setInt(5, videojuego.getId());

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
