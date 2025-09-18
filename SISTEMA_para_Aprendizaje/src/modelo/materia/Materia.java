
// Paquete donde se encuentra la clase
package modelo.materia;

// Modelo para representar una materia
public class Materia {
    // Identificador único de la materia
    private int id;
    // Nombre de la materia
    private String nombre;
    // ID del profesor que dicta la materia
    private int profesorId;

    // Constructor para inicializar los atributos
    public Materia(int id, String nombre, int profesorId) {
        this.id = id;
        this.nombre = nombre;
        this.profesorId = profesorId;
    }

    // Métodos getter para acceder a los atributos
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getProfesorId() { return profesorId; }

    // Métodos setter para modificar los atributos
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setProfesorId(int profesorId) { this.profesorId = profesorId; }
}
