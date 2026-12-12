import java.sql.*;
import java.util.*;

public class ProductoDAO {
    private Connection con = Conexion.get().getCon();

    // --- Consultas ---
    public boolean existe(int id) {
        String sql =
            "SELECT 1 " +
            "FROM productos " +
            "WHERE idProducto = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos WHERE deleted_at IS NULL";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Producto(
                    rs.getInt("idProducto"),
                    rs.getString("NombreProducto"),
                    rs.getString("MarcaProducto"),
                    rs.getString("CategoriaProducto"),
                    rs.getBigDecimal("PrecioProducto"),
                    rs.getInt("StockProducto")
                ));
            }
        } catch (SQLException e) { }
        return lista;
    }

    // --- Cambios ---
    public boolean insertar(Producto p) {
        String sql =
            "INSERT INTO productos " +
            "    (idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto, created_at, updated_at) " +
            "SELECT COALESCE(MAX(idProducto), 0) + 1, ?, ?, ?, ?, ?, NOW(), NOW() " +
            "FROM productos";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setBigDecimal(4, p.getPrecio());
            ps.setInt(5, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean actualizar(Producto p) {
        String sql =
            "UPDATE productos " +
            "SET NombreProducto    = ?, " +
            "    MarcaProducto     = ?, " +
            "    CategoriaProducto = ?, " +
            "    PrecioProducto    = ?, " +
            "    StockProducto     = ?, " +
            "    updated_at        = NOW() " +
            "WHERE idProducto = ? " +
            "  AND deleted_at IS NULL";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setBigDecimal(4, p.getPrecio());
            ps.setInt(5, p.getStock());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean eliminar(int id) {
        String sql =
            "UPDATE productos " +
            "SET deleted_at = NOW() " +
            "WHERE idProducto = ? " +
            "  AND deleted_at IS NULL";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}