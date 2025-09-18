package recursos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase utilitaria para crear animaciones y efectos visuales en componentes Swing
 */
public class AnimacionHelper {
    
    /**
     * Efecto de aparición gradual (fade in)
     */
    public static void fadeIn(JComponent component, int duracion) {
        Timer timer = new Timer(20, null);
        final float[] alpha = {0.0f};
        final float incremento = 1.0f / (duracion / 20);
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                alpha[0] += incremento;
                if (alpha[0] >= 1.0f) {
                    alpha[0] = 1.0f;
                    timer.stop();
                }
                
                component.setForeground(new Color(
                    component.getForeground().getRed(),
                    component.getForeground().getGreen(),
                    component.getForeground().getBlue(),
                    (int)(255 * alpha[0])
                ));
                component.repaint();
            }
        });
        timer.start();
    }
    
    /**
     * Efecto de deslizamiento desde arriba
     */
    public static void slideFromTop(JComponent component, int distancia, int duracion) {
        Point posicionFinal = component.getLocation();
        component.setLocation(posicionFinal.x, posicionFinal.y - distancia);
        
        Timer timer = new Timer(20, null);
        final int[] posicionActual = {posicionFinal.y - distancia};
        final int incremento = distancia / (duracion / 20);
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                posicionActual[0] += incremento;
                if (posicionActual[0] >= posicionFinal.y) {
                    posicionActual[0] = posicionFinal.y;
                    timer.stop();
                }
                component.setLocation(posicionFinal.x, posicionActual[0]);
            }
        });
        timer.start();
    }
    
    /**
     * Efecto de escala (zoom in)
     */
    public static void scaleIn(JComponent component, int duracion) {
        Dimension tamasoFinal = component.getSize();
        component.setSize(0, 0);
        
        Timer timer = new Timer(20, null);
        final double[] escala = {0.0};
        final double incremento = 1.0 / (duracion / 20.0);
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                escala[0] += incremento;
                if (escala[0] >= 1.0) {
                    escala[0] = 1.0;
                    timer.stop();
                }
                
                int nuevoAncho = (int)(tamasoFinal.width * escala[0]);
                int nuevoAlto = (int)(tamasoFinal.height * escala[0]);
                component.setSize(nuevoAncho, nuevoAlto);
                component.revalidate();
            }
        });
        timer.start();
    }
    
    /**
     * Efecto hover para botones
     */
    public static void agregarEfectoHover(JButton boton, Color colorNormal, Color colorHover) {
        boton.setBackground(colorNormal);
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                animarCambioColor(boton, colorNormal, colorHover, 200);
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                animarCambioColor(boton, colorHover, colorNormal, 200);
            }
        });
    }
    
    /**
     * Anima el cambio de color de un componente
     */
    private static void animarCambioColor(JComponent component, Color colorInicial, Color colorFinal, int duracion) {
        Timer timer = new Timer(20, null);
        final int pasos = duracion / 20;
        final int[] paso = {0};
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paso[0]++;
                if (paso[0] >= pasos) {
                    component.setBackground(colorFinal);
                    timer.stop();
                    return;
                }
                
                float factor = (float)paso[0] / pasos;
                int r = (int)(colorInicial.getRed() + factor * (colorFinal.getRed() - colorInicial.getRed()));
                int g = (int)(colorInicial.getGreen() + factor * (colorFinal.getGreen() - colorInicial.getGreen()));
                int b = (int)(colorInicial.getBlue() + factor * (colorFinal.getBlue() - colorInicial.getBlue()));
                
                component.setBackground(new Color(r, g, b));
            }
        });
        timer.start();
    }
    
    /**
     * Efecto de rebote para un botón al ser presionado
     */
    public static void rebote(JComponent component) {
        Dimension tamasoOriginal = component.getSize();
        Timer timer = new Timer(50, null);
        final int[] fase = {0};
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch(fase[0]) {
                    case 0: // Contraer
                        component.setSize(
                            (int)(tamasoOriginal.width * 0.95), 
                            (int)(tamasoOriginal.height * 0.95)
                        );
                        break;
                    case 1: // Expandir
                        component.setSize(
                            (int)(tamasoOriginal.width * 1.05), 
                            (int)(tamasoOriginal.height * 1.05)
                        );
                        break;
                    case 2: // Volver al normal
                        component.setSize(tamasoOriginal);
                        timer.stop();
                        break;
                }
                fase[0]++;
                component.revalidate();
            }
        });
        timer.start();
    }
    
    /**
     * Animación de deslizamiento desde la derecha
     */
    public static void slideFromRight(JComponent component, int distancia, int duracion) {
        if (component.getParent() == null) return;
        
        Rectangle boundsOriginales = component.getBounds();
        component.setBounds(
            boundsOriginales.x + distancia, 
            boundsOriginales.y, 
            boundsOriginales.width, 
            boundsOriginales.height
        );
        
        Timer timer = new Timer(20, null);
        final int pasos = duracion / 20;
        final int incremento = distancia / pasos;
        final int[] paso = {0};
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paso[0]++;
                if (paso[0] >= pasos) {
                    component.setBounds(boundsOriginales);
                    timer.stop();
                    return;
                }
                
                int nuevaX = boundsOriginales.x + distancia - (incremento * paso[0]);
                component.setBounds(nuevaX, boundsOriginales.y, boundsOriginales.width, boundsOriginales.height);
            }
        });
        timer.start();
    }
    
    /**
     * Escala un componente suavemente
     */
    public static void scaleComponent(JComponent component, float escala, int duracion) {
        if (component.getParent() == null) return;
        
        Timer timer = new Timer(20, null);
        Dimension tamasoOriginal = component.getPreferredSize();
        final float incremento = (escala - 1.0f) / (duracion / 20.0f);
        final float[] escalaTemp = {1.0f};
        
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                escalaTemp[0] += incremento;
                
                if ((incremento > 0 && escalaTemp[0] >= escala) || 
                    (incremento < 0 && escalaTemp[0] <= escala)) {
                    escalaTemp[0] = escala;
                    timer.stop();
                }
                
                int nuevoAncho = (int)(tamasoOriginal.width * escalaTemp[0]);
                int nuevoAlto = (int)(tamasoOriginal.height * escalaTemp[0]);
                
                component.setPreferredSize(new Dimension(nuevoAncho, nuevoAlto));
                component.revalidate();
                component.repaint();
            }
        });
        timer.start();
    }
}