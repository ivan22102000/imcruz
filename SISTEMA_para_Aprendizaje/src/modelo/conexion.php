<?php
// Archivo de conexión a MySQL para el sistema universitario
class Conexion {
    private $host = 'localhost';
    private $usuario = 'root';
    private $clave = '';
    private $base = 'universidad';
    public $conn;

    public function __construct() {
        $this->conn = new mysqli($this->host, $this->usuario, $this->clave, $this->base);
        if ($this->conn->connect_error) {
            die('Error de conexión: ' . $this->conn->connect_error);
        }
    }

    public function cerrar() {
        $this->conn->close();
    }
}
?>
