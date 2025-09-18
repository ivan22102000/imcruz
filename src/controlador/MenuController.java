
package controlador;

import vista.MenuPrincipal;
import vista.UsuariosFrame;
import vista.AutomovilesFrame;
import javax.swing.*;

public class MenuController {
    private MenuPrincipal vista;

    public MenuController(MenuPrincipal vista) {
        this.vista = vista;
        initController();
    }

    private void initController() {
        vista.menuSalir.addActionListener(e -> salir());
        vista.menuUsuarios.addActionListener(e -> abrirUsuarios());
        vista.menuAutomoviles.addActionListener(e -> abrirAutomoviles());
    }

    private void salir() {
        int respuesta = JOptionPane.showConfirmDialog(vista,
                "¿Seguro que deseas salir?", "Salir",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    
    private void abrirUsuarios() {
        UsuariosFrame usuarios = new UsuariosFrame();
        new UsuariosController(usuarios); // conecta controlador
        MenuPrincipal.escritorio.add(usuarios);
        usuarios.setVisible(true);
    }
    
    private void abrirAutomoviles() {
        AutomovilesFrame automoviles = new AutomovilesFrame();
        new AutomovilesController(automoviles); // conecta controlador
        MenuPrincipal.escritorio.add(automoviles);
        automoviles.setVisible(true);
        
        // Centrar la ventana en el escritorio
        try {
            automoviles.setSelected(true);
        } catch (java.beans.PropertyVetoException ex) {
            // No hacer nada si no se puede seleccionar
        }
    }
}
