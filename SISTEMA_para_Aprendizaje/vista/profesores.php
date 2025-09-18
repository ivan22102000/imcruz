<?php
require_once '../controlador/UniversidadController.php';
$controller = new UniversidadController();
$profesores = $controller->profesorCRUD->listar();
?>
<!DOCTYPE html>
<html>
<head><title>Profesores</title></head>
<body>
<h1>Lista de Profesores</h1>
<table border="1">
<tr><th>ID</th><th>Nombre</th><th>Departamento</th></tr>
<?php foreach($profesores as $p): ?>
<tr>
<td><?= $p['id'] ?></td>
<td><?= $p['nombre'] ?></td>
<td><?= $p['departamento'] ?></td>
</tr>
<?php endforeach; ?>
</table>
</body>
</html>
