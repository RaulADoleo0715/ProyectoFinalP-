import javax.swing.*;
import java.awt.*;

public class Login extends Ventana {
    private JTextField txtUsuario = new JTextField();
    private JPasswordField txtClave = new JPasswordField();
    private UsuarioDAO dao = new UsuarioDAO();

    public Login() {
        super("Inicio de sesión", 460, 580);
        construir();
        setVisible(true);
    }

    protected void construir() {
        // --- Diseno ---
        panel.add(titulo("Inicio de sesión"), BorderLayout.NORTH);

        JPanel centro = columna();
        agregar(centro, "Nombre de usuario", txtUsuario);
        agregar(centro, "Contraseña", txtClave);
        panel.add(centro, BorderLayout.CENTER);

        JButton entrar      = boton("Iniciar sesión", CELESTE);
        JButton registrarse = boton("Registrarse", Color.WHITE);

        JPanel sur = new JPanel(new GridLayout(2, 1));
        sur.setBackground(Color.WHITE);
        sur.add(fila(entrar));
        sur.add(fila(registrarse));
        panel.add(sur, BorderLayout.SOUTH);

        // --- Entrar ---
        entrar.addActionListener(e -> {
            String u = txtUsuario.getText().trim();
            String c = new String(txtClave.getPassword());

            if (u.isEmpty() || c.isEmpty()) {
                mensaje("Debe ingresar su usuario y contraseña, si no está registrado debe registrarse");
            } else if (dao.validar(u, c)) {
                dispose();
                new Principal();
            } else {
                mensaje("Usuario o contraseña incorrectos");
            }
        });

        // --- Registrarse ---
        registrarse.addActionListener(e -> {
            dispose();
            new Registro(() -> new Login());
        });
    }
}
