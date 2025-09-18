package modelo;
import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;

    // Validación de login
    public boolean validarUsuario(String usuario, String clave) {
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND clave=?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, clave);
            rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Error en validarUsuario: " + e.getMessage());
        }
        return false;
    }

    // Listar todos los usuarios
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setClave(rs.getString("clave"));
                lista.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error en listar: " + e.getMessage());
        }
        return lista;
    }

    // Agregar usuario
    public boolean agregar(Usuario u) {
        String sql = "INSERT INTO usuarios (usuario, clave) VALUES (?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getClave());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error en agregar: " + e.getMessage());
        }
        return false;
    }

    // Eliminar usuario por id
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id=?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error en eliminar: " + e.getMessage());
        }
        return false;
    }
}
