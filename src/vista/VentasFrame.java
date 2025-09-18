package vista;

import controlador.VentasController;
import modelo.Venta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class VentasFrame extends JInternalFrame {
    private VentasController controller;
    private JTextField txtId, txtIdCliente, txtIdAutomovil, txtFecha, txtMonto, txtMetodoPago;
    private JButton btnGuardar, btnListar, btnModificar, btnEliminar;
    private JTable tablaVentas;
    private DefaultTableModel modeloTabla;

    public VentasFrame(VentasController controller) {
        super("Gestión de Ventas", true, true, true, true);
        this.controller = controller;
        setSize(500, 500);
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(100, 20, 200, 25);
        add(txtId);

        JLabel lblIdCliente = new JLabel("ID Cliente:");
        lblIdCliente.setBounds(20, 60, 80, 25);
        add(lblIdCliente);

        txtIdCliente = new JTextField();
        txtIdCliente.setBounds(100, 60, 200, 25);
        add(txtIdCliente);

        JLabel lblIdAutomovil = new JLabel("ID Automóvil:");
        lblIdAutomovil.setBounds(20, 100, 80, 25);
        add(lblIdAutomovil);

        txtIdAutomovil = new JTextField();
        txtIdAutomovil.setBounds(100, 100, 200, 25);
        add(txtIdAutomovil);

        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(20, 140, 80, 25);
        add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(100, 140, 200, 25);
        add(txtFecha);

        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setBounds(20, 180, 80, 25);
        add(lblMonto);

        txtMonto = new JTextField();
        txtMonto.setBounds(100, 180, 200, 25);
        add(txtMonto);

        JLabel lblMetodoPago = new JLabel("Método Pago:");
        lblMetodoPago.setBounds(20, 220, 100, 25);
        add(lblMetodoPago);

        txtMetodoPago = new JTextField();
        txtMetodoPago.setBounds(120, 220, 180, 25);
        add(txtMetodoPago);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(320, 20, 120, 30);
        add(btnGuardar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(320, 60, 120, 30);
        add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(320, 100, 120, 30);
        add(btnEliminar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(20, 260, 420, 30);
        add(btnListar);

        String[] columnas = {"ID", "Cliente", "Automóvil", "Fecha", "Monto", "Método Pago"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaVentas = new JTable(modeloTabla);
    JScrollPane scrollTabla = new JScrollPane(tablaVentas);
    scrollTabla.setBounds(20, 300, 600, 200); // Más ancho y alto
    add(scrollTabla);

    // Ajustar el ancho de las columnas para mostrar los datos completos
    tablaVentas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    tablaVentas.getColumnModel().getColumn(0).setPreferredWidth(40);   // ID
    tablaVentas.getColumnModel().getColumn(1).setPreferredWidth(160);  // Cliente
    tablaVentas.getColumnModel().getColumn(2).setPreferredWidth(160);  // Automóvil
    tablaVentas.getColumnModel().getColumn(3).setPreferredWidth(100);  // Fecha
    tablaVentas.getColumnModel().getColumn(4).setPreferredWidth(100);  // Monto
    tablaVentas.getColumnModel().getColumn(5).setPreferredWidth(100);  // Método Pago

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.agregarVenta(
                        Integer.parseInt(txtIdCliente.getText()),
                        Long.parseLong(txtIdAutomovil.getText()),
                        txtFecha.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtMetodoPago.getText()
                    );
                    JOptionPane.showMessageDialog(null, "Venta guardada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<java.util.Map<String, Object>> lista = controller.obtenerVentas();
                    modeloTabla.setRowCount(0); // Limpiar tabla
                    for (java.util.Map<String, Object> v : lista) {
                        Object[] fila = {
                            v.get("id"),
                            v.get("cliente_nombre") + " " + v.get("cliente_apellido"),
                            v.get("automovil_marca") + " " + v.get("automovil_modelo"),
                            v.get("fecha"),
                            v.get("monto"),
                            v.get("metodo_pago")
                        };
                        modeloTabla.addRow(fila);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.modificarVenta(
                        Integer.parseInt(txtId.getText()),
                        Integer.parseInt(txtIdCliente.getText()),
                        Long.parseLong(txtIdAutomovil.getText()),
                        txtFecha.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtMetodoPago.getText()
                    );
                    JOptionPane.showMessageDialog(null, "Venta modificada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    controller.eliminarVenta(id);
                    JOptionPane.showMessageDialog(null, "Venta eliminada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
    }
}
