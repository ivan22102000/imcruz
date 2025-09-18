
// Paquete donde se encuentra la clase
package vista;

// Importa el controlador y los modelos
import controlador.UniversidadController;
import modelo.estudiante.Estudiante;
import modelo.profesor.Profesor;
import modelo.materia.Materia;

// Vista principal para mostrar el funcionamiento del sistema universitario
public class UniversidadVista {
    public static void main(String[] args) {
        // Crea el controlador principal
        UniversidadController controller = new UniversidadController();

        // Agrega entidades de ejemplo
        controller.agregarEstudiante(new Estudiante(1, "Ana", "Ingeniería"));
        controller.agregarProfesor(new Profesor(1, "Dr. Pérez", "Matemáticas"));
        controller.agregarMateria(new Materia(1, "Álgebra", 1));

        // Muestra los estudiantes registrados
        System.out.println("Estudiantes:");
        for (Estudiante e : controller.getEstudiantes()) {
            System.out.println(e.getId() + " - " + e.getNombre() + " - " + e.getCarrera());
        }

        // Muestra los profesores registrados
        System.out.println("Profesores:");
        for (Profesor p : controller.getProfesores()) {
            System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getDepartamento());
        }

        // Muestra las materias registradas
        System.out.println("Materias:");
        for (Materia m : controller.getMaterias()) {
            System.out.println(m.getId() + " - " + m.getNombre() + " - Profesor ID: " + m.getProfesorId());
        }
    }
}
