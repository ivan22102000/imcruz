<?php
require_once '../controlador/UniversidadController.php';
$controller = new UniversidadController();
$estudiantes = $controller->estudianteCRUD->listar();
?>
<!DOCTYPE html>
<html>
<head><title>Estudiantes</title></head>
<body>
<h1>Lista de Estudiantes</h1>
<table border="1">
<tr><th>ID</th><th>Nombre</th><th>Carrera</th></tr>
<?php foreach($estudiantes as $e): ?>
<tr>
<td><?= $e['id'] ?></td>
<td><?= $e['nombre'] ?></td>
<td><?= $e['carrera'] ?></td>
</tr>
<?php endforeach; ?>
</table>
</body>
</html>
