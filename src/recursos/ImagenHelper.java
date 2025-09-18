package recursos;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Clase para manejo de imágenes y fondos
 */
public class ImagenHelper {
    
    private static BufferedImage imagenFondo = null;
    private static final String RUTA_IMAGENES = "imagenes/";
    
    /**
     * Carga una imagen desde el directorio de imágenes
     */
    public static BufferedImage cargarImagen(String nombreArchivo) {
        try {
            File archivo = new File(RUTA_IMAGENES + nombreArchivo);
            if (archivo.exists()) {
                return ImageIO.read(archivo);
            } else {
                System.out.println("No se encontró la imagen: " + RUTA_IMAGENES + nombreArchivo);
                return null;
            }
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Establece la imagen de fondo principal
     */
    public static void establecerImagenFondo(String nombreArchivo) {
        imagenFondo = cargarImagen(nombreArchivo);
    }
    
    /**
     * Crea un panel con imagen de fondo del concesionario
     */
    public static JPanel crearPanelConImagenFondo() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                
                if (imagenFondo != null) {
                    // Dibujar la imagen de fondo escalada para cubrir todo el panel
                    g2d.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), null);
                    
                    // Aplicar overlay oscuro para mejorar legibilidad del texto
                    g2d.setColor(new Color(0, 0, 0, 100)); // Negro semi-transparente
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                    
                    // Aplicar gradiente desde la izquierda para el área de texto
                    GradientPaint gradienteTexto = new GradientPaint(
                        0, 0, new Color(0, 0, 0, 150),           // Negro más fuerte a la izquierda
                        getWidth() * 2/3, 0, new Color(0, 0, 0, 30)  // Más transparente a la derecha
                    );
                    g2d.setPaint(gradienteTexto);
                    g2d.fillRect(0, 0, getWidth() * 2/3, getHeight());
                    
                } else {
                    // Fondo degradado por defecto si no hay imagen
                    dibujarFondoPorDefecto(g2d);
                }
            }
            
            private void dibujarFondoPorDefecto(Graphics2D g2d) {
                // Fondo degradado moderno estilo automotive
                GradientPaint fondoGradiente = new GradientPaint(
                    0, 0, new Color(20, 30, 48),           // Azul oscuro
                    getWidth(), getHeight(), new Color(45, 55, 72)  // Gris azulado
                );
                g2d.setPaint(fondoGradiente);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Patrón de líneas diagonales sutiles
                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.setStroke(new BasicStroke(1));
                for (int i = -getHeight(); i < getWidth() + getHeight(); i += 40) {
                    g2d.drawLine(i, 0, i + getHeight(), getHeight());
                }
                
                // Efecto de luz superior
                GradientPaint luzSuperior = new GradientPaint(
                    0, 0, new Color(255, 255, 255, 30),
                    0, getHeight() / 3, new Color(255, 255, 255, 0)
                );
                g2d.setPaint(luzSuperior);
                g2d.fillRect(0, 0, getWidth(), getHeight() / 3);
                
                // Círculos decorativos de fondo
                g2d.setColor(new Color(255, 255, 255, 5));
                int radioGrande = Math.max(getWidth(), getHeight());
                g2d.fillOval(getWidth() - radioGrande/2, getHeight() - radioGrande/2, radioGrande, radioGrande);
                g2d.setColor(new Color(100, 150, 200, 8));
                g2d.fillOval(-radioGrande/4, -radioGrande/4, radioGrande/2, radioGrande/2);
            }
        };
    }
    
    /**
     * Crea un panel para simular un auto
     */
    public static JPanel crearAutoVisual(Color colorPrimario) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                
                // Cuerpo del auto
                GradientPaint gradienteCarro = new GradientPaint(
                    0, 0, colorPrimario.brighter(),
                    0, height, colorPrimario.darker()
                );
                g2d.setPaint(gradienteCarro);
                g2d.fillRoundRect(width/8, height/3, width*3/4, height/3, 20, 20);
                
                // Ventanas
                g2d.setColor(new Color(50, 80, 120, 150));
                g2d.fillRoundRect(width/6, height/3 + 5, width*2/3, height/6, 15, 15);
                
                // Llantas
                g2d.setColor(Color.BLACK);
                g2d.fillOval(width/6, height*2/3, width/8, width/8);
                g2d.fillOval(width*2/3, height*2/3, width/8, width/8);
                
                // Detalles de luz
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.fillOval(width/8 + 5, height/3 + 10, 15, 8);
                g2d.fillOval(width*3/4 - 20, height/3 + 10, 15, 8);
            }
        };
    }
    
    /**
     * Crea un efecto de brillo animado
     */
    public static void aplicarEfectoBrillo(JComponent componente) {
        Timer timer = new Timer(2000, null);
        final int[] alpha = {0};
        final boolean[] aumentando = {true};
        
        timer.addActionListener(e -> {
            if (aumentando[0]) {
                alpha[0] += 5;
                if (alpha[0] >= 50) {
                    aumentando[0] = false;
                }
            } else {
                alpha[0] -= 5;
                if (alpha[0] <= 0) {
                    aumentando[0] = true;
                }
            }
            componente.repaint();
        });
        
        timer.start();
    }
    
    /**
     * Crea un ícono de auto estilizado
     */
    public static Icon crearIconoAuto(Color color, int tamaño) {
        BufferedImage imagen = new BufferedImage(tamaño, tamaño, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagen.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Cuerpo del auto
        g2d.setColor(color);
        g2d.fillRoundRect(2, tamaño/2, tamaño-4, tamaño/4, 4, 4);
        
        // Ventanas
        g2d.setColor(new Color(150, 200, 255));
        g2d.fillRoundRect(4, tamaño/2 + 2, tamaño-8, tamaño/8, 2, 2);
        
        // Llantas
        g2d.setColor(Color.BLACK);
        g2d.fillOval(4, tamaño*3/4 - 2, tamaño/6, tamaño/6);
        g2d.fillOval(tamaño*3/4, tamaño*3/4 - 2, tamaño/6, tamaño/6);
        
        g2d.dispose();
        return new ImageIcon(imagen);
    }
}