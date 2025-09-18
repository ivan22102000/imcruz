
package controlador;

import modelo.Venta;
import modelo.VentaDAO;
import config.Conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

public class VentasController {
    private VentaDAO ventaDAO;

    public VentasController() {
        Connection conn = new Conexion().getConnection();
        ventaDAO = new VentaDAO(conn);
    }

    public void agregarVenta(int idCliente, long idAutomovil, String fecha, double monto, String metodoPago) {
        Venta venta = new Venta();
        venta.setClienteId(idCliente);
        venta.setAutomovilId(idAutomovil);
        venta.setFecha(fecha);
        venta.setMonto(monto);
        venta.setMetodoPago(metodoPago);
        try {
            ventaDAO.crear(venta);
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar venta: " + e.getMessage());
        }
    }

    public List<Map<String, Object>> obtenerVentas() {
        try {
            return ventaDAO.listar();
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener ventas: " + e.getMessage());
        }
    }

    public void modificarVenta(int id, int idCliente, long idAutomovil, String fecha, double monto, String metodoPago) {
        Venta venta = new Venta();
        venta.setId(id);
        venta.setClienteId(idCliente);
        venta.setAutomovilId(idAutomovil);
        venta.setFecha(fecha);
        venta.setMonto(monto);
        venta.setMetodoPago(metodoPago);
        try {
            ventaDAO.actualizar(venta);
        } catch (SQLException e) {
            throw new RuntimeException("Error al modificar venta: " + e.getMessage());
        }
    }

    public void eliminarVenta(int id) {
        try {
            ventaDAO.eliminar(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar venta: " + e.getMessage());
        }
    }
}
