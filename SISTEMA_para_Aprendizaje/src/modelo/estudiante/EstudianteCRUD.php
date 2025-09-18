
<?php
// Incluye el archivo de conexión a la base de datos
require_once '../conexion.php';

// Clase para manejar operaciones CRUD de estudiantes
class EstudianteCRUD {
    // Propiedad para la conexión
    private $db;

    // Constructor: crea la conexión al instanciar la clase
    public function __construct() {
        $this->db = (new Conexion())->conn;
    }

    // Crear estudiante (INSERT)
    // Recibe nombre y carrera, los inserta en la tabla estudiante
    public function crear($nombre, $carrera) {
        $stmt = $this->db->prepare("INSERT INTO estudiante (nombre, carrera) VALUES (?, ?)");
        $stmt->bind_param('ss', $nombre, $carrera); // 'ss' indica dos strings
        return $stmt->execute(); // Devuelve true si se ejecuta correctamente
    }

    // Leer estudiantes (SELECT)
    // Devuelve todos los registros de la tabla estudiante como array asociativo
    public function listar() {
        $result = $this->db->query("SELECT * FROM estudiante");
        return $result->fetch_all(MYSQLI_ASSOC);
    }

    // Actualizar estudiante (UPDATE)
    // Modifica nombre y carrera del estudiante con el id indicado
    public function actualizar($id, $nombre, $carrera) {
        $stmt = $this->db->prepare("UPDATE estudiante SET nombre=?, carrera=? WHERE id=?");
        $stmt->bind_param('ssi', $nombre, $carrera, $id); // 'ssi': string, string, int
        return $stmt->execute();
    }

    // Eliminar estudiante (DELETE)
    // Borra el estudiante con el id indicado
    public function eliminar($id) {
        $stmt = $this->db->prepare("DELETE FROM estudiante WHERE id=?");
        $stmt->bind_param('i', $id); // 'i' indica entero
        return $stmt->execute();
    }
}
?>
