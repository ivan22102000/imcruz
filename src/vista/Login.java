package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;
import recursos.ImagenHelper;

public class Login extends javax.swing.JFrame {
    
    private JPanel panelPrincipal;
    private JPanel panelFormulario;
    private JPanel panelLogo;
    private JLabel lblTitulo;
    private JLabel lblEmpresa;
    private JLabel lblLema;
    private Timer animacionTimer;
    
    public Login() {
        initComponents();
        configurarVentana();
        configurarEventos();
        
        // Aplicar animaciones suaves y sin conflictos
        SwingUtilities.invokeLater(() -> {
            aplicarAnimacionesIniciales();
        });
    }

    private void configurarVentana() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("IMCRUZ - Sistema de Gestión Automotriz");
        setIconImage(EstilosHelper.crearIconoColor(new Color(0, 85, 165), 32, 32).getImage());
        setResizable(false);
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        // Centrar perfectamente en pantalla
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
            (screenSize.width - frameSize.width) / 2,
            (screenSize.height - frameSize.height) / 2
        );
    }
    
    private void configurarEventos() {
        // Enter en campos para enviar formulario
        txtUsuario.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtClave.requestFocus();
                }
            }
        });
        
        txtClave.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnIngresar.doClick();
                }
            }
        });
    }
    
    private void aplicarAnimacionesIniciales() {
        // Animación suave secuencial sin superposiciones
        AnimacionHelper.fadeIn(panelLogo, 800);
        
        Timer delay1 = new Timer(300, e -> {
            AnimacionHelper.slideFromTop(lblEmpresa, 30, 600);
            ((Timer)e.getSource()).stop();
        });
        delay1.start();
        
        Timer delay2 = new Timer(600, e -> {
            AnimacionHelper.fadeIn(panelFormulario, 1000);
            ((Timer)e.getSource()).stop();
        });
        delay2.start();
        
        Timer delay3 = new Timer(1000, e -> {
            AnimacionHelper.slideFromTop(lblTitulo, 20, 500);
            ((Timer)e.getSource()).stop();
        });
        delay3.start();
    }

    private void initComponents() {
        // Panel principal con fondo de imagen
        panelPrincipal = ImagenHelper.crearPanelConImagenFondo();
        panelPrincipal.setLayout(new BorderLayout());
        
        // Overlay semi-transparente para mejor legibilidad
        JPanel overlay = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Degradado overlay
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(0, 20, 40, 180),
                    getWidth(), getHeight(), new Color(0, 85, 165, 120)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        overlay.setLayout(new BorderLayout());
        overlay.setOpaque(false);
        
        // Panel superior con logo de empresa
        crearPanelLogo();
        overlay.add(panelLogo, BorderLayout.NORTH);
        
        // Panel central con formulario
        crearPanelFormulario();
        
        JPanel contenedorCentral = new JPanel(new GridBagLayout());
        contenedorCentral.setOpaque(false);
        contenedorCentral.add(panelFormulario);
        
        overlay.add(contenedorCentral, BorderLayout.CENTER);
        
        // Panel inferior con información adicional
        crearPanelInferior();
        overlay.add(crearPanelInferior(), BorderLayout.SOUTH);
        
        panelPrincipal.add(overlay, BorderLayout.CENTER);
        setContentPane(panelPrincipal);
    }
    
    private void crearPanelLogo() {
        panelLogo = new JPanel();
        panelLogo.setOpaque(false);
        panelLogo.setLayout(new BorderLayout());
        panelLogo.setBorder(BorderFactory.createEmptyBorder(30, 50, 20, 50));
        
        // Logo/Nombre empresa
        lblEmpresa = new JLabel("IMCRUZ", SwingConstants.CENTER);
        lblEmpresa.setFont(new Font("Segoe UI", Font.BOLD, 48));
        lblEmpresa.setForeground(Color.WHITE);
        
        // Lema
        lblLema = new JLabel("Tu confianza es nuestra fuerza", SwingConstants.CENTER);
        lblLema.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        lblLema.setForeground(new Color(200, 220, 255));
        
        JPanel contenedorLogo = new JPanel(new BorderLayout(0, 10));
        contenedorLogo.setOpaque(false);
        contenedorLogo.add(lblEmpresa, BorderLayout.CENTER);
        contenedorLogo.add(lblLema, BorderLayout.SOUTH);
        
        panelLogo.add(contenedorLogo, BorderLayout.CENTER);
    }
    
    private void crearPanelFormulario() {
        // Panel del formulario con sombra elegante
        panelFormulario = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Sombra
                g2d.setColor(new Color(0, 0, 0, 50));
                g2d.fillRoundRect(5, 5, getWidth()-5, getHeight()-5, 25, 25);
                
                // Fondo blanco con bordes redondeados
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth()-5, getHeight()-5, 25, 25);
                
                // Borde sutil
                g2d.setColor(new Color(200, 200, 200, 100));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRoundRect(0, 0, getWidth()-6, getHeight()-6, 25, 25);
            }
        };
        
        panelFormulario.setOpaque(false);
        panelFormulario.setLayout(new GridBagLayout());
        panelFormulario.setPreferredSize(new Dimension(440, 350)); // Más compacto
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30)); // Menos padding
        
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Título del formulario - más grande
        lblTitulo = new JLabel("INICIAR SESIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22)); // Más grande
        lblTitulo.setForeground(EstilosHelper.AZUL_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 25, 0); // Más espacio sin subtítulo
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(lblTitulo, gbc);
        
        // REMOVIDO: No agregar subtítulo para ahorrar espacio
        
        // Campo Usuario (gridy = 1 ahora)
        crearCampoUsuario(gbc);
        
        // Campo Contraseña  
        crearCampoPassword(gbc);
        
        // Botón Ingresar
        crearBotonIngresar(gbc);
    }
    
    private void crearCampoUsuario(GridBagConstraints gbc) {
        JLabel lblUsuario = new JLabel("👤 Usuario");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Más grande
        lblUsuario.setForeground(EstilosHelper.GRIS_OSCURO);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; // Ajustado gridy
        gbc.insets = new Insets(0, 0, 8, 0);
        gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(lblUsuario, gbc);
        
        txtUsuario = new JTextField();
        EstilosHelper.estilizarCampoTexto(txtUsuario);
        txtUsuario.setPreferredSize(new Dimension(380, 40)); // Un poco más grande
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14)); // Más grande
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 2),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        
        // Efecto focus
        txtUsuario.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtUsuario.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(EstilosHelper.AZUL_PRINCIPAL, 2),
                    BorderFactory.createEmptyBorder(12, 16, 12, 16)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtUsuario.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220), 2),
                    BorderFactory.createEmptyBorder(12, 16, 12, 16)
                ));
            }
        });
        
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 18, 0); // Ajustado gridy
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtUsuario, gbc);
    }
    
    private void crearCampoPassword(GridBagConstraints gbc) {
        JLabel lblPassword = new JLabel("🔒 Contraseña");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Más grande
        lblPassword.setForeground(EstilosHelper.GRIS_OSCURO);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; // Ajustado gridy
        gbc.insets = new Insets(0, 0, 8, 0);
        gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(lblPassword, gbc);
        
        txtClave = new JPasswordField();
        EstilosHelper.estilizarCampoPassword(txtClave);
        txtClave.setPreferredSize(new Dimension(380, 40)); // Un poco más grande
        txtClave.setFont(new Font("Segoe UI", Font.PLAIN, 14)); // Más grande
        txtClave.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 2),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        
        // Efecto focus
        txtClave.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtClave.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(EstilosHelper.AZUL_PRINCIPAL, 2),
                    BorderFactory.createEmptyBorder(12, 16, 12, 16)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtClave.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220), 2),
                    BorderFactory.createEmptyBorder(12, 16, 12, 16)
                ));
            }
        });
        
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 20, 0); // Ajustado gridy
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtClave, gbc);
    }
    
    private void crearBotonIngresar(GridBagConstraints gbc) {
        // Crear botón completamente personalizado y más legible
        btnIngresar = new JButton("INGRESAR AL SISTEMA");
        
        // Configuración del botón más legible
        btnIngresar.setPreferredSize(new Dimension(380, 48)); // Un poco más grande
        btnIngresar.setMinimumSize(new Dimension(380, 48));
        btnIngresar.setMaximumSize(new Dimension(380, 48));
        
        // Configuración de fuente y colores
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 15)); // Más grande
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setBackground(EstilosHelper.AZUL_PRINCIPAL);
        
        // Configuración de bordes y efectos
        btnIngresar.setBorderPainted(false);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setContentAreaFilled(true);
        btnIngresar.setOpaque(true);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Configuración de alineación del texto
        btnIngresar.setHorizontalAlignment(SwingConstants.CENTER);
        btnIngresar.setVerticalAlignment(SwingConstants.CENTER);
        
        // Configurar márgenes más pequeños
        btnIngresar.setMargin(new Insets(8, 15, 8, 15));
        
        // Efecto hover simple
        btnIngresar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(EstilosHelper.AZUL_HOVER);
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(EstilosHelper.AZUL_PRINCIPAL);
            }
        });
        
        // Configurar posición en el grid
        gbc.gridy = 5; // Ajustado gridy
        gbc.insets = new Insets(15, 0, 0, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnIngresar, gbc);
    }
    
    private JPanel crearPanelInferior() {
        JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInfo.setOpaque(false);
        panelInfo.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        JLabel lblInfo = new JLabel("Sistema de Gestión Automotriz • Versión 2.0 • © 2024 IMCRUZ");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfo.setForeground(new Color(200, 220, 255));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        
        panelInfo.add(lblInfo);
        return panelInfo;
    }

    public javax.swing.JButton btnIngresar;
    public javax.swing.JTextField txtUsuario;
    public javax.swing.JPasswordField txtClave;
}
