package recursos;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Clase utilitaria para estilos y temas visuales
 */
public class EstilosHelper {
    
    // Paleta de colores moderno
    public static final Color AZUL_PRINCIPAL = new Color(41, 128, 185);
    public static final Color AZUL_HOVER = new Color(52, 152, 219);
    public static final Color VERDE_EXITO = new Color(39, 174, 96);
    public static final Color VERDE_HOVER = new Color(46, 204, 113);
    public static final Color ROJO_PELIGRO = new Color(231, 76, 60);
    public static final Color ROJO_HOVER = new Color(192, 57, 43);
    public static final Color GRIS_CLARO = new Color(236, 240, 241);
    public static final Color GRIS_OSCURO = new Color(52, 73, 94);
    public static final Color BLANCO = Color.WHITE;
    public static final Color NEGRO_TEXTO = new Color(44, 62, 80);
    
    // Fuentes
    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FUENTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FUENTE_PEQUEÑA = new Font("Segoe UI", Font.PLAIN, 12);
    
    /**
     * Estiliza un botón con el estilo moderno
     */
    public static void estilizarBoton(JButton boton, Color colorBase, Color colorHover) {
        boton.setFont(FUENTE_NORMAL);
        boton.setForeground(BLANCO);
        boton.setBackground(colorBase);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Agregar efecto hover
        AnimacionHelper.agregarEfectoHover(boton, colorBase, colorHover);
        
        // Agregar efecto de click
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                AnimacionHelper.rebote(boton);
            }
        });
    }
    
    /**
     * Estiliza un campo de texto
     */
    public static void estilizarCampoTexto(JTextField campo) {
        campo.setFont(FUENTE_NORMAL);
        campo.setBorder(createRoundedBorder());
        campo.setBackground(BLANCO);
        campo.setForeground(NEGRO_TEXTO);
        campo.setMargin(new Insets(5, 10, 5, 10));
    }
    
    /**
     * Estiliza un campo de contraseña
     */
    public static void estilizarCampoPassword(JPasswordField campo) {
        campo.setFont(FUENTE_NORMAL);
        campo.setBorder(createRoundedBorder());
        campo.setBackground(BLANCO);
        campo.setForeground(NEGRO_TEXTO);
        campo.setMargin(new Insets(5, 10, 5, 10));
    }
    
    /**
     * Estiliza una etiqueta
     */
    public static void estilizarEtiqueta(JLabel etiqueta, Font fuente, Color color) {
        etiqueta.setFont(fuente);
        etiqueta.setForeground(color);
    }
    
    /**
     * Crea un panel con fondo degradado
     */
    public static JPanel crearPanelDegradado(Color color1, Color color2) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, color1,
                    0, getHeight(), color2
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }
    
    /**
     * Crea un borde redondeado
     */
    private static Border createRoundedBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_CLARO, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
    }
    
    /**
     * Estiliza una tabla
     */
    public static void estilizarTabla(JTable tabla) {
        tabla.setFont(FUENTE_NORMAL);
        tabla.setRowHeight(30);
        tabla.setSelectionBackground(AZUL_PRINCIPAL);
        tabla.setSelectionForeground(BLANCO);
        tabla.setGridColor(GRIS_CLARO);
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        
        // Estilizar el header
        JTableHeader header = tabla.getTableHeader();
        header.setFont(FUENTE_NORMAL.deriveFont(Font.BOLD));
        header.setBackground(GRIS_OSCURO);
        header.setForeground(BLANCO);
        header.setBorder(BorderFactory.createEmptyBorder());
    }
    
    /**
     * Crea un panel de contenido con sombra
     */
    public static JPanel crearPanelConSombra() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 50), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        ));
        panel.setBackground(BLANCO);
        return panel;
    }
    
    /**
     * Crea un ícono de color sólido
     */
    public static ImageIcon crearIconoColor(Color color, int ancho, int alto) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(ancho, alto, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(color);
        g2d.fillOval(0, 0, ancho, alto);
        g2d.dispose();
        return new ImageIcon(img);
    }
}