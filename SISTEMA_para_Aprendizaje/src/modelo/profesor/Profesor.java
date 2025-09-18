
// Paquete donde se encuentra la clase
package modelo.profesor;

// Modelo para representar a un profesor
public class Profesor {
    // Identificador único del profesor
    private int id;
    // Nombre del profesor
    private String nombre;
    // Departamento al que pertenece
    private String departamento;

    // Constructor para inicializar los atributos
    public Profesor(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    // Métodos getter para acceder a los atributos
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }

    // Métodos setter para modificar los atributos
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
