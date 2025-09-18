
// Paquete donde se encuentra la clase
package modelo.estudiante;

// Modelo para representar a un estudiante
public class Estudiante {
    // Identificador único del estudiante
    private int id;
    // Nombre del estudiante
    private String nombre;
    // Carrera que estudia
    private String carrera;

    // Constructor para inicializar los atributos
    public Estudiante(int id, String nombre, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    // Métodos getter para acceder a los atributos
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }

    // Métodos setter para modificar los atributos
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
}
