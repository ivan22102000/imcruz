package modelo;

import java.sql.*;
import java.util.*;

public class ClienteDAO {
    private Connection conn;

    public ClienteDAO(Connection conn) {
        this.conn = conn;
    }

    public void crear(Cliente c) throws SQLException {
        String sql = "INSERT INTO cliente (nombre, apellido, direccion, genero, edad, celular, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, c.getNombre());
        ps.setString(2, c.getApellido());
        ps.setString(3, c.getDireccion());
        ps.setString(4, c.getGenero());
        ps.setInt(5, c.getEdad());
        ps.setString(6, c.getCelular());
        ps.setString(7, c.getEmail());
        ps.executeUpdate();
    }

    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Cliente c = new Cliente();
            c.setId(rs.getInt("id"));
            c.setNombre(rs.getString("nombre"));
            c.setApellido(rs.getString("apellido"));
            c.setDireccion(rs.getString("direccion"));
            c.setGenero(rs.getString("genero"));
            c.setEdad(rs.getInt("edad"));
            c.setCelular(rs.getString("celular"));
            c.setEmail(rs.getString("email"));
            lista.add(c);
        }
        return lista;
    }

    public void actualizar(Cliente c) throws SQLException {
        String sql = "UPDATE cliente SET nombre=?, apellido=?, direccion=?, genero=?, edad=?, celular=?, email=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, c.getNombre());
        ps.setString(2, c.getApellido());
        ps.setString(3, c.getDireccion());
        ps.setString(4, c.getGenero());
        ps.setInt(5, c.getEdad());
        ps.setString(6, c.getCelular());
        ps.setString(7, c.getEmail());
        ps.setInt(8, c.getId());
        ps.executeUpdate();
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
