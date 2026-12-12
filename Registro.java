import javax.swing.*;
import java.awt.*;

public class Registro extends Ventana {
    private String[] etiquetas = {
        "Nombre de usuario",
        "Nombre",
        "Apellido",
        "Teléfono",
        "Correo electrónico",
        "Contraseña",
        "Confirmar contraseña"
    };
    private JTextField[] campos = new JTextField[7];
    private UsuarioDAO dao = new UsuarioDAO();
    private Runnable alTerminar;

    public Registro(Runnable alTerminar) {
        super("Registro", 460, 780);
        this.alTerminar = alTerminar;
        construir();
        setVisible(true);
    }

    private String texto(int i) {
        if (i >= 5) return new String(((JPasswordField) campos[i]).getPassword());
        return campos[i].getText().trim();
    }

    protected void construir() {
        // --- Diseno ---
        panel.add(titulo("Registro"), BorderLayout.NORTH);

        JPanel centro = columna();
        for (int i = 0; i < 7; i++) {
            campos[i] = i >= 5 ? new JPasswordField() : new JTextField();
            agregar(centro, etiquetas[i], campos[i]);
        }
        panel.add(centro, BorderLayout.CENTER);

        JButton registrar = boton("Entrar", CELESTE);
        JButton volver    = boton("Volver", Color.WHITE);
        panel.add(fila(registrar, volver), BorderLayout.SOUTH);

        // --- Registrar ---
        registrar.addActionListener(e -> {
            String faltan = "";
            for (int i = 0; i < 7; i++) {
                if (texto(i).isEmpty()) faltan += "\n  - " + etiquetas[i];
            }

            if (!faltan.isEmpty()) {
                mensaje("Debe llenar los siguientes campos:" + faltan);
            } else if (!texto(5).equals(texto(6))) {
                mensaje("Las contraseñas no coinciden");
            } else if (dao.existe(texto(0))) {
                mensaje("Ese nombre de usuario ya existe");
            } else {
                Usuario nuevo = new Usuario(
                    texto(1),
                    texto(2),
                    texto(3),
                    texto(4),
                    texto(0),
                    texto(5)
                );
                if (dao.insertar(nuevo)) {
                    exito("Usuario registrado");
                    dispose();
                    alTerminar.run();
                } else {
                    mensaje("No se pudo registrar el usuario");
                }
            }
        });

        // --- Volver ---
        volver.addActionListener(e -> {
            dispose();
            alTerminar.run();
        });
    }
}
