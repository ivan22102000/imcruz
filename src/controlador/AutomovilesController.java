package controlador;

import modelo.Automovil;
import modelo.AutomovilDAO;
import vista.AutomovilesFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

/**
 * Controlador para la gestión de automóviles
 */
public class AutomovilesController implements ActionListener, MouseListener {
    
    private AutomovilesFrame vista;
    private AutomovilDAO dao;
    private DefaultTableModel modeloTabla;
    
    public AutomovilesController(AutomovilesFrame vista) {
        this.vista = vista;
        this.dao = new AutomovilDAO();
        this.modeloTabla = (DefaultTableModel) vista.tablaAutos.getModel();
        
        // Configurar eventos
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.tablaAutos.addMouseListener(this);
        
        // Cargar datos iniciales
        listarAutomoviles();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnAgregar) {
            agregarAutomovil();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminarAutomovil();
        } else if (e.getSource() == vista.btnBuscar) {
            buscarAutomoviles();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiarCampos();
        } else if (e.getSource() == vista.btnModificar) {
            modificarAutomovil();
        }
    }
    
    private void agregarAutomovil() {
        try {
            // Validar campos obligatorios
            if (vista.txtMarca.getText().trim().isEmpty() || 
                vista.txtModelo.getText().trim().isEmpty() ||
                vista.txtPlaca.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, 
                    "Por favor complete todos los campos obligatorios: Marca, Modelo y Placa",
                    "Campos requeridos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Validar que no exista la placa
            if (dao.placaExiste(vista.txtPlaca.getText().trim())) {
                JOptionPane.showMessageDialog(vista, 
                    "Ya existe un automóvil con esa placa",
                    "Placa duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Crear objeto automóvil
            Automovil auto = new Automovil();
            auto.setMarca(vista.txtMarca.getText().trim());
            auto.setModelo(vista.txtModelo.getText().trim());
            auto.setNumeroPlaca(vista.txtPlaca.getText().trim());
            auto.setColor((String) vista.cmbColor.getSelectedItem());
            auto.setTipoCombustible((String) vista.cmbCombustible.getSelectedItem());
            
            // Validar y asignar año
            try {
                int anio = (Integer) vista.spnAño.getValue();
                auto.setAño(anio);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vista, 
                    "El año debe ser un número válido",
                    "Error en año", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar y asignar precio
            try {
                double precio = Double.parseDouble(vista.txtPrecio.getText().trim());
                auto.setPrecio(precio);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, 
                    "El precio debe ser un número válido",
                    "Error en precio", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar y asignar descuento
            try {
                int descuento = (Integer) vista.spnDescuento.getValue();
                auto.setDescuento(descuento);
            } catch (Exception ex) {
                auto.setDescuento(0); // Descuento por defecto
            }
            
            // Verificar que el automóvil es válido
            if (!auto.esValido()) {
                JOptionPane.showMessageDialog(vista, 
                    "Por favor verifique que todos los datos sean válidos",
                    "Datos inválidos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Insertar en la base de datos
            if (dao.crear(auto)) {
                JOptionPane.showMessageDialog(vista, 
                    "Automóvil agregado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                listarAutomoviles();
            } else {
                JOptionPane.showMessageDialog(vista, 
                    "Error al agregar el automóvil",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, 
                "Error inesperado: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void eliminarAutomovil() {
        int filaSeleccionada = vista.tablaAutos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, 
                "Seleccione un automóvil de la tabla para eliminar",
                "Selección requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Obtener ID del automóvil seleccionado
        long id = (Long) modeloTabla.getValueAt(filaSeleccionada, 0);
        String marca = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        String modelo = (String) modeloTabla.getValueAt(filaSeleccionada, 2);
        
        // Confirmar eliminación
        int confirmar = JOptionPane.showConfirmDialog(vista, 
            "¿Está seguro de eliminar el automóvil " + marca + " " + modelo + "?",
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirmar == JOptionPane.YES_OPTION) {
            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(vista, 
                    "Automóvil eliminado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                listarAutomoviles();
            } else {
                JOptionPane.showMessageDialog(vista, 
                    "Error al eliminar el automóvil",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarAutomoviles() {
        String marca = vista.txtBuscarMarca.getText().trim();
        
        if (marca.isEmpty()) {
            listarAutomoviles(); // Si no hay criterio, mostrar todos
            return;
        }
        
        List<Automovil> automoviles = dao.buscarPorMarca(marca);
        actualizarTabla(automoviles);
        
        if (automoviles.isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                "No se encontraron automóviles con la marca: " + marca,
                "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void listarAutomoviles() {
        List<Automovil> automoviles = dao.listar();
        actualizarTabla(automoviles);
    }
    
    private void actualizarTabla(List<Automovil> automoviles) {
        // Limpiar tabla
        modeloTabla.setRowCount(0);
        
        // Agregar datos
        for (Automovil auto : automoviles) {
                Object[] fila = {
                    auto.getIdautomovil(),
                    auto.getMarca(),
                    auto.getModelo(),
                    auto.getAño(),
                    auto.getColor(),
                    String.format("Bs.%.2f", auto.getPrecio()), // Precio
                    auto.getTipoCombustible(), // Combustible
                    auto.getNumeroPlaca(), // Placa
                    auto.getDescuento() + "%", // Descuento
                    String.format("Bs.%.2f", auto.getPrecioConDescuento()) // Precio Final
                };
            modeloTabla.addRow(fila);
        }
    }
    
    private void limpiarCampos() {
        vista.txtMarca.setText("");
        vista.txtModelo.setText("");
        vista.spnAño.setValue(2024);
        vista.cmbColor.setSelectedIndex(0);
        vista.txtPlaca.setText("");
        vista.txtPrecio.setText("");
        vista.spnDescuento.setValue(0);
        vista.cmbCombustible.setSelectedIndex(0);
        vista.txtBuscarMarca.setText("");
        vista.txtBuscarModelo.setText("");
        
        // Limpiar selección de tabla
        vista.tablaAutos.clearSelection();
    }
    
    private void cargarDatosEnFormulario(Automovil auto) {
        vista.txtMarca.setText(auto.getMarca());
        vista.txtModelo.setText(auto.getModelo());
        vista.spnAño.setValue(auto.getAño());
        vista.cmbColor.setSelectedItem(auto.getColor());
        vista.txtPlaca.setText(auto.getNumeroPlaca());
        vista.txtPrecio.setText(String.valueOf(auto.getPrecio()));
        vista.spnDescuento.setValue(auto.getDescuento());
        vista.cmbCombustible.setSelectedItem(auto.getTipoCombustible());
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == vista.tablaAutos) {
            int filaSeleccionada = vista.tablaAutos.getSelectedRow();
            
            if (filaSeleccionada != -1) {
                try {
                    // Obtener ID del automóvil seleccionado
                    long id = (Long) modeloTabla.getValueAt(filaSeleccionada, 0);
                    
                    // Buscar automóvil completo por ID
                    Automovil auto = dao.buscarPorId(id);
                    
                    if (auto != null) {
                        cargarDatosEnFormulario(auto);
                    }
                    
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista, 
                        "Error al cargar datos del automóvil: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        // No implementado
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        // No implementado
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {
        // No implementado
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        // No implementado
    }
    
    private void modificarAutomovil() {
        int filaSeleccionada = vista.tablaAutos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, 
                "Seleccione un automóvil de la tabla para modificar",
                "Selección requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Obtener ID del automóvil seleccionado
            long id = (Long) modeloTabla.getValueAt(filaSeleccionada, 0);
            
            // Validar campos obligatorios
            if (vista.txtMarca.getText().trim().isEmpty() || 
                vista.txtModelo.getText().trim().isEmpty() ||
                vista.txtPlaca.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, 
                    "Por favor complete todos los campos obligatorios: Marca, Modelo y Placa",
                    "Campos requeridos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Crear objeto automóvil con ID
            Automovil auto = new Automovil();
            auto.setIdautomovil(id);
            auto.setMarca(vista.txtMarca.getText().trim());
            auto.setModelo(vista.txtModelo.getText().trim());
            auto.setNumeroPlaca(vista.txtPlaca.getText().trim());
            auto.setColor((String) vista.cmbColor.getSelectedItem());
            auto.setTipoCombustible((String) vista.cmbCombustible.getSelectedItem());
            
            // Validar y asignar año
            int anio = (Integer) vista.spnAño.getValue();
            auto.setAño(anio);
            
            // Validar y asignar precio
            try {
                double precio = Double.parseDouble(vista.txtPrecio.getText().trim());
                auto.setPrecio(precio);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, 
                    "El precio debe ser un número válido",
                    "Error en precio", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Asignar descuento
            int descuento = (Integer) vista.spnDescuento.getValue();
            auto.setDescuento(descuento);
            
            // Actualizar en la base de datos
            if (dao.actualizar(auto)) {
                JOptionPane.showMessageDialog(vista, 
                    "Automóvil modificado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarAutomoviles();
            } else {
                JOptionPane.showMessageDialog(vista, 
                    "Error al modificar el automóvil",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, 
                "Error inesperado: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
