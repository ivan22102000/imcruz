<?php
require_once '../conexion.php';

class ProfesorCRUD {
    private $db;
    public function __construct() {
        $this->db = (new Conexion())->conn;
    }
    // Crear profesor
    public function crear($nombre, $departamento) {
        $stmt = $this->db->prepare("INSERT INTO profesor (nombre, departamento) VALUES (?, ?)");
        $stmt->bind_param('ss', $nombre, $departamento);
        return $stmt->execute();
    }
    // Leer profesores
    public function listar() {
        $result = $this->db->query("SELECT * FROM profesor");
        return $result->fetch_all(MYSQLI_ASSOC);
    }
    // Actualizar profesor
    public function actualizar($id, $nombre, $departamento) {
        $stmt = $this->db->prepare("UPDATE profesor SET nombre=?, departamento=? WHERE id=?");
        $stmt->bind_param('ssi', $nombre, $departamento, $id);
        return $stmt->execute();
    }
    // Eliminar profesor
    public function eliminar($id) {
        $stmt = $this->db->prepare("DELETE FROM profesor WHERE id=?");
        $stmt->bind_param('i', $id);
        return $stmt->execute();
    }
}
?>
