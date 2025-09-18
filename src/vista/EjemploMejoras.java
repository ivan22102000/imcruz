package vista;

import javax.swing.*;
import java.awt.*;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;
import recursos.ComponentesPersonalizados.*;

/**
 * Ejemplo de ventana que demuestra todos los nuevos componentes y efectos visuales
 */
public class EjemploMejoras extends JFrame {
    
    private JPanel panelPrincipal;
    private IndicadorProgreso indicador;
    private int progresoActual = 0;
    
    public EjemploMejoras() {
        initComponents();
        setLocationRelativeTo(null);
        
        // Demostrar animaciones al cargar
        SwingUtilities.invokeLater(() -> {
            AnimacionHelper.fadeIn(panelPrincipal, 1500);
            simularProgreso();
        });
    }
    
    private void initComponents() {
        setTitle("🎨 Demostración de Mejoras Visuales");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(EstilosHelper.crearIconoColor(EstilosHelper.AZUL_PRINCIPAL, 32, 32).getImage());
        
        // Panel principal con degradado
        panelPrincipal = EstilosHelper.crearPanelDegradado(
            EstilosHelper.GRIS_CLARO, 
            new Color(220, 230, 240)
        );
        panelPrincipal.setLayout(new BorderLayout(20, 20));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Título con gradiente
        EtiquetaGradiente titulo = new EtiquetaGradiente(
            "🚀 COMPONENTES MODERNOS", 
            EstilosHelper.AZUL_PRINCIPAL, 
            EstilosHelper.AZUL_HOVER
        );
        titulo.setPreferredSize(new Dimension(400, 60));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        // Panel central con ejemplos
        JPanel panelCentral = new JPanel(new GridLayout(3, 2, 20, 20));
        panelCentral.setOpaque(false);
        
        // Ejemplo 1: Botones personalizados
        PanelConSombra panel1 = new PanelConSombra();
        panel1.setLayout(new GridBagLayout());
        panel1.setBackground(Color.WHITE);
        
        JLabel lblBotones = new JLabel("Botones Modernos", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblBotones, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        BotonRedondeado btnSuccess = new BotonRedondeado("✓ Éxito", EstilosHelper.VERDE_EXITO, EstilosHelper.VERDE_HOVER);
        BotonRedondeado btnDanger = new BotonRedondeado("✗ Peligro", EstilosHelper.ROJO_PELIGRO, EstilosHelper.ROJO_HOVER);
        BotonRedondeado btnPrimary = new BotonRedondeado("ℹ Información", EstilosHelper.AZUL_PRINCIPAL, EstilosHelper.AZUL_HOVER);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel1.add(lblBotones, gbc);
        gbc.gridwidth = 1; gbc.gridy = 1;
        gbc.gridx = 0; panel1.add(btnSuccess, gbc);
        gbc.gridx = 1; panel1.add(btnDanger, gbc);
        gbc.gridx = 2; panel1.add(btnPrimary, gbc);
        
        // Ejemplo 2: Campos de texto con iconos
        PanelConSombra panel2 = new PanelConSombra();
        panel2.setLayout(new GridBagLayout());
        panel2.setBackground(Color.WHITE);
        
        JLabel lblCampos = new JLabel("Campos Personalizados", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblCampos, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        CampoTextoConIcono campoUsuario = new CampoTextoConIcono("👤", "Nombre de usuario");
        CampoTextoConIcono campoEmail = new CampoTextoConIcono("📧", "Correo electrónico");
        CampoTextoConIcono campoTelefono = new CampoTextoConIcono("📱", "Número de teléfono");
        
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        panel2.add(lblCampos, gbc);
        gbc.gridy = 1; panel2.add(campoUsuario, gbc);
        gbc.gridy = 2; panel2.add(campoEmail, gbc);
        gbc.gridy = 3; panel2.add(campoTelefono, gbc);
        
        // Ejemplo 3: Indicador de progreso
        PanelConSombra panel3 = new PanelConSombra();
        panel3.setLayout(new GridBagLayout());
        panel3.setBackground(Color.WHITE);
        
        JLabel lblProgreso = new JLabel("Indicador de Progreso", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblProgreso, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        indicador = new IndicadorProgreso();
        
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;
        panel3.add(lblProgreso, gbc);
        gbc.gridy = 1;
        panel3.add(indicador, gbc);
        
        // Ejemplo 4: Paleta de colores
        PanelConSombra panel4 = new PanelConSombra();
        panel4.setLayout(new GridBagLayout());
        panel4.setBackground(Color.WHITE);
        
        JLabel lblColores = new JLabel("Paleta de Colores", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblColores, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        JPanel paletaColores = new JPanel(new GridLayout(2, 3, 5, 5));
        paletaColores.setOpaque(false);
        
        paletaColores.add(crearMuestraColor("Azul Principal", EstilosHelper.AZUL_PRINCIPAL));
        paletaColores.add(crearMuestraColor("Verde Éxito", EstilosHelper.VERDE_EXITO));
        paletaColores.add(crearMuestraColor("Rojo Peligro", EstilosHelper.ROJO_PELIGRO));
        paletaColores.add(crearMuestraColor("Gris Claro", EstilosHelper.GRIS_CLARO));
        paletaColores.add(crearMuestraColor("Gris Oscuro", EstilosHelper.GRIS_OSCURO));
        paletaColores.add(crearMuestraColor("Negro Texto", EstilosHelper.NEGRO_TEXTO));
        
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;
        panel4.add(lblColores, gbc);
        gbc.gridy = 1;
        panel4.add(paletaColores, gbc);
        
        // Ejemplo 5: Efectos de animación
        PanelConSombra panel5 = new PanelConSombra();
        panel5.setLayout(new GridBagLayout());
        panel5.setBackground(Color.WHITE);
        
        JLabel lblAnimaciones = new JLabel("Efectos de Animación", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblAnimaciones, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        JButton btnFade = new JButton("🌅 Fade In");
        JButton btnSlide = new JButton("⬇️ Slide Down");
        JButton btnScale = new JButton("🔍 Scale In");
        
        EstilosHelper.estilizarBoton(btnFade, EstilosHelper.AZUL_PRINCIPAL, EstilosHelper.AZUL_HOVER);
        EstilosHelper.estilizarBoton(btnSlide, EstilosHelper.VERDE_EXITO, EstilosHelper.VERDE_HOVER);
        EstilosHelper.estilizarBoton(btnScale, EstilosHelper.ROJO_PELIGRO, EstilosHelper.ROJO_HOVER);
        
        // Agregar eventos para demostrar animaciones
        btnFade.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                AnimacionHelper.fadeIn(panel5, 1000);
            }
        });
        btnSlide.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                AnimacionHelper.slideFromTop(panel5, 20, 500);
            }
        });
        btnScale.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                AnimacionHelper.scaleIn(panel5, 800);
            }
        });
        
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel5.add(lblAnimaciones, gbc);
        gbc.gridwidth = 1; gbc.gridy = 1;
        gbc.gridx = 0; panel5.add(btnFade, gbc);
        gbc.gridx = 1; panel5.add(btnSlide, gbc);
        gbc.gridx = 2; panel5.add(btnScale, gbc);
        
        // Ejemplo 6: Información del sistema
        PanelConSombra panel6 = new PanelConSombra();
        panel6.setLayout(new GridBagLayout());
        panel6.setBackground(Color.WHITE);
        
        JLabel lblInfo = new JLabel("Información del Sistema", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblInfo, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        
        JTextArea infoArea = new JTextArea(
            "✨ Mejoras Implementadas:\n\n" +
            "• Animaciones suaves\n" +
            "• Diseño moderno\n" +
            "• Componentes personalizados\n" +
            "• Paleta de colores profesional\n" +
            "• Efectos visuales interactivos"
        );
        infoArea.setFont(EstilosHelper.FUENTE_PEQUEÑA);
        infoArea.setForeground(EstilosHelper.NEGRO_TEXTO);
        infoArea.setOpaque(false);
        infoArea.setEditable(false);
        
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;
        panel6.add(lblInfo, gbc);
        gbc.gridy = 1;
        panel6.add(infoArea, gbc);
        
        // Agregar todos los paneles al layout central
        panelCentral.add(panel1);
        panelCentral.add(panel2);
        panelCentral.add(panel3);
        panelCentral.add(panel4);
        panelCentral.add(panel5);
        panelCentral.add(panel6);
        
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        
        // Pie de página
        JLabel lblPie = new JLabel("Sistema mejorado con Java Swing - Diseño Profesional", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblPie, EstilosHelper.FUENTE_PEQUEÑA, EstilosHelper.GRIS_OSCURO);
        panelPrincipal.add(lblPie, BorderLayout.SOUTH);
        
        setContentPane(panelPrincipal);
        pack();
        setMinimumSize(new Dimension(900, 700));
    }
    
    private JPanel crearMuestraColor(String nombre, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        panel.setPreferredSize(new Dimension(100, 50));
        
        JLabel label = new JLabel(nombre, SwingConstants.CENTER);
        label.setFont(EstilosHelper.FUENTE_PEQUEÑA);
        label.setForeground(color.equals(EstilosHelper.GRIS_CLARO) || color.equals(Color.WHITE) ? 
            EstilosHelper.NEGRO_TEXTO : Color.WHITE);
        panel.add(label);
        
        return panel;
    }
    
    private void simularProgreso() {
        Timer timer = new Timer(100, e -> {
            progresoActual += 2;
            indicador.setProgreso(progresoActual);
            if (progresoActual >= 100) {
                ((Timer) e.getSource()).stop();
                progresoActual = 0;
                // Reiniciar después de 2 segundos
                Timer reinicio = new Timer(2000, new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        simularProgreso();
                    }
                });
                reinicio.setRepeats(false);
                reinicio.start();
            }
        });
        timer.start();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Usar el look and feel del sistema
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new EjemploMejoras().setVisible(true);
        });
    }
}