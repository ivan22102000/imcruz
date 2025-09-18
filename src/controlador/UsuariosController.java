package controlador;

import modelo.Usuario;
import modelo.UsuarioDAO;
import vista.UsuariosFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class UsuariosController {
    private UsuariosFrame vista;
    private UsuarioDAO dao;

    public UsuariosController(UsuariosFrame vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();
        initController();
    }

    private void initController() {
        vista.btnAgregar.addActionListener(e -> agregarUsuario());
        vista.btnListar.addActionListener(e -> listarUsuarios());
        vista.btnEliminar.addActionListener(e -> eliminarUsuario());
        listarUsuarios(); // mostrar al inicio
    }

    private void agregarUsuario() {
        String usuario = vista.txtUsuario.getText();
        String clave = new String(vista.txtClave.getPassword());

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos");
            return;
        }

        Usuario u = new Usuario(usuario, clave);
        if (dao.agregar(u)) {
            JOptionPane.showMessageDialog(vista, "Usuario agregado correctamente");
            listarUsuarios();
        } else {
            JOptionPane.showMessageDialog(vista, "Error al agregar usuario");
        }
    }

    private void listarUsuarios() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Usuario", "Clave"}, 0);
        List<Usuario> lista = dao.listar();

        for (Usuario u : lista) {
            model.addRow(new Object[]{u.getId(), u.getUsuario(), u.getClave()});
        }

        vista.tablaUsuarios.setModel(model);
    }

    private void eliminarUsuario() {
        int fila = vista.tablaUsuarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un usuario de la tabla");
            return;
        }

        int id = (int) vista.tablaUsuarios.getValueAt(fila, 0);

        if (dao.eliminar(id)) {
            JOptionPane.showMessageDialog(vista, "Usuario eliminado");
            listarUsuarios();
        } else {
            JOptionPane.showMessageDialog(vista, "Error al eliminar");
        }
    }
}
