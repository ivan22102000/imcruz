package recursos;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;

/**
 * Componentes personalizados con diseño moderno
 */
public class ComponentesPersonalizados {
    
    /**
     * Botón redondeado personalizado
     */
    public static class BotonRedondeado extends JButton {
        private Color colorBase;
        private Color colorHover;
        private boolean mouseHover = false;
        
        public BotonRedondeado(String texto, Color colorBase, Color colorHover) {
            super(texto);
            this.colorBase = colorBase;
            this.colorHover = colorHover;
            
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setFont(EstilosHelper.FUENTE_NORMAL);
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    mouseHover = true;
                    repaint();
                }
                
                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    mouseHover = false;
                    repaint();
                }
            });
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            Color colorActual = mouseHover ? colorHover : colorBase;
            g2d.setColor(colorActual);
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            
            super.paintComponent(g);
            g2d.dispose();
        }
    }
    
    /**
     * Campo de texto redondeado con ícono
     */
    public static class CampoTextoConIcono extends JPanel {
        private JTextField campo;
        private JLabel icono;
        
        public CampoTextoConIcono(String textoIcono, String placeholder) {
            setLayout(new BorderLayout(5, 0));
            setBackground(Color.WHITE);
            setBorder(new BordeRedondeado());
            
            icono = new JLabel(textoIcono);
            icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
            icono.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 5));
            
            campo = new JTextField() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (getText().isEmpty() && !hasFocus()) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setColor(Color.GRAY);
                        g2.setFont(getFont());
                        FontMetrics fm = g2.getFontMetrics();
                        int x = getInsets().left;
                        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                        g2.drawString(placeholder, x, y);
                        g2.dispose();
                    }
                }
            };
            campo.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));
            campo.setFont(EstilosHelper.FUENTE_NORMAL);
            campo.setOpaque(false);
            
            add(icono, BorderLayout.WEST);
            add(campo, BorderLayout.CENTER);
        }
        
        public JTextField getCampo() {
            return campo;
        }
        
        public String getText() {
            return campo.getText();
        }
        
        public void setText(String text) {
            campo.setText(text);
        }
    }
    
    /**
     * Panel con sombra personalizada
     */
    public static class PanelConSombra extends JPanel {
        private int radio = 10;
        private Color colorSombra = new Color(0, 0, 0, 50);
        
        public PanelConSombra() {
            setOpaque(false);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Dibujar sombra
            g2d.setColor(colorSombra);
            g2d.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, radio, radio);
            
            // Dibujar panel principal
            g2d.setColor(getBackground() != null ? getBackground() : Color.WHITE);
            g2d.fillRoundRect(0, 0, getWidth() - 10, getHeight() - 10, radio, radio);
            
            super.paintComponent(g);
            g2d.dispose();
        }
    }
    
    /**
     * Borde redondeado personalizado
     */
    public static class BordeRedondeado extends AbstractBorder {
        private int radio = 8;
        private Color colorBorde = EstilosHelper.GRIS_CLARO;
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(colorBorde);
            g2d.drawRoundRect(x, y, width - 1, height - 1, radio, radio);
            g2d.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 10, 5, 10);
        }
    }
    
    /**
     * Etiqueta con gradiente
     */
    public static class EtiquetaGradiente extends JLabel {
        private Color color1;
        private Color color2;
        
        public EtiquetaGradiente(String texto, Color color1, Color color2) {
            super(texto, SwingConstants.CENTER);
            this.color1 = color1;
            this.color2 = color2;
            setOpaque(false);
            setFont(EstilosHelper.FUENTE_TITULO);
            setForeground(Color.WHITE);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            GradientPaint gradient = new GradientPaint(
                0, 0, color1,
                getWidth(), getHeight(), color2
            );
            g2d.setPaint(gradient);
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            
            super.paintComponent(g);
            g2d.dispose();
        }
    }
    
    /**
     * Indicador de progreso circular
     */
    public static class IndicadorProgreso extends JComponent {
        private int progreso = 0;
        private Color colorProgreso = EstilosHelper.AZUL_PRINCIPAL;
        private Color colorFondo = EstilosHelper.GRIS_CLARO;
        
        public IndicadorProgreso() {
            setPreferredSize(new Dimension(50, 50));
        }
        
        public void setProgreso(int progreso) {
            this.progreso = Math.max(0, Math.min(100, progreso));
            repaint();
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int size = Math.min(getWidth(), getHeight()) - 10;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            
            // Dibujar fondo
            g2d.setColor(colorFondo);
            g2d.setStroke(new BasicStroke(6));
            g2d.drawOval(x, y, size, size);
            
            // Dibujar progreso
            g2d.setColor(colorProgreso);
            int angle = (int) (360 * (progreso / 100.0));
            g2d.drawArc(x, y, size, size, 90, -angle);
            
            // Dibujar texto del porcentaje
            g2d.setColor(EstilosHelper.NEGRO_TEXTO);
            g2d.setFont(EstilosHelper.FUENTE_PEQUEÑA.deriveFont(Font.BOLD));
            String texto = progreso + "%";
            FontMetrics fm = g2d.getFontMetrics();
            int textX = x + (size - fm.stringWidth(texto)) / 2;
            int textY = y + (size + fm.getAscent()) / 2;
            g2d.drawString(texto, textX, textY);
            
            g2d.dispose();
        }
    }
}