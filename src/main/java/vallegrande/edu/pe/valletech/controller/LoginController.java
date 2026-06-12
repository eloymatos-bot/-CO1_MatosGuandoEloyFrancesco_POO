package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.model.UsuarioDAO;
import vallegrande.edu.pe.valletech.model.Usuario;
import vallegrande.edu.pe.valletech.view.LoginView;
import vallegrande.edu.pe.valletech.view.DashboardView;
import javax.swing.*;

public class LoginController {

    private LoginView vista;
    private UsuarioDAO dao;

    public LoginController(LoginView vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();
        initListeners();
    }

    private void initListeners() {
        vista.getBtnIngresar().addActionListener(e -> autenticar());
        vista.getBtnCancelar().addActionListener(e -> System.exit(0));
    }

    private void autenticar() {
        String username = vista.getTxtUsuario().getText().trim();
        String password = new String(vista.getTxtPassword().getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario usuario = dao.login(username, password);

        if (usuario != null) {
            JOptionPane.showMessageDialog(vista, "Bienvenido, " + usuario.getNombre() + "!", "Acceso correcto", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
            new DashboardView(usuario).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos.", "Acceso denegado", JOptionPane.ERROR_MESSAGE);
            vista.getTxtPassword().setText("");
        }
    }
}
