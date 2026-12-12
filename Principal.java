import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Principal extends Ventana {

    public Principal() {
        super("Principal", 520, 380);
        construir();
        setVisible(true);
    }

    // Boton cuadrado con icono
    private JPanel opcion(String texto, String icono, Runnable destino) {
        JButton b = new JButton(new ImageIcon(icono));
        b.setBackground(Color.WHITE);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(new LineBorder(AZUL, 12, true));
        b.addActionListener(e -> {
            dispose();
            destino.run();
        });

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.add(b, BorderLayout.CENTER);
        p.add(etiqueta(texto), BorderLayout.SOUTH);
        return p;
    }

    protected void construir() {
        // --- Diseno ---
        panel.add(titulo("¿Qué desea administrar?"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 40, 0));
        centro.setBackground(Color.WHITE);
        centro.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        centro.add(opcion("Usuarios", "img/usuarios.png", () -> new VentanaUsuarios()));
        centro.add(opcion("Productos", "img/productos.png", () -> new VentanaProductos()));
        panel.add(centro, BorderLayout.CENTER);

        JButton regresar = boton("Regresar", CELESTE);
        panel.add(fila(regresar), BorderLayout.SOUTH);

        // --- Regresar (cerrar sesion) ---
        regresar.addActionListener(e -> {
            dispose();
            new Login();
        });
    }
}
