
package dao;

import database.ConexionDB;
import model.Venta;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentaDaolmpl implements IDao<Venta, Integer> {

    public VentaDaolmpl() {
        try {
            String sql = """
                    CREATE TABLE IF NOT EXISTS venta (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        idVideojuego INTEGER NOT NULL,
                        idCliente INTEGER NOT NULL,
                        cantidad INTEGER NOT NULL,
                        fecha TEXT NOT NULL,
                        total REAL NOT NULL,
                        FOREIGN KEY (idVideojuego) REFERENCES videojuego(id),
                        FOREIGN KEY (idCliente) REFERENCES cliente(id)
                    )
                    """;

            try (Connection con = ConexionDB.getInstancia().conectar();
                    Statement st = con.createStatement()) {
                st.executeUpdate(sql);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Listar ventas
    @Override
    public List<Venta> listar() throws SQLException {

        List<Venta> lista = new ArrayList<>();

        String sql = "SELECT * FROM venta";

        try (Connection con = ConexionDB.getInstancia().conectar();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Venta(
                        rs.getInt("id"),
                        rs.getInt("idVideojuego"),
                        rs.getInt("idCliente"),
                        rs.getInt("cantidad"),
                        LocalDate.parse(rs.getString("fecha")),
                        rs.getDouble("total")));
            }
        }

        return lista;
    }

    // Buscar venta
    @Override
    public Venta buscarPorId(Integer id) throws SQLException {

        String sql = "SELECT * FROM venta WHERE id = ?";

        try (Connection con = ConexionDB.getInstancia().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Venta(
                            rs.getInt("id"),
                            rs.getInt("idVideojuego"),
                            rs.getInt("idCliente"),
                            rs.getInt("cantidad"),
                            LocalDate.parse(rs.getString("fecha")),
                            rs.getDouble("total"));
                }
            }
        }

        return null;
    }

    // Insertar venta y calcular total automáticamente
    @Override
    public boolean insertar(Venta v) throws SQLException {

        if (v.getCantidad() <= 0)
            return false;

        try (Connection con = ConexionDB.getInstancia().conectar()) {

            con.setAutoCommit(false);

            try {
                // Obtener precio del videojuego
                double precio;

                String consultaPrecio = "SELECT precio FROM videojuego WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(consultaPrecio)) {
                    ps.setInt(1, v.getIdVideojuego());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        precio = rs.getDouble("precio");
                    }
                }

                // Calcular total
                double total = precio * v.getCantidad();

                // Descontar stock
                String stock = """
                        UPDATE videojuego SET stock = stock - ? WHERE id = ? AND stock >= ?
                        """;

                try (PreparedStatement ps = con.prepareStatement(stock)) {
                    ps.setInt(1, v.getCantidad());
                    ps.setInt(2, v.getIdVideojuego());
                    ps.setInt(3, v.getCantidad());

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                // Insertar venta
                String sql = """
                        INSERT INTO venta
                        (idVideojuego, idCliente, cantidad, fecha, total) VALUES (?, ?, ?, ?, ?)
                        """;

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, v.getIdVideojuego());
                    ps.setInt(2, v.getIdCliente());
                    ps.setInt(3, v.getCantidad());
                    ps.setString(4, v.getFecha().toString());
                    ps.setDouble(5, total);

                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Modificar venta y recalcular total
    @Override
    public boolean modificar(Venta v) throws SQLException {

        if (v.getCantidad() <= 0)
            return false;

        try (Connection con = ConexionDB.getInstancia().conectar()) {

            con.setAutoCommit(false);

            try {
                // Obtener venta anterior dentro de la transacción
                Venta anterior;

                String buscar = "SELECT * FROM venta WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(buscar)) {
                    ps.setInt(1, v.getId());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        anterior = new Venta(
                                rs.getInt("id"),
                                rs.getInt("idVideojuego"),
                                rs.getInt("idCliente"),
                                rs.getInt("cantidad"),
                                LocalDate.parse(rs.getString("fecha")),
                                rs.getDouble("total"));
                    }
                }

                // Devolver stock de la venta anterior
                String devolver = """
                        UPDATE videojuego SET stock = stock + ? WHERE id = ?
                        """;

                try (PreparedStatement ps = con.prepareStatement(devolver)) {
                    ps.setInt(1, anterior.getCantidad());
                    ps.setInt(2, anterior.getIdVideojuego());

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                // Obtener precio del nuevo videojuego
                double precio;

                String consultaPrecio = "SELECT precio FROM videojuego WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(consultaPrecio)) {
                    ps.setInt(1, v.getIdVideojuego());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        precio = rs.getDouble("precio");
                    }
                }

                // Calcular nuevo total
                double total = precio * v.getCantidad();

                // Descontar nuevo stock
                String descontar = """
                        UPDATE videojuego SET stock = stock - ? WHERE id = ? AND stock >= ?
                        """;

                try (PreparedStatement ps = con.prepareStatement(descontar)) {
                    ps.setInt(1, v.getCantidad());
                    ps.setInt(2, v.getIdVideojuego());
                    ps.setInt(3, v.getCantidad());

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                // Actualizar venta
                String sql = """
                        UPDATE venta SET idVideojuego = ?, idCliente = ?, cantidad = ?, fecha = ?, total = ?
                        WHERE id = ?
                        """;

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, v.getIdVideojuego());
                    ps.setInt(2, v.getIdCliente());
                    ps.setInt(3, v.getCantidad());
                    ps.setString(4, v.getFecha().toString());
                    ps.setDouble(5, total);
                    ps.setInt(6, v.getId());

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Eliminar venta y devolver stock
    @Override
    public boolean eliminar(Integer id) throws SQLException {

        try (Connection con = ConexionDB.getInstancia().conectar()) {

            con.setAutoCommit(false);

            try {
                Venta v;

                String buscar = "SELECT * FROM venta WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(buscar)) {
                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        v = new Venta(
                                rs.getInt("id"),
                                rs.getInt("idVideojuego"),
                                rs.getInt("idCliente"),
                                rs.getInt("cantidad"),
                                LocalDate.parse(rs.getString("fecha")),
                                rs.getDouble("total"));
                    }
                }

                // Devolver stock
                String stock = """
                        UPDATE videojuego SET stock = stock + ? WHERE id = ?
                        """;

                try (PreparedStatement ps = con.prepareStatement(stock)) {
                    ps.setInt(1, v.getCantidad());
                    ps.setInt(2, v.getIdVideojuego());
                    ps.executeUpdate();
                }

                // Eliminar venta
                try (PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM venta WHERE id = ?")) {
                    ps.setInt(1, id);
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }
}
