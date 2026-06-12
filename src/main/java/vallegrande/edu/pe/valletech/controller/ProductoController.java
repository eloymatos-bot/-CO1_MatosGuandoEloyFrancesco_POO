package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.model.ProductoDAO;
import vallegrande.edu.pe.valletech.model.Producto;
import vallegrande.edu.pe.valletech.view.ProductoView;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProductoController {

    private ProductoView vista;
    private ProductoDAO dao;

    public ProductoController(ProductoView vista) {
        this.vista = vista;
        this.dao = new ProductoDAO();
        initListeners();
        cargarTabla(dao.listarTodos());
    }

    private void initListeners() {
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> limpiar());
        vista.getBtnBuscar().addActionListener(e -> buscar());

        vista.getTabla().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarSeleccion();
        });
    }

    private void guardar() {
        try {
            String nombre = vista.getTxtNombre().getText().trim();
            String categoria = vista.getTxtCategoria().getText().trim();
            String precioStr = vista.getTxtPrecio().getText().trim();
            String stockStr = vista.getTxtStock().getText().trim();

            if (nombre.isEmpty() || categoria.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Complete todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double precio = Double.parseDouble(precioStr);
            int stock = Integer.parseInt(stockStr);
            String idStr = vista.getTxtId().getText().trim();

            Producto p = new Producto(0, nombre, categoria, precio, stock);

            if (idStr.isEmpty()) {
                if (dao.insertar(p)) {
                    JOptionPane.showMessageDialog(vista, "Producto registrado correctamente.");
                }
            } else {
                p.setId(Integer.parseInt(idStr));
                if (dao.actualizar(p)) {
                    JOptionPane.showMessageDialog(vista, "Producto actualizado correctamente.");
                }
            }
            limpiar();
            cargarTabla(dao.listarTodos());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Precio y Stock deben ser numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        String idStr = vista.getTxtId().getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto de la tabla.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.eliminar(Integer.parseInt(idStr))) {
                JOptionPane.showMessageDialog(vista, "Producto eliminado.");
                limpiar();
                cargarTabla(dao.listarTodos());
            }
        }
    }

    private void buscar() {
        String texto = vista.getTxtBuscar().getText().trim();
        List<Producto> lista = texto.isEmpty() ? dao.listarTodos() : dao.buscarPorNombre(texto);
        cargarTabla(lista);
    }

    private void cargarSeleccion() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila < 0) return;
        DefaultTableModel model = (DefaultTableModel) vista.getTabla().getModel();
        vista.getTxtId().setText(model.getValueAt(fila, 0).toString());
        vista.getTxtNombre().setText(model.getValueAt(fila, 1).toString());
        vista.getTxtCategoria().setText(model.getValueAt(fila, 2).toString());
        vista.getTxtPrecio().setText(model.getValueAt(fila, 3).toString());
        vista.getTxtStock().setText(model.getValueAt(fila, 4).toString());
    }

    private void limpiar() {
        vista.getTxtId().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtCategoria().setText("");
        vista.getTxtPrecio().setText("");
        vista.getTxtStock().setText("");
        vista.getTxtBuscar().setText("");
        vista.getTabla().clearSelection();
    }

    private void cargarTabla(List<Producto> lista) {
        DefaultTableModel model = (DefaultTableModel) vista.getTabla().getModel();
        model.setRowCount(0);
        for (Producto p : lista) {
            model.addRow(new Object[]{p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock()});
        }
    }
}
