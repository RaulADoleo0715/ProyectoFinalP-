import java.sql.*;
import javax.swing.JOptionPane;

public class Conexion {
    private static Conexion instancia;
    private Connection con;

    private static final String JDBC_URL = "jdbc:mysql://mysql-2773bfae-mysql-p1.g.aivencloud.com:12384/almacenitlafinal?sslMode=REQUIRED&serverTimezone=UTC";
    private static final String USERNAME = "estudiantes";
    private static final String PASSWORD = "ITLA_P1!r8K4xN7mQ2vL9";

    private Conexion() {
        try {
            con = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexion: " + e.getMessage());
        }
    }

    public static Conexion get() {
        if (instancia == null) instancia = new Conexion();
        return instancia;
    }

    public Connection getCon() {
        return con;
    }
}
