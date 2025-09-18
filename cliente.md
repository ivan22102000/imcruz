// 1. MODELO: src/modelo/Cliente.java
public class Cliente {
    private int id;
    private String nombre;
    private String apellido;
    private String direccion;
    private String genero;   // Si no quieres usar, puedes eliminar este campo
    private int edad;        // Si no quieres usar, puedes eliminar este campo
    private String celular;
    private String email;    // Si no quieres usar, puedes eliminar este campo

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

// 2. DAO: src/modelo/ClienteDAO.java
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
        ps.setString(4, c.getGenero());   // Elimina si no usas genero
        ps.setInt(5, c.getEdad());        // Elimina si no usas edad
        ps.setString(6, c.getCelular());
        ps.setString(7, c.getEmail());    // Elimina si no usas email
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
            c.setGenero(rs.getString("genero"));   // Elimina si no usas genero
            c.setEdad(rs.getInt("edad"));          // Elimina si no usas edad
            c.setCelular(rs.getString("celular"));
            c.setEmail(rs.getString("email"));     // Elimina si no usas email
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
        ps.setString(4, c.getGenero());   // Elimina si no usas genero
        ps.setInt(5, c.getEdad());        // Elimina si no usas edad
        ps.setString(6, c.getCelular());
        ps.setString(7, c.getEmail());    // Elimina si no usas email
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

// 3. CONTROLADOR: src/controlador/ClientesController.java
import java.util.List;

public class ClientesController {
    private ClienteDAO dao;

    public ClientesController(ClienteDAO dao) {
        this.dao = dao;
    }

    public void agregarCliente(String nombre, String apellido, String direccion, String genero, int edad, String celular, String email) throws Exception {
        Cliente c = new Cliente();
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setDireccion(direccion);
        c.setGenero(genero);   // Elimina si no usas genero
        c.setEdad(edad);       // Elimina si no usas edad
        c.setCelular(celular);
        c.setEmail(email);     // Elimina si no usas email
        dao.crear(c);
    }

    public List<Cliente> obtenerClientes() throws Exception {
        return dao.listar();
    }

    public void modificarCliente(int id, String nombre, String apellido, String direccion, String genero, int edad, String celular, String email) throws Exception {
        Cliente c = new Cliente();
        c.setId(id);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setDireccion(direccion);
        c.setGenero(genero);   // Elimina si no usas genero
        c.setEdad(edad);       // Elimina si no usas edad
        c.setCelular(celular);
        c.setEmail(email);     // Elimina si no usas email
        dao.actualizar(c);
    }

    public void eliminarCliente(int id) throws Exception {
        dao.eliminar(id);
    }
}

// 4. VISTA: src/vista/ClientesFrame.java
import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class ClientesFrame extends JFrame {
    private ClientesController controller;
    private JTextField txtNombre, txtApellido, txtDireccion, txtGenero, txtEdad, txtCelular, txtEmail, txtId;
    private JButton btnGuardar, btnListar, btnModificar, btnEliminar;
    private JTextArea areaClientes;

    public ClientesFrame(ClientesController controller) {
        this.controller = controller;
        setTitle("Gestión de Clientes");
        setSize(500, 500);
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(100, 20, 200, 25);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 60, 200, 25);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 100, 80, 25);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(100, 100, 200, 25);
        add(txtApellido);

        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(20, 140, 80, 25);
        add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(100, 140, 200, 25);
        add(txtDireccion);

        JLabel lblGenero = new JLabel("Género:");
        lblGenero.setBounds(20, 180, 80, 25);
        add(lblGenero);

        txtGenero = new JTextField();
        txtGenero.setBounds(100, 180, 200, 25);
        add(txtGenero);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 220, 80, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(100, 220, 200, 25);
        add(txtEdad);

        JLabel lblCelular = new JLabel("Celular:");
        lblCelular.setBounds(20, 260, 80, 25);
        add(lblCelular);

        txtCelular = new JTextField();
        txtCelular.setBounds(100, 260, 200, 25);
        add(txtCelular);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 300, 80, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(100, 300, 200, 25);
        add(txtEmail);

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
        btnListar.setBounds(20, 340, 420, 30);
        add(btnListar);

        areaClientes = new JTextArea();
        areaClientes.setBounds(20, 380, 420, 70);
        add(areaClientes);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.agregarCliente(
                        txtNombre.getText(),
                        txtApellido.getText(),
                        txtDireccion.getText(),
                        txtGenero.getText(),   // Elimina si no usas genero
                        Integer.parseInt(txtEdad.getText()), // Elimina si no usas edad
                        txtCelular.getText(),
                        txtEmail.getText()     // Elimina si no usas email
                    );
                    JOptionPane.showMessageDialog(null, "Cliente guardado");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<Cliente> lista = controller.obtenerClientes();
                    areaClientes.setText("");
                    for (Cliente c : lista) {
                        areaClientes.append(
                            c.getId() + " - " + c.getNombre() + " - " + c.getApellido() + " - " +
                            c.getDireccion() + " - " + c.getGenero() + " - " + c.getEdad() + " - " +
                            c.getCelular() + " - " + c.getEmail() + "\\n"
                        );
                        // Si no usas algún campo, elimínalo de aquí también
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.modificarCliente(
                        Integer.parseInt(txtId.getText()),
                        txtNombre.getText(),
                        txtApellido.getText(),
                        txtDireccion.getText(),
                        txtGenero.getText(),   // Elimina si no usas genero
                        Integer.parseInt(txtEdad.getText()), // Elimina si no usas edad
                        txtCelular.getText(),
                        txtEmail.getText()     // Elimina si no usas email
                    );
                    JOptionPane.showMessageDialog(null, "Cliente modificado");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    controller.eliminarCliente(id);
                    JOptionPane.showMessageDialog(null, "Cliente eliminado");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
    }
}

// 5. MENÚ PRINCIPAL: Agrega el botón en MenuPrincipal.java
/*
JMenuItem menuClientes = new JMenuItem("🧑‍💼 Gestión de Clientes");
menuClientes.addActionListener(e -> abrirGestionClientes());
menuOpciones.add(menuClientes);

private void abrirGestionClientes() {
    ClientesFrame clientes = new ClientesFrame(new ClientesController(new ClienteDAO(Conexion.getConnection())));
    escritorio.add(clientes);
    clientes.setVisible(true);
}
*/

// 6. SQL para la tabla
/*
CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellidos VARCHAR(100),
    direccion VARCHAR(150),
    genero VARCHAR(20),     
    edad INT,                
    celular VARCHAR(20),
    email VARCHAR(100)      
);
*/

// Si no quieres usar algún campo, elimínalo del modelo, DAO, controlador, vista y SQL.
// Así puedes personalizar la gestión de clientes según lo que necesites.