<?php
require_once '../controlador/UniversidadController.php';
$controller = new UniversidadController();
$materias = $controller->materiaCRUD->listar();
?>
<!DOCTYPE html>
<html>
<head><title>Materias</title></head>
<body>
<h1>Lista de Materias</h1>
<table border="1">
<tr><th>ID</th><th>Nombre</th><th>Profesor ID</th></tr>
<?php foreach($materias as $m): ?>
<tr>
<td><?= $m['id'] ?></td>
<td><?= $m['nombre'] ?></td>
<td><?= $m['profesor_id'] ?></td>
</tr>
<?php endforeach; ?>
</table>
</body>
</html>
