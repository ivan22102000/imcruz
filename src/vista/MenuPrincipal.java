
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;
import recursos.ImagenHelper;
import vista.UsuariosFrame;
import vista.AutomovilesFrame;

public class MenuPrincipal extends javax.swing.JFrame {

    public static JDesktopPane escritorio;
    private JPanel panelBienvenida;
    private JLabel lblTituloPrincipal;
    private JLabel lblSubtitulo;
    private JLabel lblFechaHora;
    private Timer timerReloj;
    private JPanel panelNavegacion;
    private JPanel panelAutoVisual;

    public MenuPrincipal() {
        // Cargar imagen de fondo del concesionario
        ImagenHelper.establecerImagenFondo("image.png");  // Tu imagen del concesionario
        
        initComponents();
        this.setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Inicializar reloj
        inicializarReloj();
        
        // Aplicar animaciones suaves (sin conflictos)
        SwingUtilities.invokeLater(() -> {
            // Solo animación de entrada principal, sin superposiciones
            AnimacionHelper.fadeIn(panelBienvenida, 1500);
            
            // Animar auto visual después de un delay más largo
            Timer delayAuto = new Timer(1200, e -> {
                if (panelAutoVisual != null) {
                    AnimacionHelper.fadeIn(panelAutoVisual, 800);
                }
                ((Timer)e.getSource()).stop();
            });
            delayAuto.start();
        });
    }

    private void inicializarReloj() {
        timerReloj = new Timer(1000, new ActionListener() {
            private String ultimaFecha = "";
            
            @Override
            public void actionPerformed(ActionEvent e) {
                java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy - HH:mm:ss");
                String nuevaFecha = formato.format(new java.util.Date());
                
                // Solo actualizar si la fecha cambió (evita parpadeo)
                if (!nuevaFecha.equals(ultimaFecha)) {
                    ultimaFecha = nuevaFecha;
                    if (lblFechaHora != null) {
                        SwingUtilities.invokeLater(() -> {
                            lblFechaHora.setText(nuevaFecha);
                        });
                    }
                }
            }
        });
        timerReloj.start();
        // Actualizar inmediatamente
        actualizarFechaHora();
    }
    
    private void actualizarFechaHora() {
        if (lblFechaHora != null) {
            java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy - HH:mm:ss");
            lblFechaHora.setText(formato.format(new java.util.Date()));
        }
    }

    private void initComponents() {

        escritorio = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        menuSalir = new javax.swing.JMenuItem();
        menuOpciones = new javax.swing.JMenu();
        menuUsuarios = new javax.swing.JMenuItem();
        menuAutomoviles = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("IMCRUZ - Sistema de Gestión Automotriz");
        setIconImage(EstilosHelper.crearIconoColor(new Color(0, 85, 165), 32, 32).getImage());

        // Configurar escritorio con fondo personalizado
        escritorio = new JDesktopPane();
        escritorio.setLayout(null);
        
        // Aplicar fondo personalizado al escritorio
        JPanel fondoPanel = ImagenHelper.crearPanelConImagenFondo();
        fondoPanel.setBounds(0, 0, 2000, 2000);
        escritorio.add(fondoPanel, JLayeredPane.DEFAULT_LAYER);
        
        // Panel de bienvenida
        crearPanelBienvenida();
        
        // Crear barra de navegación superior
        crearBarraNavegacion();
        
        // Crear auto visual
        crearAutoVisual();

        // Configurar menú
        configurarMenu();
        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(escritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 1200, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(escritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
    }
    
    private void crearPanelBienvenida() {
        panelBienvenida = new JPanel();
        panelBienvenida.setOpaque(false);
        panelBienvenida.setLayout(new BorderLayout());
        
        // Panel del contenido principal
        JPanel panelContenido = new JPanel();
        panelContenido.setOpaque(false);
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBorder(BorderFactory.createEmptyBorder(80, 60, 40, 60));
        
        // Logo/Nombre de la empresa
        JLabel lblEmpresa = new JLabel("IMCRUZ");
        lblEmpresa.setFont(new Font("Segoe UI", Font.BOLD, 56));
        lblEmpresa.setForeground(new Color(255, 255, 255));
        lblEmpresa.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Título principal 
        lblTituloPrincipal = new JLabel("GESTIONA TU FLOTA");
        lblTituloPrincipal.setFont(new Font("Segoe UI", Font.BOLD, 42));
        lblTituloPrincipal.setForeground(Color.WHITE);
        lblTituloPrincipal.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Subtítulo
        lblSubtitulo = new JLabel("AUTOMOTRIZ CON ESTILO");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblSubtitulo.setForeground(new Color(100, 150, 255));
        lblSubtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Lema de la empresa
        JLabel lblLema = new JLabel("Tu confianza es nuestra fuerza");
        lblLema.setFont(new Font("Segoe UI", Font.ITALIC, 18));
        lblLema.setForeground(new Color(200, 220, 240));
        lblLema.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Descripción
        JLabel lblDescripcion = new JLabel("<html>Sistema profesional para la gestión<br>integral de vehículos y concesionarios</html>");
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblDescripcion.setForeground(new Color(220, 230, 240));
        lblDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Fecha y hora en card transparente
        JPanel cardHora = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fondo semi-transparente con borde redondeado
                g2d.setColor(new Color(0, 0, 0, 120)); // Negro semi-transparente
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Borde sutil
                g2d.setColor(new Color(255, 255, 255, 100)); // Blanco semi-transparente
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
            }
        };
        cardHora.setOpaque(false);
        cardHora.setLayout(new BorderLayout());
        cardHora.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        lblFechaHora = new JLabel("", SwingConstants.CENTER);
        lblFechaHora.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblFechaHora.setForeground(Color.WHITE);
        lblFechaHora.setOpaque(false);
        
        cardHora.add(lblFechaHora, BorderLayout.CENTER);
        cardHora.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardHora.setMaximumSize(new Dimension(400, 45));
        
        // Espaciado controlado para evitar superposición
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(lblEmpresa);
        panelContenido.add(Box.createVerticalStrut(5));
        panelContenido.add(lblLema);
        panelContenido.add(Box.createVerticalStrut(25));
        panelContenido.add(lblTituloPrincipal);
        panelContenido.add(Box.createVerticalStrut(8));
        panelContenido.add(lblSubtitulo);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(lblDescripcion);
        panelContenido.add(Box.createVerticalStrut(25));
        
        // Botón principal CTA (Call to Action)
        JButton btnComenzar = new JButton("COMENZAR AHORA");
        btnComenzar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnComenzar.setForeground(Color.WHITE);
        btnComenzar.setBackground(new Color(220, 50, 80));
        btnComenzar.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        btnComenzar.setFocusPainted(false);
        btnComenzar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnComenzar.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Tamaño fijo para evitar parpadeo
        Dimension tamanoBoton = new Dimension(200, 50);
        btnComenzar.setPreferredSize(tamanoBoton);
        btnComenzar.setMinimumSize(tamanoBoton);
        btnComenzar.setMaximumSize(tamanoBoton);
        btnComenzar.addActionListener(e -> mostrarMenuOpciones());
        
        // Efectos hover SIN cambio de tamaño
        btnComenzar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnComenzar.setBackground(new Color(200, 40, 70));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnComenzar.setBackground(new Color(220, 50, 80));
            }
        });
        
        panelContenido.add(btnComenzar);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(cardHora);  // Agregar la card en lugar de lblFechaHora directamente
        panelContenido.add(Box.createVerticalGlue()); // Empuja todo hacia arriba
        
        panelBienvenida.add(panelContenido, BorderLayout.WEST);
        
        // Hacer responsive - listener para redimensionamiento
        escritorio.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                redimensionarComponentes();
            }
        });
        
        escritorio.add(panelBienvenida, JLayeredPane.PALETTE_LAYER);
        redimensionarComponentes();
    }
    
    private void crearBarraNavegacion() {
        panelNavegacion = new JPanel();
        panelNavegacion.setOpaque(false);
        panelNavegacion.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 0));
        panelNavegacion.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        // Botones de navegación estilo web moderno
        String[] opciones = {"VEHÍCULOS", "GESTIÓN", "REPORTES", "CONFIGURACIÓN"};
        Color[] colores = {
            new Color(52, 152, 219),   // Azul
            new Color(46, 204, 113),   // Verde
            new Color(241, 196, 15),   // Amarillo
            new Color(155, 89, 182)    // Púrpura
        };
        
        for (int i = 0; i < opciones.length; i++) {
            JButton btn = crearBotonNavegacion(opciones[i], colores[i]);
            final int index = i;
            btn.addActionListener(e -> {
                switch(index) {
                    case 0: // VEHÍCULOS
                        abrirGestionAutomoviles();
                        break;
                    case 1: // GESTIÓN
                        abrirGestionUsuarios();
                        break;
                    case 2: // REPORTES
                        mostrarReportes();
                        break;
                    case 3: // CONFIGURACIÓN
                        mostrarConfiguracion();
                        break;
                }
            });
            panelNavegacion.add(btn);
        }
        
        escritorio.add(panelNavegacion, JLayeredPane.PALETTE_LAYER);
    }
    
    private void crearAutoVisual() {
        panelAutoVisual = ImagenHelper.crearAutoVisual(new Color(65, 140, 220));
        panelAutoVisual.setOpaque(false);
        
        // Agregar efecto de brillo
        ImagenHelper.aplicarEfectoBrillo(panelAutoVisual);
        
        escritorio.add(panelAutoVisual, JLayeredPane.PALETTE_LAYER);
    }
    
    private JButton crearBotonNavegacion(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Tamaño fijo para evitar parpadeo
        Dimension tamanoFijo = new Dimension(140, 50);
        boton.setPreferredSize(tamanoFijo);
        boton.setMinimumSize(tamanoFijo);
        boton.setMaximumSize(tamanoFijo);
        
        // Efectos hover SIN cambio de tamaño
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(color.brighter());
                // NO hay cambio de tamaño
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
                // NO hay cambio de tamaño
            }
        });
        
        return boton;
    }
    
    private void redimensionarComponentes() {
        if (escritorio.getWidth() > 0 && escritorio.getHeight() > 0) {
            // Redimensionar fondo
            Component fondo = escritorio.getComponentsInLayer(JLayeredPane.DEFAULT_LAYER)[0];
            fondo.setBounds(0, 0, escritorio.getWidth(), escritorio.getHeight());
            
            // Redimensionar panel de bienvenida
            panelBienvenida.setBounds(0, 0, escritorio.getWidth() * 2/3, escritorio.getHeight());
            
            // Redimensionar barra de navegación
            panelNavegacion.setBounds(0, escritorio.getHeight() - 100, escritorio.getWidth(), 80);
            
            // Redimensionar auto visual
            int autoWidth = 300;
            int autoHeight = 150;
            panelAutoVisual.setBounds(
                escritorio.getWidth() - autoWidth - 50, 
                escritorio.getHeight()/2 - autoHeight/2, 
                autoWidth, 
                autoHeight
            );
        }
    }
    
    private void mostrarMenuOpciones() {
        // Crear menú desplegable moderno
        JPopupMenu menuOpciones = new JPopupMenu();
        menuOpciones.setBackground(new Color(45, 55, 72));
        menuOpciones.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 140), 1));
        
        String[] opciones = {"🚗 Gestión de Vehículos", "👥 Gestión de Usuarios", "📊 Reportes", "⚙️ Configuración"};
        
        for (String opcion : opciones) {
            JMenuItem item = new JMenuItem(opcion);
            item.setForeground(Color.WHITE);
            item.setBackground(new Color(45, 55, 72));
            item.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            item.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            
            item.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    item.setBackground(new Color(60, 70, 87));
                }
                
                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    item.setBackground(new Color(45, 55, 72));
                }
            });
            
            item.addActionListener(e -> {
                if (opcion.contains("Vehículos")) abrirGestionAutomoviles();
                else if (opcion.contains("Usuarios")) abrirGestionUsuarios();
                else if (opcion.contains("Reportes")) mostrarReportes();
                else if (opcion.contains("Configuración")) mostrarConfiguracion();
            });
            
            menuOpciones.add(item);
        }
        
        // Mostrar el menú en el centro de la pantalla
        menuOpciones.show(escritorio, escritorio.getWidth()/2 - 100, escritorio.getHeight()/2);
    }
    
    // Métodos para los botones
    private void abrirGestionUsuarios() {
        try {
            // Cerrar ventanas abiertas
            for (JInternalFrame frame : escritorio.getAllFrames()) {
                frame.dispose();
            }
            
            // Ocultar panel de bienvenida y navegación
            ocultarElementosMenu();
            
            // Abrir gestión de usuarios
            UsuariosFrame usuarios = new UsuariosFrame();
            
            // IMPORTANTE: Inicializar el controlador
            new controlador.UsuariosController(usuarios);
            
            escritorio.add(usuarios);
            usuarios.setVisible(true);
            usuarios.setMaximum(true);
            
            // Agregar listener para cuando se cierre la ventana
            usuarios.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
                @Override
                public void internalFrameClosed(javax.swing.event.InternalFrameEvent e) {
                    mostrarElementosMenu();
                }
            });
            
            // Animación de entrada
            AnimacionHelper.fadeIn(usuarios, 500);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al abrir gestión de usuarios: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Para debug
        }
    }
    
    private void abrirGestionAutomoviles() {
        try {
            // Cerrar ventanas abiertas
            for (JInternalFrame frame : escritorio.getAllFrames()) {
                frame.dispose();
            }
            
            // Ocultar panel de bienvenida y navegación
            ocultarElementosMenu();
            
            // Abrir gestión de automóviles
            AutomovilesFrame automoviles = new AutomovilesFrame();
            
            // IMPORTANTE: Inicializar el controlador
            new controlador.AutomovilesController(automoviles);
            
            escritorio.add(automoviles);
            automoviles.setVisible(true);
            automoviles.setMaximum(true);
            
            // Agregar listener para cuando se cierre la ventana
            automoviles.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
                @Override
                public void internalFrameClosed(javax.swing.event.InternalFrameEvent e) {
                    mostrarElementosMenu();
                }
            });
            
            // Animación de entrada
            AnimacionHelper.fadeIn(automoviles, 500);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al abrir gestión de automóviles: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Para debug
        }
    }
    
    private void ocultarElementosMenu() {
        // Ocultar panel de bienvenida
        if (panelBienvenida != null) {
            panelBienvenida.setVisible(false);
        }
        
        // Ocultar barra de navegación
        if (panelNavegacion != null) {
            panelNavegacion.setVisible(false);
        }
        
        // Ocultar auto visual
        if (panelAutoVisual != null) {
            panelAutoVisual.setVisible(false);
        }
    }
    
    private void mostrarElementosMenu() {
        // Mostrar panel de bienvenida
        if (panelBienvenida != null) {
            panelBienvenida.setVisible(true);
        }
        
        // Mostrar barra de navegación
        if (panelNavegacion != null) {
            panelNavegacion.setVisible(true);
        }
        
        // Mostrar auto visual
        if (panelAutoVisual != null) {
            panelAutoVisual.setVisible(true);
        }
    }
    
    private void mostrarReportes() {
        // Ocultar elementos del menú
        ocultarElementosMenu();
        
        JOptionPane.showMessageDialog(this,
            "Módulo de reportes en desarrollo.\n\n" +
            "Próximamente podrás generar:\n" +
            "• Reportes de usuarios\n" +
            "• Reportes de automóviles\n" +
            "• Estadísticas del sistema",
            "📊 Reportes",
            JOptionPane.INFORMATION_MESSAGE);
            
        // Volver a mostrar elementos del menú
        mostrarElementosMenu();
    }
    
    private void mostrarConfiguracion() {
        // Ocultar elementos del menú
        ocultarElementosMenu();
        
        JOptionPane.showMessageDialog(this,
            "Configuración del sistema.\n\n" +
            "Opciones disponibles:\n" +
            "• Configuración de base de datos\n" +
            "• Preferencias de usuario\n" +
            "• Configuración de respaldos",
            "⚙️ Configuración",
            JOptionPane.INFORMATION_MESSAGE);
            
        // Volver a mostrar elementos del menú
        mostrarElementosMenu();
    }
    
    private void configurarMenu() {
        // Estilizar la barra de menú
        jMenuBar1.setBackground(EstilosHelper.GRIS_OSCURO);
        jMenuBar1.setBorder(BorderFactory.createEmptyBorder());
        
        // Menú Archivo
        menuArchivo.setText("📁 Archivo");
        menuArchivo.setForeground(EstilosHelper.BLANCO);

        menuSalir.setText("🚪 Salir");
        menuSalir.setIcon(EstilosHelper.crearIconoColor(EstilosHelper.ROJO_PELIGRO, 16, 16));
        menuSalir.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea salir del sistema?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            if (option == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        menuArchivo.add(menuSalir);
        jMenuBar1.add(menuArchivo);

        // Menú Opciones
        menuOpciones.setText("⚙️ Opciones");
        menuOpciones.setForeground(EstilosHelper.BLANCO);

        menuUsuarios.setText("👥 Gestión de Usuarios");
        menuUsuarios.setIcon(EstilosHelper.crearIconoColor(EstilosHelper.AZUL_PRINCIPAL, 16, 16));
        menuUsuarios.addActionListener(e -> abrirGestionUsuarios());
        menuOpciones.add(menuUsuarios);
        
        menuAutomoviles.setText("🚗 Gestión de Automóviles");
        menuAutomoviles.setIcon(EstilosHelper.crearIconoColor(EstilosHelper.VERDE_EXITO, 16, 16));
        menuAutomoviles.addActionListener(e -> abrirGestionAutomoviles());
        menuOpciones.add(menuAutomoviles);

        // Botón gestión de clientes
        JMenuItem menuClientes = new JMenuItem("🧑‍💼 Gestión de Clientes");
        menuClientes.setIcon(EstilosHelper.crearIconoColor(EstilosHelper.AZUL_PRINCIPAL, 16, 16));
        menuClientes.addActionListener(e -> abrirGestionClientes());
        menuOpciones.add(menuClientes);

        // Botón gestión de ventas
        JMenuItem menuVentas = new JMenuItem("💰 Gestión de Ventas");
        menuVentas.setIcon(EstilosHelper.crearIconoColor(EstilosHelper.VERDE_EXITO, 16, 16));
        menuVentas.addActionListener(e -> abrirGestionVentas());
        menuOpciones.add(menuVentas);
        
        jMenuBar1.add(menuOpciones);
    }

    public javax.swing.JMenuItem menuSalir;
    public javax.swing.JMenuItem menuUsuarios;
    public javax.swing.JMenuItem menuAutomoviles;
    private javax.swing.JMenu menuArchivo;
    private javax.swing.JMenu menuOpciones;
    private javax.swing.JMenuBar jMenuBar1;

    // Método para abrir gestión de clientes
    private void abrirGestionClientes() {
        try {
            for (JInternalFrame frame : escritorio.getAllFrames()) {
                frame.dispose();
            }
            ocultarElementosMenu();
            // Crear frame y controlador
            config.Conexion conexion = new config.Conexion();
            ClientesFrame clientes = new ClientesFrame(new controlador.ClientesController(new modelo.ClienteDAO(conexion.getConnection())));
            escritorio.add(clientes);
            clientes.setVisible(true);
            clientes.setMaximum(true);
            clientes.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
                @Override
                public void internalFrameClosed(javax.swing.event.InternalFrameEvent e) {
                    mostrarElementosMenu();
                }
            });
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al abrir gestión de clientes: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Método para abrir gestión de ventas
    private void abrirGestionVentas() {
        try {
            for (JInternalFrame frame : escritorio.getAllFrames()) {
                frame.dispose();
            }
            ocultarElementosMenu();
            VentasFrame ventas = new VentasFrame(new controlador.VentasController());
            escritorio.add(ventas);
            ventas.setVisible(true);
            ventas.setMaximum(true);
            ventas.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
                @Override
                public void internalFrameClosed(javax.swing.event.InternalFrameEvent e) {
                    mostrarElementosMenu();
                }
            });
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al abrir gestión de ventas: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
