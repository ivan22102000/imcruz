package test;

import config.Conexion;
import java.sql.*;

public class TestConexion {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE CONEXIÓN A BASE DE DATOS ===");
        
        Conexion cn = new Conexion();
        try {
            Connection con = cn.getConnection();
            if (con != null) {
                System.out.println("✅ Conexión exitosa a la base de datos");
                
                // Verificar tablas existentes
                DatabaseMetaData metaData = con.getMetaData();
                ResultSet tables = metaData.getTables("sistema_login", null, "%", new String[]{"TABLE"});
                
                System.out.println("\n📊 Tablas encontradas:");
                boolean hayTablas = false;
                while (tables.next()) {
                    String tableName = tables.getString("TABLE_NAME");
                    System.out.println("  - " + tableName);
                    hayTablas = true;
                }
                
                if (!hayTablas) {
                    System.out.println("  ⚠️ No se encontraron tablas");
                }
                
                // Verificar tabla usuarios
                try {
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM usuarios");
                    if (rs.next()) {
                        int count = rs.getInt(1);
                        System.out.println("\n👤 Usuarios en la tabla: " + count);
                    }
                } catch (SQLException e) {
                    System.out.println("\n❌ Error al acceder a tabla usuarios: " + e.getMessage());
                }
                
                // Verificar tabla automovil
                try {
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM automovil");
                    if (rs.next()) {
                        int count = rs.getInt(1);
                        System.out.println("🚗 Automóviles en la tabla: " + count);
                    }
                } catch (SQLException e) {
                    System.out.println("❌ Error al acceder a tabla automovil: " + e.getMessage());
                }
                
                con.close();
            } else {
                System.out.println("❌ No se pudo establecer la conexión");
            }
        } catch (Exception e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }
}