package controlador;

import modelo.Cliente;
import modelo.ClienteDAO;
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
        c.setGenero(genero);
        c.setEdad(edad);
        c.setCelular(celular);
        c.setEmail(email);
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
        c.setGenero(genero);
        c.setEdad(edad);
        c.setCelular(celular);
        c.setEmail(email);
        dao.actualizar(c);
    }

    public void eliminarCliente(int id) throws Exception {
        dao.eliminar(id);
    }
}
