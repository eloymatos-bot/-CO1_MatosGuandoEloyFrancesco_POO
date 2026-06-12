package vallegrande.edu.pe.valletech;

import vallegrande.edu.pe.valletech.view.LoginView;
import javax.swing.*;

public class main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
    }
}
