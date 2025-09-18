package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import recursos.EstilosHelper;
import recursos.AnimacionHelper;
import recursos.ComponentesPersonalizados;
import modelo.Automovil;

/**
 * Ventana moderna para gestión de automóviles
 */
public class AutomovilesFrame extends javax.swing.JInternalFrame {

    private JPanel panelFormulario;
    private JPanel panelTabla;
    private JPanel panelBusqueda;
    private JLabel lblTitulo;
    private DefaultTableModel modeloTabla;
    
    // Campos del formulario (públicos para el controlador)
    public JTextField txtMarca;
    public JTextField txtModelo;
    public JSpinner spnAño;
    public JComboBox<String> cmbColor;
    public JTextField txtPrecio;
    public JComboBox<String> cmbCombustible;
    public JTextField txtPlaca;
    public JSpinner spnDescuento;
    
    // Campos de búsqueda (públicos para el controlador)
    public JTextField txtBuscarMarca;
    public JTextField txtBuscarModelo;
    
    // Tabla
    public JTable tablaAutos;
    
    // Botones
    public JButton btnAgregar, btnModificar, btnEliminar, btnLimpiar, btnBuscar;

    public AutomovilesFrame() {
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
        setTitle("🚗 Gestión de Automóviles");
        setFrameIcon(EstilosHelper.crearIconoColor(EstilosHelper.AZUL_PRINCIPAL, 16, 16));
        
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(EstilosHelper.GRIS_CLARO);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        lblTitulo = new JLabel("🚗 GESTIÓN DE AUTOMÓVILES", SwingConstants.CENTER);
        EstilosHelper.estilizarEtiqueta(lblTitulo, EstilosHelper.FUENTE_TITULO, EstilosHelper.AZUL_PRINCIPAL);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel superior con formulario y búsqueda
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setOpaque(false);
        
        // Panel del formulario
        crearPanelFormulario();
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        
        // Panel de búsqueda
        crearPanelBusqueda();
        panelSuperior.add(panelBusqueda, BorderLayout.EAST);
        
        panelPrincipal.add(panelSuperior, BorderLayout.CENTER);
        
        // Panel de la tabla
        crearPanelTabla();
        panelPrincipal.add(panelTabla, BorderLayout.SOUTH);
        
        setContentPane(panelPrincipal);
        pack();
        setMinimumSize(new Dimension(1000, 700));
    }
    
    private void crearPanelFormulario() {
        panelFormulario = EstilosHelper.crearPanelConSombra();
        panelFormulario.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        
        // Título del formulario
        JLabel lblTituloForm = new JLabel("📝 Datos del Automóvil");
        EstilosHelper.estilizarEtiqueta(lblTituloForm, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4; gbc.insets = new Insets(10, 10, 20, 10);
        panelFormulario.add(lblTituloForm, gbc);
        
        gbc.gridwidth = 1; gbc.insets = new Insets(8, 8, 8, 8);
        
        // Primera fila: Marca y Modelo
        JLabel lblMarca = new JLabel("🏷️ Marca:");
        EstilosHelper.estilizarEtiqueta(lblMarca, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(lblMarca, gbc);

        txtMarca = new JTextField(12);
        EstilosHelper.estilizarCampoTexto(txtMarca);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtMarca, gbc);

        JLabel lblModelo = new JLabel("🚙 Modelo:");
        EstilosHelper.estilizarEtiqueta(lblModelo, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        panelFormulario.add(lblModelo, gbc);

        txtModelo = new JTextField(12);
        EstilosHelper.estilizarCampoTexto(txtModelo);
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtModelo, gbc);

        // Segunda fila: Año y Color
        JLabel lblAño = new JLabel("📅 Año:");
        EstilosHelper.estilizarEtiqueta(lblAño, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        panelFormulario.add(lblAño, gbc);

        spnAño = new JSpinner(new SpinnerNumberModel(2023, 1990, 2030, 1));
        spnAño.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(spnAño, gbc);

        JLabel lblColor = new JLabel("🎨 Color:");
        EstilosHelper.estilizarEtiqueta(lblColor, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(lblColor, gbc);

        String[] colores = {"Blanco", "Negro", "Gris", "Rojo", "Azul", "Verde", "Amarillo", "Naranja", "Morado"};
        cmbColor = new JComboBox<>(colores);
        cmbColor.setPreferredSize(new Dimension(120, 35));
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(cmbColor, gbc);

        // Tercera fila: Precio y Combustible
        JLabel lblPrecio = new JLabel("💰 Precio:");
        EstilosHelper.estilizarEtiqueta(lblPrecio, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(lblPrecio, gbc);

        txtPrecio = new JTextField(12);
        EstilosHelper.estilizarCampoTexto(txtPrecio);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtPrecio, gbc);

        JLabel lblCombustible = new JLabel("⛽ Combustible:");
        EstilosHelper.estilizarEtiqueta(lblCombustible, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        panelFormulario.add(lblCombustible, gbc);

        String[] combustibles = {"Gasolina", "Diésel", "Híbrido", "Eléctrico", "GLP"};
        cmbCombustible = new JComboBox<>(combustibles);
        cmbCombustible.setPreferredSize(new Dimension(120, 35));
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(cmbCombustible, gbc);

        // Cuarta fila: Placa y Descuento
        JLabel lblPlaca = new JLabel("🔢 Placa:");
        EstilosHelper.estilizarEtiqueta(lblPlaca, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        panelFormulario.add(lblPlaca, gbc);

        txtPlaca = new JTextField(12);
        EstilosHelper.estilizarCampoTexto(txtPlaca);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtPlaca, gbc);

        JLabel lblDescuento = new JLabel("🏷️ Descuento (%):");
        EstilosHelper.estilizarEtiqueta(lblDescuento, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 2; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        panelFormulario.add(lblDescuento, gbc);

        spnDescuento = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spnDescuento.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        panelFormulario.add(spnDescuento, gbc);

        // Quinta fila: Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setOpaque(false);
        
        btnAgregar = new JButton("➕ Agregar");
        EstilosHelper.estilizarBoton(btnAgregar, EstilosHelper.VERDE_EXITO, EstilosHelper.VERDE_HOVER);
        btnAgregar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnAgregar);

        btnModificar = new JButton("✏️ Modificar");
        EstilosHelper.estilizarBoton(btnModificar, EstilosHelper.AZUL_PRINCIPAL, EstilosHelper.AZUL_HOVER);
        btnModificar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnModificar);

        btnEliminar = new JButton("🗑️ Eliminar");
        EstilosHelper.estilizarBoton(btnEliminar, EstilosHelper.ROJO_PELIGRO, EstilosHelper.ROJO_HOVER);
        btnEliminar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnEliminar);

        btnLimpiar = new JButton("🧹 Limpiar");
        EstilosHelper.estilizarBoton(btnLimpiar, EstilosHelper.GRIS_OSCURO, new Color(70, 90, 120));
        btnLimpiar.setPreferredSize(new Dimension(120, 35));
        panelBotones.add(btnLimpiar);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 4; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(15, 10, 10, 10);
        panelFormulario.add(panelBotones, gbc);
    }
    
    private void crearPanelBusqueda() {
        panelBusqueda = EstilosHelper.crearPanelConSombra();
        panelBusqueda.setLayout(new GridBagLayout());
        panelBusqueda.setPreferredSize(new Dimension(250, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        JLabel lblTituloBusq = new JLabel("🔍 Búsqueda Rápida");
        EstilosHelper.estilizarEtiqueta(lblTituloBusq, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panelBusqueda.add(lblTituloBusq, gbc);
        
        gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.WEST;
        
        // Buscar por marca
        JLabel lblBuscarMarca = new JLabel("Marca:");
        EstilosHelper.estilizarEtiqueta(lblBuscarMarca, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 1;
        panelBusqueda.add(lblBuscarMarca, gbc);
        
        txtBuscarMarca = new JTextField(15);
        EstilosHelper.estilizarCampoTexto(txtBuscarMarca);
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelBusqueda.add(txtBuscarMarca, gbc);
        
        // Buscar por modelo
        JLabel lblBuscarModelo = new JLabel("Modelo:");
        EstilosHelper.estilizarEtiqueta(lblBuscarModelo, EstilosHelper.FUENTE_NORMAL, EstilosHelper.NEGRO_TEXTO);
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        panelBusqueda.add(lblBuscarModelo, gbc);
        
        txtBuscarModelo = new JTextField(15);
        EstilosHelper.estilizarCampoTexto(txtBuscarModelo);
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelBusqueda.add(txtBuscarModelo, gbc);
        
        // Botón buscar
        btnBuscar = new JButton("🔍 Buscar");
        EstilosHelper.estilizarBoton(btnBuscar, EstilosHelper.AZUL_PRINCIPAL, EstilosHelper.AZUL_HOVER);
        btnBuscar.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 0; gbc.gridy = 5; gbc.insets = new Insets(20, 10, 10, 10);
        panelBusqueda.add(btnBuscar, gbc);
    }
    
    private void crearPanelTabla() {
        panelTabla = EstilosHelper.crearPanelConSombra();
        panelTabla.setLayout(new BorderLayout());
        panelTabla.setPreferredSize(new Dimension(0, 250));
        
        // Título de la tabla
        JLabel lblTituloTabla = new JLabel("📊 Inventario de Automóviles");
        EstilosHelper.estilizarEtiqueta(lblTituloTabla, EstilosHelper.FUENTE_SUBTITULO, EstilosHelper.GRIS_OSCURO);
        lblTituloTabla.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        panelTabla.add(lblTituloTabla, BorderLayout.NORTH);
        
        // Configurar tabla
        String[] columnas = {"ID", "Marca", "Modelo", "Año", "Color", "Precio", "Combustible", "Placa", "Descuento (%)", "Precio Final"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaAutos = new JTable(modeloTabla);
        EstilosHelper.estilizarTabla(tablaAutos);
        
        // Configurar anchos de columnas
        tablaAutos.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        tablaAutos.getColumnModel().getColumn(1).setPreferredWidth(100); // Marca
        tablaAutos.getColumnModel().getColumn(2).setPreferredWidth(100); // Modelo
        tablaAutos.getColumnModel().getColumn(3).setPreferredWidth(60);  // Año
        tablaAutos.getColumnModel().getColumn(4).setPreferredWidth(80);  // Color
        tablaAutos.getColumnModel().getColumn(5).setPreferredWidth(100); // Precio
        tablaAutos.getColumnModel().getColumn(6).setPreferredWidth(90);  // Combustible
        tablaAutos.getColumnModel().getColumn(7).setPreferredWidth(80);  // Placa
        tablaAutos.getColumnModel().getColumn(8).setPreferredWidth(80);  // Descuento
        tablaAutos.getColumnModel().getColumn(9).setPreferredWidth(100); // Precio Final
        
        JScrollPane scroll = new JScrollPane(tablaAutos);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(EstilosHelper.BLANCO);
        panelTabla.add(scroll, BorderLayout.CENTER);
        
        // Panel de información
        JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInfo.setOpaque(false);
        JLabel lblInfo = new JLabel("💡 Haz doble clic en un registro para editarlo");
        EstilosHelper.estilizarEtiqueta(lblInfo, EstilosHelper.FUENTE_PEQUEÑA, EstilosHelper.GRIS_OSCURO);
        panelInfo.add(lblInfo);
        panelTabla.add(panelInfo, BorderLayout.SOUTH);
    }
    
    // Métodos para acceder a los campos desde el controlador
    public String getMarca() { return txtMarca.getText().trim(); }
    public void setMarca(String marca) { txtMarca.setText(marca); }
    
    public String getModelo() { return txtModelo.getText().trim(); }
    public void setModelo(String modelo) { txtModelo.setText(modelo); }
    
    public int getAño() { return (Integer) spnAño.getValue(); }
    public void setAño(int año) { spnAño.setValue(año); }
    
    public String getColor() { return (String) cmbColor.getSelectedItem(); }
    public void setColor(String color) { cmbColor.setSelectedItem(color); }
    
    public double getPrecio() { 
        try {
            return Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    public void setPrecio(double precio) { txtPrecio.setText(String.valueOf(precio)); }
    
    public String getCombustible() { return (String) cmbCombustible.getSelectedItem(); }
    public void setCombustible(String combustible) { cmbCombustible.setSelectedItem(combustible); }
    
    public String getPlaca() { return txtPlaca.getText().trim().toUpperCase(); }
    public void setPlaca(String placa) { txtPlaca.setText(placa); }
    
    public int getDescuento() { return (Integer) spnDescuento.getValue(); }
    public void setDescuento(int descuento) { spnDescuento.setValue(descuento); }
    
    public void limpiarCampos() {
        txtMarca.setText("");
        txtModelo.setText("");
        spnAño.setValue(2023);
        cmbColor.setSelectedIndex(0);
        txtPrecio.setText("");
        cmbCombustible.setSelectedIndex(0);
        txtPlaca.setText("");
        spnDescuento.setValue(0);
    }
    
    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
    
    public int getFilaSeleccionada() {
        return tablaAutos.getSelectedRow();
    }
}
