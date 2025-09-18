package modelo;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de automóviles
 */
public class AutomovilDAO {
    private Conexion conexion;
    
    public AutomovilDAO() {
        this.conexion = new Conexion();
    }
    
    /**
     * Crear un nuevo automóvil
     */
    public boolean crear(Automovil auto) {
        String sql = "INSERT INTO automovil (marca, modelo, año, color, precio, tipoCombustible, numeroPlaca, descuento) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, auto.getMarca());
            ps.setString(2, auto.getModelo());
            ps.setInt(3, auto.getAño());
            ps.setString(4, auto.getColor());
            ps.setDouble(5, auto.getPrecio());
            ps.setString(6, auto.getTipoCombustible());
            ps.setString(7, auto.getNumeroPlaca());
            ps.setInt(8, auto.getDescuento());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al crear automóvil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener todos los automóviles
     */
    public List<Automovil> listar() {
        List<Automovil> lista = new ArrayList<>();
        String sql = "SELECT * FROM automovil ORDER BY idautomovil";
        
        try (Connection cn = conexion.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Automovil auto = new Automovil();
                auto.setIdautomovil(rs.getLong("idautomovil"));
                auto.setMarca(rs.getString("marca"));
                auto.setModelo(rs.getString("modelo"));
                auto.setAño(rs.getInt("año"));
                auto.setColor(rs.getString("color"));
                auto.setPrecio(rs.getDouble("precio"));
                auto.setTipoCombustible(rs.getString("tipoCombustible"));
                auto.setNumeroPlaca(rs.getString("numeroPlaca"));
                auto.setDescuento(rs.getInt("descuento"));
                
                lista.add(auto);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al listar automóviles: " + e.getMessage());
        }
        
        return lista;
    }
    
    /**
     * Buscar automóvil por ID
     */
    public Automovil buscarPorId(long id) {
        String sql = "SELECT * FROM automovil WHERE idautomovil = ?";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setLong(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Automovil auto = new Automovil();
                    auto.setIdautomovil(rs.getLong("idautomovil"));
                    auto.setMarca(rs.getString("marca"));
                    auto.setModelo(rs.getString("modelo"));
                    auto.setAño(rs.getInt("año"));
                    auto.setColor(rs.getString("color"));
                    auto.setPrecio(rs.getDouble("precio"));
                    auto.setTipoCombustible(rs.getString("tipoCombustible"));
                    auto.setNumeroPlaca(rs.getString("numeroPlaca"));
                    auto.setDescuento(rs.getInt("descuento"));
                    
                    return auto;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error al buscar automóvil: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Actualizar automóvil
     */
    public boolean actualizar(Automovil auto) {
        String sql = "UPDATE automovil SET marca=?, modelo=?, año=?, color=?, precio=?, tipoCombustible=?, numeroPlaca=?, descuento=? WHERE idautomovil=?";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, auto.getMarca());
            ps.setString(2, auto.getModelo());
            ps.setInt(3, auto.getAño());
            ps.setString(4, auto.getColor());
            ps.setDouble(5, auto.getPrecio());
            ps.setString(6, auto.getTipoCombustible());
            ps.setString(7, auto.getNumeroPlaca());
            ps.setInt(8, auto.getDescuento());
            ps.setLong(9, auto.getIdautomovil());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar automóvil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar automóvil
     */
    public boolean eliminar(long id) {
        String sql = "DELETE FROM automovil WHERE idautomovil = ?";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar automóvil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Buscar automóviles por marca
     */
    public List<Automovil> buscarPorMarca(String marca) {
        List<Automovil> lista = new ArrayList<>();
        String sql = "SELECT * FROM automovil WHERE marca LIKE ? ORDER BY modelo";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + marca + "%");
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Automovil auto = new Automovil();
                    auto.setIdautomovil(rs.getLong("idautomovil"));
                    auto.setMarca(rs.getString("marca"));
                    auto.setModelo(rs.getString("modelo"));
                    auto.setAño(rs.getInt("año"));
                    auto.setColor(rs.getString("color"));
                    auto.setPrecio(rs.getDouble("precio"));
                    auto.setTipoCombustible(rs.getString("tipoCombustible"));
                    auto.setNumeroPlaca(rs.getString("numeroPlaca"));
                    auto.setDescuento(rs.getInt("descuento"));
                    
                    lista.add(auto);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error al buscar por marca: " + e.getMessage());
        }
        
        return lista;
    }
    
    /**
     * Verificar si una placa ya existe
     */
    public boolean placaExiste(String placa) {
        String sql = "SELECT COUNT(*) FROM automovil WHERE numeroPlaca = ?";
        
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, placa);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error al verificar placa: " + e.getMessage());
        }
        
        return false;
    }
}
