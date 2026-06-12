package vallegrande.edu.pe.valletech.view;

import vallegrande.edu.pe.valletech.model.Usuario;
import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    private Usuario usuarioActual;

    public DashboardView(Usuario usuario) {
        this.usuarioActual = usuario;
        initUI();
    }

    private void initUI() {
        setTitle("ValleTech - Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel bienvenida = new JLabel("Bienvenido, " + usuarioActual.getNombre(), SwingConstants.CENTER);
        bienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(bienvenida, gbc);

        JButton btnProductos = new JButton("Gestión de Productos");
        btnProductos.setPreferredSize(new Dimension(220, 40));
        gbc.gridy = 1;
        panel.add(btnProductos, gbc);

        JButton btnReportes = new JButton("Reportes");
        btnReportes.setPreferredSize(new Dimension(220, 40));
        gbc.gridy = 2;
        panel.add(btnReportes, gbc);

        JButton btnSalir = new JButton("Cerrar Sesión");
        btnSalir.setPreferredSize(new Dimension(220, 40));
        gbc.gridy = 3;
        panel.add(btnSalir, gbc);

        // Listeners
        btnProductos.addActionListener(e -> {
            new ProductoView().setVisible(true);
        });

        btnReportes.addActionListener(e -> {
            new ReporteView().setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });

        add(panel);
    }
}
