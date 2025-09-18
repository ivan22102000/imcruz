package modelo;

import java.sql.*;
import java.util.*;

public class VentaDAO {
    private Connection conn;

    public VentaDAO(Connection conn) {
        this.conn = conn;
    }

    public void crear(Venta v) throws SQLException {
        String sql = "INSERT INTO venta (cliente_id, automovil_id, fecha, monto, metodo_pago) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, v.getClienteId());
        ps.setLong(2, v.getAutomovilId());
        ps.setString(3, v.getFecha());
        ps.setDouble(4, v.getMonto());
        ps.setString(5, v.getMetodoPago());
        ps.executeUpdate();
    }

    public List<Map<String, Object>> listar() throws SQLException {
        List<Map<String, Object>> lista = new ArrayList<>();
        String sql = "SELECT v.id, c.nombre AS cliente_nombre, c.apellido AS cliente_apellido, " +
                     "a.marca AS automovil_marca, a.modelo AS automovil_modelo, v.fecha, v.monto, v.metodo_pago " +
                     "FROM venta v " +
                     "JOIN cliente c ON v.cliente_id = c.id " +
                     "JOIN automovil a ON v.automovil_id = a.idautomovil";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Map<String, Object> venta = new HashMap<>();
            venta.put("id", rs.getInt("id"));
            venta.put("cliente_nombre", rs.getString("cliente_nombre"));
            venta.put("cliente_apellido", rs.getString("cliente_apellido"));
            venta.put("automovil_marca", rs.getString("automovil_marca"));
            venta.put("automovil_modelo", rs.getString("automovil_modelo"));
            venta.put("fecha", rs.getString("fecha"));
            venta.put("monto", rs.getDouble("monto"));
            venta.put("metodo_pago", rs.getString("metodo_pago"));
            lista.add(venta);
        }
        return lista;
    }

    public void actualizar(Venta v) throws SQLException {
        String sql = "UPDATE venta SET cliente_id=?, automovil_id=?, fecha=?, monto=?, metodo_pago=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, v.getClienteId());
        ps.setLong(2, v.getAutomovilId());
        ps.setString(3, v.getFecha());
        ps.setDouble(4, v.getMonto());
        ps.setString(5, v.getMetodoPago());
        ps.setInt(6, v.getId());
        ps.executeUpdate();
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM venta WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
