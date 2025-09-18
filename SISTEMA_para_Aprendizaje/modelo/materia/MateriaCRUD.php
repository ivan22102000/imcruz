<?php
require_once '../conexion.php';

class MateriaCRUD {
    private $db;
    public function __construct() {
        $this->db = (new Conexion())->conn;
    }
    // Crear materia
    public function crear($nombre, $profesor_id) {
        $stmt = $this->db->prepare("INSERT INTO materia (nombre, profesor_id) VALUES (?, ?)");
        $stmt->bind_param('si', $nombre, $profesor_id);
        return $stmt->execute();
    }
    // Leer materias
    public function listar() {
        $result = $this->db->query("SELECT * FROM materia");
        return $result->fetch_all(MYSQLI_ASSOC);
    }
    // Actualizar materia
    public function actualizar($id, $nombre, $profesor_id) {
        $stmt = $this->db->prepare("UPDATE materia SET nombre=?, profesor_id=? WHERE id=?");
        $stmt->bind_param('sii', $nombre, $profesor_id, $id);
        return $stmt->execute();
    }
    // Eliminar materia
    public function eliminar($id) {
        $stmt = $this->db->prepare("DELETE FROM materia WHERE id=?");
        $stmt->bind_param('i', $id);
        return $stmt->execute();
    }
}
?>
