package vallegrande.edu.pe.valletech.view;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import vallegrande.edu.pe.valletech.model.ConexionDB;

import javax.swing.*;
import java.awt.*;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteView extends JFrame {

    public ReporteView() {
        initUI();
    }

    private void initUI() {
        setTitle("ValleTech - Reportes");
        setSize(400, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Reportes de Productos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(titulo, gbc);

        JButton btnVer = new JButton("Ver Reporte");
        btnVer.setPreferredSize(new Dimension(200, 40));
        gbc.gridy = 1;
        panel.add(btnVer, gbc);

        JButton btnExportarPDF = new JButton("Exportar a PDF");
        btnExportarPDF.setPreferredSize(new Dimension(200, 40));
        gbc.gridy = 2;
        panel.add(btnExportarPDF, gbc);

        btnVer.addActionListener(e -> verReporte());
        btnExportarPDF.addActionListener(e -> exportarPDF());

        add(panel);
    }

    private JasperPrint generarReporte() {
        try {
            Connection con = ConexionDB.getConexion();
            InputStream stream = getClass().getResourceAsStream(
                    "/vallegrande/edu/pe/valletech/report/products.jrxml"
            );
            JasperReport jasperReport = JasperCompileManager.compileReport(stream);
            Map<String, Object> params = new HashMap<>();
            return JasperFillManager.fillReport(jasperReport, params, con);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al generar reporte: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void verReporte() {
        JasperPrint print = generarReporte();
        if (print != null) {
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setVisible(true);
        }
    }

    private void exportarPDF() {
        JasperPrint print = generarReporte();
        if (print == null) return;

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("reporte_productos.pdf"));
        int resultado = chooser.showSaveDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            try {
                String ruta = chooser.getSelectedFile().getAbsolutePath();
                if (!ruta.endsWith(".pdf")) ruta += ".pdf";
                JasperExportManager.exportReportToPdfFile(print, ruta);
                JOptionPane.showMessageDialog(this, "PDF exportado correctamente:\n" + ruta);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al exportar: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
