package vista;

import javax.swing.*;
import java.awt.*;
import recursos.EstilosHelper;
import recursos.ComponentesPersonalizados;

/**
 * Pantalla de bienvenida con animación para el sistema
 */
public class SplashScreen extends JWindow {
    
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private ComponentesPersonalizados.IndicadorProgreso progreso;
    private Timer timer;
    private int contadorProgreso = 0;
    
    public SplashScreen() {
        initComponents();
        setLocationRelativeTo(null);
        iniciarAnimacion();
    }
    
    private void initComponents() {
        // Panel principal con degradado
        JPanel panelPrincipal = EstilosHelper.crearPanelDegradado(
            EstilosHelper.AZUL_PRINCIPAL,
            EstilosHelper.AZUL_HOVER
        );
        panelPrincipal.setLayout(new GridBagLayout());
        panelPrincipal.setPreferredSize(new Dimension(500, 300));
        
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Logo empresarial (usando emoji por simplicidad)
        JLabel lblLogo = new JLabel("🏢", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(20, 0, 10, 0);
        panelPrincipal.add(lblLogo, gbc);
        
        // Título principal
        lblTitulo = new JLabel("SISTEMA DE GESTIÓN EMPRESARIAL", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblTitulo, EstilosHelper.FUENTE_TITULO, Color.WHITE);
        gbc.gridy = 1; gbc.insets = new Insets(10, 20, 5, 20);
        panelPrincipal.add(lblTitulo, gbc);
        
        // Subtítulo
        lblSubtitulo = new JLabel("Cargando sistema...", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblSubtitulo, EstilosHelper.FUENTE_NORMAL, Color.WHITE);
        gbc.gridy = 2; gbc.insets = new Insets(5, 20, 20, 20);
        panelPrincipal.add(lblSubtitulo, gbc);
        
        // Indicador de progreso
        progreso = new ComponentesPersonalizados.IndicadorProgreso();
        gbc.gridy = 3; gbc.insets = new Insets(10, 0, 20, 0);
        panelPrincipal.add(progreso, gbc);
        
        // Información de versión
        JLabel lblVersion = new JLabel("Versión 2.0 - Mejorado con Animaciones", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblVersion, EstilosHelper.FUENTE_PEQUEÑA, new Color(255, 255, 255, 180));
        gbc.gridy = 4; gbc.insets = new Insets(10, 20, 20, 20);
        panelPrincipal.add(lblVersion, gbc);
        
        // Agregar borde redondeado
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 100), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        add(panelPrincipal);
        pack();
    }
    
    private void iniciarAnimacion() {
        // Animación del título
        SwingUtilities.invokeLater(() -> {
            // Efecto fade in gradual
            Timer fadeTimer = new Timer(50, null);
            final float[] alpha = {0.0f};
            
            fadeTimer.addActionListener(e -> {
                alpha[0] += 0.05f;
                if (alpha[0] >= 1.0f) {
                    alpha[0] = 1.0f;
                    fadeTimer.stop();
                }
                
                // Cambiar la opacidad de los componentes
                lblTitulo.setForeground(new Color(255, 255, 255, (int)(255 * alpha[0])));
                lblSubtitulo.setForeground(new Color(255, 255, 255, (int)(255 * alpha[0])));
                repaint();
            });
            fadeTimer.start();
        });
        
        // Simulador de carga
        timer = new Timer(100, e -> {
            contadorProgreso += 2;
            progreso.setProgreso(contadorProgreso);
            
            // Cambiar texto según el progreso
            if (contadorProgreso <= 30) {
                lblSubtitulo.setText("Inicializando componentes...");
            } else if (contadorProgreso <= 60) {
                lblSubtitulo.setText("Cargando recursos visuales...");
            } else if (contadorProgreso <= 90) {
                lblSubtitulo.setText("Configurando animaciones...");
            } else if (contadorProgreso < 100) {
                lblSubtitulo.setText("Finalizando carga...");
            } else {
                lblSubtitulo.setText("¡Listo!");
                timer.stop();
                
                // Cerrar splash screen después de un breve delay
                Timer closeTimer = new Timer(500, closeEvent -> {
                    dispose();
                    mostrarLogin();
                });
                closeTimer.setRepeats(false);
                closeTimer.start();
            }
        });
        timer.start();
    }
    
    private void mostrarLogin() {
        SwingUtilities.invokeLater(() -> {
            Login login = new Login();
            // Inicializar el controlador
            new controlador.LoginController(login);
            login.setVisible(true);
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Configurar look and feel
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new SplashScreen().setVisible(true);
        });
    }
}