# Implementación de Gestión de Ventas (MVC)

---

## 1. MODELO: src/modelo/Venta.java
```java
public class Venta {
    private int id;
    private int idCliente;
    private int idAutomovil;
    private String fecha;
    private double monto;
    private String metodoPago;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public int getIdAutomovil() { return idAutomovil; }
    public void setIdAutomovil(int idAutomovil) { this.idAutomovil = idAutomovil; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}
```

---

## 2. DAO: src/modelo/VentaDAO.java
```java
import java.sql.*;
import java.util.*;

public class VentaDAO {
    private Connection conn;

    public VentaDAO(Connection conn) {
        this.conn = conn;
    }

    public void crear(Venta v) throws SQLException {
        String sql = "INSERT INTO venta (idCliente, idAutomovil, fecha, monto, metodoPago) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, v.getIdCliente());
        ps.setInt(2, v.getIdAutomovil());
        ps.setString(3, v.getFecha());
        ps.setDouble(4, v.getMonto());
        ps.setString(5, v.getMetodoPago());
        ps.executeUpdate();
    }

    public List<Venta> listar() throws SQLException {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM venta";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Venta v = new Venta();
            v.setId(rs.getInt("id"));
            v.setIdCliente(rs.getInt("idCliente"));
            v.setIdAutomovil(rs.getInt("idAutomovil"));
            v.setFecha(rs.getString("fecha"));
            v.setMonto(rs.getDouble("monto"));
            v.setMetodoPago(rs.getString("metodoPago"));
            lista.add(v);
        }
        return lista;
    }

    public void actualizar(Venta v) throws SQLException {
        String sql = "UPDATE venta SET idCliente=?, idAutomovil=?, fecha=?, monto=?, metodoPago=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, v.getIdCliente());
        ps.setInt(2, v.getIdAutomovil());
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
```

---

## 3. CONTROLADOR: src/controlador/VentasController.java
```java
import java.util.List;

public class VentasController {
    private VentaDAO dao;

    public VentasController(VentaDAO dao) {
        this.dao = dao;
    }

    public void agregarVenta(int idCliente, int idAutomovil, String fecha, double monto, String metodoPago) throws Exception {
        Venta v = new Venta();
        v.setIdCliente(idCliente);
        v.setIdAutomovil(idAutomovil);
        v.setFecha(fecha);
        v.setMonto(monto);
        v.setMetodoPago(metodoPago);
        dao.crear(v);
    }

    public List<Venta> obtenerVentas() throws Exception {
        return dao.listar();
    }

    public void modificarVenta(int id, int idCliente, int idAutomovil, String fecha, double monto, String metodoPago) throws Exception {
        Venta v = new Venta();
        v.setId(id);
        v.setIdCliente(idCliente);
        v.setIdAutomovil(idAutomovil);
        v.setFecha(fecha);
        v.setMonto(monto);
        v.setMetodoPago(metodoPago);
        dao.actualizar(v);
    }

    public void eliminarVenta(int id) throws Exception {
        dao.eliminar(id);
    }
}
```

---

## 4. VISTA: src/vista/VentasFrame.java
```java
import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class VentasFrame extends JFrame {
    private VentasController controller;
    private JTextField txtId, txtIdCliente, txtIdAutomovil, txtFecha, txtMonto, txtMetodoPago;
    private JButton btnGuardar, btnListar, btnModificar, btnEliminar;
    private JTextArea areaVentas;

    public VentasFrame(VentasController controller) {
        this.controller = controller;
        setTitle("Gestión de Ventas");
        setSize(500, 500);
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(100, 20, 200, 25);
        add(txtId);

        JLabel lblIdCliente = new JLabel("ID Cliente:");
        lblIdCliente.setBounds(20, 60, 80, 25);
        add(lblIdCliente);

        txtIdCliente = new JTextField();
        txtIdCliente.setBounds(100, 60, 200, 25);
        add(txtIdCliente);

        JLabel lblIdAutomovil = new JLabel("ID Automóvil:");
        lblIdAutomovil.setBounds(20, 100, 80, 25);
        add(lblIdAutomovil);

        txtIdAutomovil = new JTextField();
        txtIdAutomovil.setBounds(100, 100, 200, 25);
        add(txtIdAutomovil);

        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(20, 140, 80, 25);
        add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(100, 140, 200, 25);
        add(txtFecha);

        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setBounds(20, 180, 80, 25);
        add(lblMonto);

        txtMonto = new JTextField();
        txtMonto.setBounds(100, 180, 200, 25);
        add(txtMonto);

        JLabel lblMetodoPago = new JLabel("Método Pago:");
        lblMetodoPago.setBounds(20, 220, 100, 25);
        add(lblMetodoPago);

        txtMetodoPago = new JTextField();
        txtMetodoPago.setBounds(120, 220, 180, 25);
        add(txtMetodoPago);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(320, 20, 120, 30);
        add(btnGuardar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(320, 60, 120, 30);
        add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(320, 100, 120, 30);
        add(btnEliminar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(20, 260, 420, 30);
        add(btnListar);

        areaVentas = new JTextArea();
        areaVentas.setBounds(20, 300, 420, 150);
        add(areaVentas);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.agregarVenta(
                        Integer.parseInt(txtIdCliente.getText()),
                        Integer.parseInt(txtIdAutomovil.getText()),
                        txtFecha.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtMetodoPago.getText()
                    );
                    JOptionPane.showMessageDialog(null, "Venta guardada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<Venta> lista = controller.obtenerVentas();
                    areaVentas.setText("");
                    for (Venta v : lista) {
                        areaVentas.append(
                            v.getId() + " - " + v.getIdCliente() + " - " + v.getIdAutomovil() + " - " +
                            v.getFecha() + " - " + v.getMonto() + " - " + v.getMetodoPago() + "\n"
                        );
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.modificarVenta(
                        Integer.parseInt(txtId.getText()),
                        Integer.parseInt(txtIdCliente.getText()),
                        Integer.parseInt(txtIdAutomovil.getText()),
                        txtFecha.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtMetodoPago.getText()
                    );
                    JOptionPane.showMessageDialog(null, "Venta modificada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    controller.eliminarVenta(id);
                    JOptionPane.showMessageDialog(null, "Venta eliminada");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
    }
}
```

---

## 5. SQL para la tabla ventas
```sql
CREATE TABLE venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    automovil_id INT,
    fecha DATE,
    monto DECIMAL(10,2),
    metodo_pago VARCHAR(50),
    FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    FOREIGN KEY (automovil_id) REFERENCES automovil(id)
);
```

---

> Si necesitas personalizar los campos, elimina o agrega según tu necesidad en el modelo, DAO, controlador, vista y SQL.
