import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public abstract class Ventana extends JFrame {
    // --- Colores ---
    protected static final Color AZUL     = new Color(0x1A00B3);
    protected static final Color CELESTE  = new Color(0x38B6FF);
    protected static final Color VERDE    = new Color(0x7ED957);
    protected static final Color ROJO     = new Color(0xFF5757);
    protected static final Color GRIS     = new Color(0xA6A6A6);
    protected static final Color CABECERA = new Color(0x156082);
    protected static final Color LINEA    = new Color(0x7FD0F0);

    // --- Fuentes ---
    protected static final Font TITULO   = new Font("Times New Roman", Font.BOLD | Font.ITALIC, 34);
    protected static final Font ETIQUETA = new Font("Times New Roman", Font.BOLD | Font.ITALIC, 19);
    protected static final Font BOTON    = new Font("SansSerif", Font.BOLD, 16);
    protected static final Font CAMPO    = new Font("SansSerif", Font.PLAIN, 16);

    // Cuadrantes
    protected JPanel panel = new JPanel(new BorderLayout(0, 10));

    public Ventana(String titulo, int ancho, int alto) {
        super(titulo);
        setSize(ancho, alto);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        panel.setBackground(Color.WHITE);
        setContentPane(panel);
    }

    protected abstract void construir();

    // --- Componentes ---
    protected JLabel titulo(String texto) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER);
        l.setFont(TITULO);
        l.setForeground(AZUL);
        l.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        return l;
    }

    protected JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER);
        l.setFont(ETIQUETA);
        return l;
    }

    // Blanco = borde negro fino y Azul oscuro = texto blanco
    protected JButton boton(String texto, Color fondo) {
        JButton b = new JButton(texto);
        b.setFont(BOTON);
        b.setBackground(fondo);
        b.setForeground(fondo == AZUL ? Color.WHITE : Color.BLACK);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(fondo == Color.WHITE ? new LineBorder(Color.BLACK, 1) : BorderFactory.createEmptyBorder());
        b.setPreferredSize(new Dimension(160, 42));
        return b;
    }

    // Fila de botones centrados
    protected JPanel fila(JButton... botones) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        p.setBackground(Color.WHITE);
        for (JButton b : botones) p.add(b);
        return p;
    }

    // Columna para formularios
    protected JPanel columna() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        return p;
    }

    protected void agregar(JPanel destino, String etiqueta, JTextField campo) {
        JLabel l = etiqueta(etiqueta);
        l.setAlignmentX(CENTER_ALIGNMENT);
        campo.setFont(CAMPO);
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.BLACK, 2),
            BorderFactory.createEmptyBorder(0, 6, 0, 6)
        ));
        campo.setAlignmentX(CENTER_ALIGNMENT);
        campo.setPreferredSize(new Dimension(300, 38));
        campo.setMaximumSize(new Dimension(Short.MAX_VALUE, 38));
        destino.add(l);
        destino.add(Box.createVerticalStrut(4));
        destino.add(campo);
        destino.add(Box.createVerticalStrut(14));
    }

    // Tabla
    protected JScrollPane tabla(JTable t) {
        t.setRowHeight(26);
        t.setFont(CAMPO.deriveFont(14f));
        t.setGridColor(LINEA);
        t.setShowGrid(true);
        t.setFillsViewportHeight(true);
        t.setBackground(Color.WHITE);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.getTableHeader().setBackground(CABECERA);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setFont(new Font("Times New Roman", Font.BOLD, 15));
        JScrollPane scroll = new JScrollPane(t);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    // --- Alertas ---
    protected void mensaje(String m) {
        dialogo(this, "Error", m, 0);
    }

    protected void mensaje(Window dueno, String m) {
        dialogo(dueno, "Error", m, 0);
    }

    protected void exito(String m) {
        dialogo(this, "Listo", m, 1);
    }

    protected boolean confirmar(String m) {
        return dialogo(this, "Confirmar", m, 2);
    }

    private JButton btnDialogo(String texto) {
        JButton b = new JButton(texto) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                java.awt.geom.RoundRectangle2D.Double forma =
                    new java.awt.geom.RoundRectangle2D.Double(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
                g2.setColor(Color.WHITE);
                g2.fill(forma);
                g2.setColor(new Color(0, 120, 215));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(forma);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setMargin(new Insets(2, 6, 2, 6));
        int anchoTexto = b.getFontMetrics(b.getFont()).stringWidth(texto);
        b.setPreferredSize(new Dimension(Math.max(80, anchoTexto + 30), 28));
        return b;
    }

    private JComponent crearIcono(int tipo) {
        Color[] colores = {
            new Color(230, 85, 20),
            new Color(40, 167, 69),
            new Color(61, 130, 255),
            new Color(61, 130, 255)
        };
        JComponent icono = new JComponent() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.scale(0.7, 0.7);
                g2.setColor(colores[tipo]);
                g2.fillOval(0, 0, 40, 40);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                if (tipo == 0) {
                    g2.drawLine(13, 13, 27, 27);
                    g2.drawLine(27, 13, 13, 27);
                } else if (tipo == 1) {
                    g2.drawLine(11, 21, 18, 28);
                    g2.drawLine(18, 28, 30, 13);
                } else {
                    g2.setFont(new Font("SansSerif", Font.BOLD, 26));
                    g2.drawString(tipo == 2 ? "?" : "i", tipo == 2 ? 14 : 17, 30);
                }
            }
        };
        icono.setPreferredSize(new Dimension(28, 28));
        return icono;
    }

    private boolean dialogo(Window dueno, String titulo, String m, int tipo) {
        JDialog d = new JDialog(dueno, titulo, Dialog.ModalityType.APPLICATION_MODAL);
        boolean[] ok = { false };

        // --- Texto ---
        JLabel l = new JLabel("<html><div style='width:190px'>" + m.replace("\n", "<br>") + "</div></html>");
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.setBackground(Color.WHITE);
        arriba.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        arriba.add(crearIcono(tipo), BorderLayout.WEST);
        arriba.add(l, BorderLayout.CENTER);

        // --- Botones ---
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        abajo.setBackground(new Color(240, 240, 240));

        JButton si = btnDialogo(tipo == 2 ? "Si" : "Aceptar");
        si.addActionListener(e -> { ok[0] = true; d.dispose(); });
        abajo.add(si);

        if (tipo == 2) {
            JButton no = btnDialogo("No");
            no.addActionListener(e -> d.dispose());
            abajo.add(no);
        }

        d.add(arriba, BorderLayout.CENTER);
        d.add(abajo, BorderLayout.SOUTH);
        d.getRootPane().setDefaultButton(si);
        d.pack();
        d.setResizable(false);
        d.setLocationRelativeTo(dueno);
        d.setVisible(true);
        return ok[0];
    }

    // --- Formulario ---
    protected String[] formulario(String titulo, String[] etiquetas, String[] valores, int bloqueado) {
        JDialog d = new JDialog(this, titulo, true);
        String[][] resultado = { null };
        JTextField[] c = new JTextField[etiquetas.length];

        JPanel campos = new JPanel(new GridLayout(etiquetas.length, 2, 8, 6));
        campos.setBackground(Color.WHITE);
        campos.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
        for (int i = 0; i < etiquetas.length; i++) {
            JLabel l = new JLabel(etiquetas[i]);
            l.setFont(new Font("SansSerif", Font.BOLD, 12));
            c[i] = etiquetas[i].startsWith("Contrase")
                ? new JPasswordField(valores[i], 14)
                : new JTextField(valores[i], 14);
            c[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150)),
                BorderFactory.createEmptyBorder(2, 4, 2, 4)
            ));
            c[i].setEditable(i != bloqueado);
            campos.add(l);
            campos.add(c[i]);
        }

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.setBackground(Color.WHITE);
        arriba.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        arriba.add(crearIcono(3), BorderLayout.WEST);
        arriba.add(campos, BorderLayout.CENTER);

        // --- Botones ---
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        abajo.setBackground(new Color(240, 240, 240));

        JButton aceptar  = btnDialogo("Aceptar");
        JButton cancelar = btnDialogo("Cancelar");
        abajo.add(aceptar);
        abajo.add(cancelar);

        aceptar.addActionListener(e -> {
            String[] r = new String[c.length];
            String faltan = "";
            for (int i = 0; i < c.length; i++) {
                r[i] = c[i].getText().trim();
                if (r[i].isEmpty()) faltan += "\n  - " + etiquetas[i];
            }
            if (!faltan.isEmpty()) {
                mensaje(d, "Debe llenar los siguientes campos:" + faltan);
                return;
            }
            resultado[0] = r;
            d.dispose();
        });
        cancelar.addActionListener(e -> d.dispose());

        d.add(arriba, BorderLayout.CENTER);
        d.add(abajo, BorderLayout.SOUTH);
        d.getRootPane().setDefaultButton(aceptar);
        d.pack();
        d.setResizable(false);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
        return resultado[0];
    }
}
