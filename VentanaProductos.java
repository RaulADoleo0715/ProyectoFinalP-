import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.List;

public class VentanaProductos extends Ventana {
    private ProductoDAO dao = new ProductoDAO();
    private List<Producto> lista = new ArrayList<>();
    private String[] columnas = {
        "ID",
        "Producto",
        "Marca",
        "Categoría",
        "Precio del producto",
        "Stock"
    };
    private DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable tabla = new JTable(modelo);
    private String[] et = { "Nombre", "Marca", "Categoría", "Precio", "Stock" };

    public VentanaProductos() {
        super("Productos en el almacén", 820, 460);
        construir();
        cargar();
        setVisible(true);
    }

    private void cargar() {
        lista = dao.listar();
        modelo.setRowCount(0);
        for (Producto p : lista) modelo.addRow(p.aFila());
    }

    private String validar(String[] r) {
        String[] campos = { "nombre", "marca", "categoría" };
        for (int i = 0; i < campos.length; i++) {
            if (r[i].length() > 140) return "El " + campos[i] + " no puede pasar de 140 caracteres";
        }
        try {
            BigDecimal precio = new BigDecimal(r[3]);
            if (precio.signum() < 0) return "El precio no puede ser negativo";
            if (precio.scale() > 2) return "El precio solo puede tener dos decimales";
        } catch (NumberFormatException ex) {
            return "El precio debe ser un número con dos decimales, por ejemplo 1500.50";
        }
        try {
            if (Integer.parseInt(r[4]) < 0) return "El stock no puede ser negativo";
        } catch (NumberFormatException ex) {
            return "El stock debe ser un número entero";
        }
        return null;
    }

    protected void construir() {
        // --- Diseno ---
        panel.add(titulo("Productos en el almacén"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(Color.WHITE);
        centro.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        centro.add(tabla(tabla));
        tabla.getColumnModel().getColumn(0).setMaxWidth(80);
        panel.add(centro, BorderLayout.CENTER);

        JButton nuevo      = boton("Nuevo", AZUL);
        JButton actualizar = boton("Actualizar", VERDE);
        JButton eliminar   = boton("Eliminar", ROJO);
        JButton volver     = boton("Volver", GRIS);
        panel.add(fila(nuevo, actualizar, eliminar, volver), BorderLayout.SOUTH);

        // --- Nuevo (el ID lo asigna el sistema) ---
        nuevo.addActionListener(e -> {
            String[] val = { "", "", "", "", "" };

            while (true) {
                String[] r = formulario("Nuevo producto", et, val, -1);
                if (r == null) return;
                val = r;

                String error = validar(r);
                if (error != null) { mensaje(error); continue; }

                boolean ok = dao.insertar(new Producto(
                    0,
                    r[0],
                    r[1],
                    r[2],
                    new BigDecimal(r[3]),
                    Integer.parseInt(r[4])
                ));
                if (!ok) mensaje("No se pudo registrar el producto");
                cargar();
                return;
            }
        });

        // --- Actualizar (boton o doble clic) ---
        actualizar.addActionListener(e -> editar(tabla.getSelectedRow()));
        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int f = tabla.rowAtPoint(e.getPoint());
                if (e.getClickCount() == 2 && f >= 0) editar(f);
            }
        });

        // --- Eliminar ---
        eliminar.addActionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f < 0) { mensaje("Seleccione un producto"); return; }

            if (confirmar("¿Eliminar producto?")) {
                dao.eliminar(lista.get(f).getId());
                cargar();
            }
        });

        // --- Volver ---
        volver.addActionListener(e -> {
            dispose();
            new Principal();
        });
    }

    private void editar(int f) {
        if (f < 0) { mensaje("Seleccione un producto"); return; }

        Producto p = lista.get(f);
        String[] val = {
            p.getNombre(),
            p.getMarca(),
            p.getCategoria(),
            p.getPrecio().toPlainString(),
            "" + p.getStock()
        };

        while (true) {
            String[] r = formulario("Actualizar producto", et, val, -1);
            if (r == null) return;
            val = r;

            String error = validar(r);
            if (error != null) { mensaje(error); continue; }

            boolean ok = dao.actualizar(new Producto(
                p.getId(),
                r[0],
                r[1],
                r[2],
                new BigDecimal(r[3]),
                Integer.parseInt(r[4])
            ));
            if (!ok) mensaje("No se pudo actualizar el producto");
            cargar();
            return;
        }
    }
}
