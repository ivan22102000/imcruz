package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;

public class UsuariosFrame extends javax.swing.JInternalFrame {

    private JPanel panelFormulario;
    private JPanel panelTabla;
    private JLabel lblTitulo;
    private DefaultTableModel modeloTabla;

    public UsuariosFrame() {
        initComponents();
        
        // Aplicar animaciones
        SwingUtilities.invokeLater(() -> {
            AnimacionHelper.fadeIn(panelFormulario, 800);
            AnimacionHelper.slideFromTop(lblTitulo, 30, 600);
            AnimacionHelper.fadeIn(panelTabla, 1000);
        });
    }

    private void initComponents() {
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("👥 Gestión de Usuarios");
        setFrameIcon(EstilosHelper.crearIconoColor(EstilosHelper.AZUL_PRINCIPAL, 16, 16));
        
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(EstilosHelper.GRIS_CLARO);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        lblTitulo = new JLabel("GESTIÓN DE USUARIOS", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblTitulo, EstilosHelper.FUENTE_TITULO, EstilosHelper.AZUL_PRINCIPAL);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel del formulario
        crearPanelFormulario();
        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
        
        // Panel de la tabla
        crearPanelTabla();
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);
        
        setContentPane(panelPrincipal);
        pack();
        setMinimumSize(new Dimension(800, 600));
    }
    
    private void crearPanelFormulario() {
        panelFormulario = EstilosHelper.crearPanelConSombra();
        panelFormulario.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título del formulario
        JLabel lblTituloForm = new JLabel("📝 Nuevo Usuario");
        EstilosHelper.estilizarEtiqueta(lblTituloForm, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 6; gbc.insets = new Insets(10, 10, 20, 10);
        panelFormulario.add(lblTituloForm, gbc);
        
        // Campo Usuario
        gbc.gridwidth = 1; gbc.insets = new Insets(10, 10, 10, 5);
        JLabel lblUsuario = new JLabel("👤 Usuario:");
        EstilosHelper.estilizarEtiqueta(lblUsuario, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(lblUsuario, gbc);

        txtUsuario = new JTextField(15);
        EstilosHelper.estilizarCampoTexto(txtUsuario);
        txtUsuario.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST; gbc.insets = new Insets(10, 5, 10, 15);
        panelFormulario.add(txtUsuario, gbc);

        // Campo Contraseña
        JLabel lblClave = new JLabel("🔒 Contraseña:");
        EstilosHelper.estilizarEtiqueta(lblClave, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST; gbc.insets = new Insets(10, 10, 10, 5);
        panelFormulario.add(lblClave, gbc);

        txtClave = new JPasswordField(15);
        EstilosHelper.estilizarCampoPassword(txtClave);
        txtClave.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST; gbc.insets = new Insets(10, 5, 10, 20);
        panelFormulario.add(txtClave, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelBotones.setOpaque(false);
        
        btnAgregar = new JButton("➕ Agregar");
        EstilosHelper.estilizarBoton(btnAgregar, EstilosHelper.VERDE_EXITO, EstilosHelper.VERDE_HOVER);
        btnAgregar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnAgregar);

        btnEliminar = new JButton("🗑️ Eliminar");
        EstilosHelper.estilizarBoton(btnEliminar, EstilosHelper.ROJO_PELIGRO, EstilosHelper.ROJO_HOVER);
        btnEliminar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnEliminar);

        btnListar = new JButton("📋 Listar");
        EstilosHelper.estilizarBoton(btnListar, EstilosHelper.AZUL_PRINCIPAL, EstilosHelper.AZUL_HOVER);
        btnListar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnListar);
        
        gbc.gridx = 4; gbc.gridy = 1; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 20, 10, 10);
        panelFormulario.add(panelBotones, gbc);
    }
    
    private void crearPanelTabla() {
        panelTabla = EstilosHelper.crearPanelConSombra();
        panelTabla.setLayout(new BorderLayout());
        
        // Título de la tabla
        JLabel lblTituloTabla = new JLabel("📊 Lista de Usuarios Registrados");
        EstilosHelper.estilizarEtiqueta(lblTituloTabla, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        lblTituloTabla.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        panelTabla.add(lblTituloTabla, BorderLayout.NORTH);
        
        // Configurar tabla
        String[] columnas = {"ID", "Usuario", "Clave"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };
        
        tablaUsuarios = new JTable(modeloTabla);
        EstilosHelper.estilizarTabla(tablaUsuarios);
        
        // Configurar anchos de columnas
        tablaUsuarios.getColumnModel().getColumn(0).setPreferredWidth(80);
        tablaUsuarios.getColumnModel().getColumn(1).setPreferredWidth(200);
        tablaUsuarios.getColumnModel().getColumn(2).setPreferredWidth(150);
        
        JScrollPane scroll = new JScrollPane(tablaUsuarios);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(EstilosHelper.BLANCO);
        panelTabla.add(scroll, BorderLayout.CENTER);
        
        // Panel de información
        JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInfo.setOpaque(false);
        JLabel lblInfo = new JLabel("💡 Seleccione un usuario para editarlo o eliminarlo");
        EstilosHelper.estilizarEtiqueta(lblInfo, EstilosHelper.FUENTE_PEQUEÑA, EstilosHelper.GRIS_OSCURO);
        panelInfo.add(lblInfo);
        panelTabla.add(panelInfo, BorderLayout.SOUTH);
    }

    // Componentes accesibles para el controlador
    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnAgregar, btnEliminar, btnListar;
    public JTable tablaUsuarios;
}