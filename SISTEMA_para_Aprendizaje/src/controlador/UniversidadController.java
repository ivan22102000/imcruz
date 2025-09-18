
// Paquete donde se encuentra la clase
package controlador;

// Importa los modelos necesarios
import modelo.estudiante.Estudiante;
import modelo.profesor.Profesor;
import modelo.materia.Materia;
import java.util.ArrayList;
import java.util.List;

// Controlador principal para gestionar estudiantes, profesores y materias
public class UniversidadController {
    // Listas para almacenar las entidades
    private List<Estudiante> estudiantes = new ArrayList<>();
    private List<Profesor> profesores = new ArrayList<>();
    private List<Materia> materias = new ArrayList<>();

    // Métodos para agregar entidades a las listas
    public void agregarEstudiante(Estudiante e) { estudiantes.add(e); }
    public void agregarProfesor(Profesor p) { profesores.add(p); }
    public void agregarMateria(Materia m) { materias.add(m); }

    // Métodos para obtener las listas de entidades
    public List<Estudiante> getEstudiantes() { return estudiantes; }
    public List<Profesor> getProfesores() { return profesores; }
    public List<Materia> getMaterias() { return materias; }
}
