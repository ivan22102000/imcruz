package controlador;

import modelo.UsuarioDAO;
import vista.Login;
import vista.MenuPrincipal;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;

public class LoginController {
    private Login vista;
    private UsuarioDAO dao;

    public LoginController(Login vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();
        initController();
    }

    private void initController() {
        vista.btnIngresar.addActionListener(e -> validar());
    }

    private void validar() {
        String usuario = vista.txtUsuario.getText().trim();
        String clave = new String(vista.txtClave.getPassword());

        // Validar campos vacíos
        if (usuario.isEmpty() || clave.isEmpty()) {
            mostrarMensajeError("Por favor complete todos los campos", "Campos requeridos");
            return;
        }

        if (dao.validarUsuario(usuario, clave)) {
            // Mostrar mensaje de bienvenida profesional
            mostrarMensajeBienvenida(usuario);
            
            // Abrir Menú Principal con animación
            SwingUtilities.invokeLater(() -> {
                vista.dispose(); // Cierra la ventana de login
                MenuPrincipal menu = new MenuPrincipal();
                menu.setVisible(true);
            });

        } else {
            mostrarMensajeError("Credenciales incorrectas. Verifique su usuario y contraseña.", "Error de autenticación");
            // Limpiar campos
            vista.txtClave.setText("");
            vista.txtUsuario.requestFocus();
        }
    }
    
    private void mostrarMensajeBienvenida(String usuario) {
        // Crear diálogo personalizado de bienvenida MÁS COMPACTO
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(vista), "Bienvenido", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(350, 220); // Más pequeño
        dialog.setLocationRelativeTo(vista);
        dialog.setResizable(false);
        
        // Panel principal con diseño profesional
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fondo degradado
                GradientPaint gradient = new GradientPaint(
                    0, 0, EstilosHelper.AZUL_PRINCIPAL,
                    getWidth(), getHeight(), EstilosHelper.AZUL_HOVER
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new BorderLayout());
        
        // Panel contenido MÁS COMPACTO
        JPanel panelContenido = new JPanel();
        panelContenido.setOpaque(false);
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25)); // Menos padding
        
        // Icono de bienvenida MÁS PEQUEÑO
        JLabel lblIcono = new JLabel("🎉", SwingConstants.CENTER);
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32)); // Más pequeño
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContenido.add(lblIcono);
        
        panelContenido.add(Box.createVerticalStrut(8)); // Menos espacio
        
        // Título MÁS COMPACTO
        JLabel lblTitulo = new JLabel("¡Bienvenido a IMCRUZ!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Más pequeño
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContenido.add(lblTitulo);
        
        panelContenido.add(Box.createVerticalStrut(6)); // Menos espacio
        
        // Usuario MÁS COMPACTO
        JLabel lblUsuario = new JLabel("Hola, " + usuario.toUpperCase(), SwingConstants.CENTER);
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 15)); // Más pequeño
        lblUsuario.setForeground(new Color(255, 255, 255, 220));
        lblUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContenido.add(lblUsuario);
        
        panelContenido.add(Box.createVerticalStrut(4)); // Menos espacio
        
        // Mensaje MÁS COMPACTO
        JLabel lblMensaje = new JLabel("Acceso autorizado al sistema", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Segoe UI", Font.PLAIN, 12)); // Más pequeño
        lblMensaje.setForeground(new Color(255, 255, 255, 180));
        lblMensaje.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContenido.add(lblMensaje);
        
        panelContenido.add(Box.createVerticalStrut(15)); // Menos espacio
        
        // Botón OK MÁS COMPACTO
        JButton btnOK = new JButton("CONTINUAR");
        btnOK.setFont(new Font("Segoe UI", Font.BOLD, 12)); // Más pequeño
        btnOK.setBackground(Color.WHITE);
        btnOK.setForeground(EstilosHelper.AZUL_PRINCIPAL);
        btnOK.setPreferredSize(new Dimension(120, 32)); // Más pequeño
        btnOK.setMaximumSize(new Dimension(120, 32));
        btnOK.setFocusPainted(false);
        btnOK.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15)); // Menos padding
        btnOK.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnOK.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        btnOK.addActionListener(e -> dialog.dispose());
        
        // Efecto hover
        btnOK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnOK.setBackground(new Color(240, 240, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnOK.setBackground(Color.WHITE);
            }
        });
        
        panelContenido.add(btnOK);
        
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        dialog.setContentPane(panelPrincipal);
        
        // Mostrar con animación
        SwingUtilities.invokeLater(() -> {
            dialog.setVisible(true);
        });
    }
    
    private void mostrarMensajeError(String mensaje, String titulo) {
        // Diálogo de error personalizado
        JOptionPane.showMessageDialog(vista, 
            mensaje, 
            titulo, 
            JOptionPane.ERROR_MESSAGE);
    }


}
