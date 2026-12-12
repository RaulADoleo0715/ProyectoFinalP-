import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class VentanaUsuarios extends Ventana {
    private UsuarioDAO dao = new UsuarioDAO();
    private List<Usuario> lista = new ArrayList<>();
    private String[] columnas = {
        "Nombre",
        "Apellido",
        "Teléfono",
        "Correo electrónico",
        "Usuario"
    };
    private DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable tabla = new JTable(modelo);
    private String[] etNuevo  = { "Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario", "Contraseña" };
    private String[] etEditar = { "Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario" };

    public VentanaUsuarios() {
        super("Clientes registrados", 820, 460);
        construir();
        cargar();
        setVisible(true);
    }

    private void cargar() {
        lista = dao.listar();
        modelo.setRowCount(0);
        for (Usuario u : lista) modelo.addRow(u.aFila());
    }

    protected void construir() {
        // --- Diseno ---
        panel.add(titulo("Clientes registrados"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(Color.WHITE);
        centro.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        centro.add(tabla(tabla));
        panel.add(centro, BorderLayout.CENTER);

        JButton nuevo      = boton("Nuevo", AZUL);
        JButton actualizar = boton("Actualizar", VERDE);
        JButton eliminar   = boton("Eliminar", ROJO);
        JButton volver     = boton("Volver", GRIS);
        panel.add(fila(nuevo, actualizar, eliminar, volver), BorderLayout.SOUTH);

        // --- Nuevo ---
        nuevo.addActionListener(e -> {
            String[] val = { "", "", "", "", "", "" };

            while (true) {
                String[] r = formulario("Nuevo usuario", etNuevo, val, -1);
                if (r == null) return;
                val = r;

                if (dao.existe(r[4])) { mensaje("Ese nombre de usuario ya existe"); continue; }

                boolean ok = dao.insertar(new Usuario(r[0], r[1], r[2], r[3], r[4], r[5]));
                if (!ok) mensaje("No se pudo registrar el usuario");
                cargar();
                return;
            }
        });

        // --- Actualizar ---
        actualizar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { mensaje("Seleccione un usuario"); return; }

            Usuario u = lista.get(f);
            String[] val = { u.getNombre(), u.getApellido(), u.getTelefono(), u.getCorreo(), u.getUsuario() };

            // El usuario es la clave: no se edita (indice 4 bloqueado)
            String[] r = formulario("Actualizar usuario", etEditar, val, 4);
            if (r == null) return;

            u.setNombre(r[0]);
            u.setApellido(r[1]);
            u.setTelefono(r[2]);
            u.setCorreo(r[3]);
            if (!dao.actualizar(u)) mensaje("No se pudo actualizar el usuario");
            cargar();
        });

        // --- Eliminar ---
        eliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { mensaje("Seleccione un usuario"); return; }

            if (confirmar("¿Eliminar usuario?")) {
                dao.eliminar(lista.get(f).getUsuario());
                cargar();
            }
        });

        // --- Volver ---
        volver.addActionListener(e -> {
            dispose();
            new Principal();
        });
    }
}
