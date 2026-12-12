import java.sql.*;
import java.util.*;

public class UsuarioDAO {
    private Connection con = Conexion.get().getCon();

    private static final String CLAVE = "`Password`";

    // --- Consultas ---
    public boolean existe(String usuario) {
        String sql =
            "SELECT 1 " +
            "FROM usuarios " +
            "WHERE UserName = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }

    public boolean validar(String usuario, String clave) {
        String sql =
            "SELECT 1 " +
            "FROM usuarios " +
            "WHERE UserName = ? " +
            "  AND " + CLAVE + " = ? " +
            "  AND deleted_at IS NULL";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql =
            "SELECT Nombre, Apellido, Telefono, Email, UserName, " +
            CLAVE + " AS Clave " +
            "FROM usuarios " +
            "WHERE deleted_at IS NULL";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Usuario(
                    rs.getString("Nombre"),
                    rs.getString("Apellido"),
                    rs.getString("Telefono"),
                    rs.getString("Email"),
                    rs.getString("UserName"),
                    rs.getString("Clave")
                ));
            }
        } catch (SQLException e) { }
        return lista;
    }

    // --- Cambios ---
    public boolean insertar(Usuario u) {
        String sql =
            "INSERT INTO usuarios " +
            "    (Nombre, Apellido, Telefono, Email, UserName, " + CLAVE + ") " +
            "VALUES " +
            "    (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getTelefono());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getUsuario());
            ps.setString(6, u.getClave());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean actualizar(Usuario u) {
        String sql =
            "UPDATE usuarios " +
            "SET Nombre   = ?, " +
            "    Apellido = ?, " +
            "    Telefono = ?, " +
            "    Email    = ? " +
            "WHERE UserName = ? " +
            "  AND deleted_at IS NULL";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getTelefono());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getUsuario());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean eliminar(String usuario) {
        String sql =
            "UPDATE usuarios " +
            "SET deleted_at = NOW() " +
            "WHERE UserName = ? " +
            "  AND deleted_at IS NULL";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}