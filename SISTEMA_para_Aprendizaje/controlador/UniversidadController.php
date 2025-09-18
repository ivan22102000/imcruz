<?php
// Controlador para coordinar los modelos y las vistas
require_once '../modelo/estudiante/EstudianteCRUD.php';
require_once '../modelo/profesor/ProfesorCRUD.php';
require_once '../modelo/materia/MateriaCRUD.php';

class UniversidadController {
    public $estudianteCRUD;
    public $profesorCRUD;
    public $materiaCRUD;

    public function __construct() {
        $this->estudianteCRUD = new EstudianteCRUD();
        $this->profesorCRUD = new ProfesorCRUD();
        $this->materiaCRUD = new MateriaCRUD();
    }
}
?>
