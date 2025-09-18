package vista;

import controlador.ClientesController;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;


public class ClientesFrame extends JInternalFrame {
    private ClientesController controller;
    private JTextField txtId, txtNombre, txtApellido, txtDireccion, txtGenero, txtEdad, txtCelular, txtEmail;
    private JButton btnGuardar, btnModificar, btnEliminar, btnListar;
    private JTable tableClientes;
    private DefaultTableModel tableModel;

    public ClientesFrame(ClientesController controller) {
        super("Gestión de Clientes", true, true, true, true);
        this.controller = controller;
        setSize(700, 500);
        setLayout(new BorderLayout());


    // Panel superior para formulario con GridBagLayout
    JPanel panelForm = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;

    txtId = new JTextField(10);
    txtNombre = new JTextField(10);
    txtApellido = new JTextField(10);
    txtDireccion = new JTextField(10);
    txtGenero = new JTextField(10);
    txtEdad = new JTextField(10);
    txtCelular = new JTextField(10);
    txtEmail = new JTextField(10);

    // Primera columna
    gbc.gridx = 0; gbc.gridy = 0; panelForm.add(new JLabel("ID:"), gbc);
    gbc.gridx = 1; gbc.gridy = 0; panelForm.add(txtId, gbc);

    gbc.gridx = 0; gbc.gridy = 1; panelForm.add(new JLabel("Nombre:"), gbc);
    gbc.gridx = 1; gbc.gridy = 1; panelForm.add(txtNombre, gbc);

    gbc.gridx = 0; gbc.gridy = 2; panelForm.add(new JLabel("Apellido:"), gbc);
    gbc.gridx = 1; gbc.gridy = 2; panelForm.add(txtApellido, gbc);

    gbc.gridx = 0; gbc.gridy = 3; panelForm.add(new JLabel("Dirección:"), gbc);
    gbc.gridx = 1; gbc.gridy = 3; panelForm.add(txtDireccion, gbc);

    gbc.gridx = 0; gbc.gridy = 4; panelForm.add(new JLabel("Género:"), gbc);
    gbc.gridx = 1; gbc.gridy = 4; panelForm.add(txtGenero, gbc);

    gbc.gridx = 2; gbc.gridy = 0; panelForm.add(new JLabel("Edad:"), gbc);
    gbc.gridx = 3; gbc.gridy = 0; panelForm.add(txtEdad, gbc);

    gbc.gridx = 2; gbc.gridy = 1; panelForm.add(new JLabel("Celular:"), gbc);
    gbc.gridx = 3; gbc.gridy = 1; panelForm.add(txtCelular, gbc);

    gbc.gridx = 2; gbc.gridy = 2; panelForm.add(new JLabel("Email:"), gbc);
    gbc.gridx = 3; gbc.gridy = 2; panelForm.add(txtEmail, gbc);

    add(panelForm, BorderLayout.NORTH);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        btnGuardar = new JButton("Agregar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnListar = new JButton("Listar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);
        add(panelBotones, BorderLayout.CENTER);

        // Tabla de clientes
        String[] columnas = {"ID", "Nombre", "Apellido", "Dirección", "Género", "Edad", "Celular", "Email"};
        tableModel = new DefaultTableModel(columnas, 0);
        tableClientes = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableClientes);
        add(scrollPane, BorderLayout.SOUTH);

        // Acciones de botones
        btnGuardar.addActionListener(e -> {
            try {
                controller.agregarCliente(
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtDireccion.getText(),
                    txtGenero.getText(),
                    Integer.parseInt(txtEdad.getText()),
                    txtCelular.getText(),
                    txtEmail.getText()
                );
                JOptionPane.showMessageDialog(null, "Cliente guardado");
                limpiarCampos();
                listarClientes();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        btnModificar.addActionListener(e -> {
            try {
                controller.modificarCliente(
                    Integer.parseInt(txtId.getText()),
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtDireccion.getText(),
                    txtGenero.getText(),
                    Integer.parseInt(txtEdad.getText()),
                    txtCelular.getText(),
                    txtEmail.getText()
                );
                JOptionPane.showMessageDialog(null, "Cliente modificado");
                limpiarCampos();
                listarClientes();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                controller.eliminarCliente(id);
                JOptionPane.showMessageDialog(null, "Cliente eliminado");
                limpiarCampos();
                listarClientes();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        btnListar.addActionListener(e -> listarClientes());

        // Selección de fila en la tabla para editar
        tableClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tableClientes.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tableModel.getValueAt(fila, 0).toString());
                    txtNombre.setText(tableModel.getValueAt(fila, 1).toString());
                    txtApellido.setText(tableModel.getValueAt(fila, 2).toString());
                    txtDireccion.setText(tableModel.getValueAt(fila, 3).toString());
                    txtGenero.setText(tableModel.getValueAt(fila, 4).toString());
                    txtEdad.setText(tableModel.getValueAt(fila, 5).toString());
                    txtCelular.setText(tableModel.getValueAt(fila, 6).toString());
                    txtEmail.setText(tableModel.getValueAt(fila, 7).toString());
                }
            }
        });

        listarClientes();
    }

    private void listarClientes() {
        try {
            List<Cliente> lista = controller.obtenerClientes();
            tableModel.setRowCount(0);
            for (Cliente c : lista) {
                tableModel.addRow(new Object[]{
                    c.getId(), c.getNombre(), c.getApellido(), c.getDireccion(),
                    c.getGenero(), c.getEdad(), c.getCelular(), c.getEmail()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtDireccion.setText("");
        txtGenero.setText("");
        txtEdad.setText("");
        txtCelular.setText("");
        txtEmail.setText("");
    }
}
