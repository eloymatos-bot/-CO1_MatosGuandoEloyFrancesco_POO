package vallegrande.edu.pe.valletech.view;

import vallegrande.edu.pe.valletech.controller.ProductoController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductoView extends JFrame {

    private JTextField txtId, txtNombre, txtCategoria, txtPrecio, txtStock, txtBuscar;
    private JButton btnGuardar, btnEliminar, btnLimpiar, btnBuscar;
    private JTable tabla;

    public ProductoView() {
        initUI();
        new ProductoController(this);
    }

    private void initUI() {
        setTitle("ValleTech - Gestión de Productos");
        setSize(750, 520);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // ── Panel formulario ────────────────────────────────
        JPanel pForm = new JPanel(new GridBagLayout());
        pForm.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(5); txtId.setEditable(false);
        txtNombre = new JTextField(15);
        txtCategoria = new JTextField(15);
        txtPrecio = new JTextField(10);
        txtStock = new JTextField(10);

        String[] labels = {"ID:", "Nombre:", "Categoría:", "Precio:", "Stock:"};
        JTextField[] fields = {txtId, txtNombre, txtCategoria, txtPrecio, txtStock};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; panel(pForm, gbc, new JLabel(labels[i]));
            gbc.gridx = 1; panel(pForm, gbc, fields[i]);
        }

        // ── Panel botones ───────────────────────────────────
        btnGuardar  = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar  = new JButton("Limpiar");

        JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        pBotones.add(btnGuardar);
        pBotones.add(btnEliminar);
        pBotones.add(btnLimpiar);

        // ── Panel búsqueda ──────────────────────────────────
        txtBuscar = new JTextField(20);
        btnBuscar = new JButton("Buscar");
        JPanel pBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        pBuscar.setBorder(BorderFactory.createTitledBorder("Buscar por Nombre"));
        pBuscar.add(txtBuscar);
        pBuscar.add(btnBuscar);

        // ── Tabla ───────────────────────────────────────────
        String[] columnas = {"ID", "Nombre", "Categoría", "Precio", "Stock"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(model);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de Productos"));

        // ── Panel izquierdo ─────────────────────────────────
        JPanel pLeft = new JPanel(new BorderLayout());
        pLeft.add(pForm, BorderLayout.CENTER);
        pLeft.add(pBotones, BorderLayout.SOUTH);

        // ── Panel derecho ───────────────────────────────────
        JPanel pRight = new JPanel(new BorderLayout());
        pRight.add(pBuscar, BorderLayout.NORTH);
        pRight.add(scroll, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, pLeft, pRight);
        split.setDividerLocation(230);
        split.setResizeWeight(0.3);

        add(split);
    }

    // Helpers
    private void panel(JPanel p, GridBagConstraints g, JComponent c) {
        p.add(c, g);
    }

    public JTextField getTxtId()        { return txtId; }
    public JTextField getTxtNombre()    { return txtNombre; }
    public JTextField getTxtCategoria() { return txtCategoria; }
    public JTextField getTxtPrecio()    { return txtPrecio; }
    public JTextField getTxtStock()     { return txtStock; }
    public JTextField getTxtBuscar()    { return txtBuscar; }
    public JButton getBtnGuardar()      { return btnGuardar; }
    public JButton getBtnEliminar()     { return btnEliminar; }
    public JButton getBtnLimpiar()      { return btnLimpiar; }
    public JButton getBtnBuscar()       { return btnBuscar; }
    public JTable getTabla()            { return tabla; }
}
