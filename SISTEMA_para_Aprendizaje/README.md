# SISTEMA_para_Aprendizaje


Este proyecto es un demo básico de un sistema universitario usando el patrón Modelo-Vista-Controlador (MVC) en Java.

## Estructura y función de cada carpeta/archivo

- **src/modelo/estudiante/Estudiante.java**: Modelo que representa a un estudiante (atributos y métodos básicos).
- **src/modelo/profesor/Profesor.java**: Modelo que representa a un profesor.
- **src/modelo/materia/Materia.java**: Modelo que representa una materia y su relación con el profesor.
- **src/controlador/UniversidadController.java**: Controlador principal. Gestiona las listas de estudiantes, profesores y materias. Permite agregar y consultar entidades.
- **src/vista/UniversidadVista.java**: Vista principal. Muestra en consola cómo se usan los modelos y el controlador, y presenta los datos al usuario.
- **db.sql**: Script SQL de ejemplo para crear las tablas de la base de datos de la universidad.
- **README.md**: Explicación del proyecto, estructura y propósito.

## ¿Cómo funciona?
1. Los modelos definen la estructura de los datos (estudiante, profesor, materia).
2. El controlador administra las entidades y su relación (agregar, consultar).
3. La vista muestra en consola cómo se usan los modelos y el controlador, simulando la interacción del usuario.

## ¿Cómo ampliar el proyecto?

Este proyecto está pensado para que puedas agregar fácilmente nuevas funcionalidades o módulos. Aquí tienes algunas indicaciones:

- **Agregar un nuevo modelo:**
	1. Crea una nueva carpeta dentro de `src/modelo` (por ejemplo, `curso`).
	2. Agrega la clase correspondiente (por ejemplo, `Curso.java` o `Curso.php`).
	3. Si usas PHP y necesitas acceso a la base de datos, incluye `conexion.php` en tu modelo.

- **Agregar un nuevo controlador:**
	1. Crea un archivo en `src/controlador` (por ejemplo, `CursoController.java` o `CursoController.php`).
	2. Implementa la lógica para gestionar la nueva entidad.

- **Agregar una nueva vista:**
	1. Crea un archivo en `src/vista` (por ejemplo, `CursoVista.java` o `CursoVista.php`).
	2. Muestra los datos y permite la interacción del usuario.

- **Conexión a la base de datos:**
	- Usa el archivo `src/modelo/conexion.php` para conectar tus modelos a MySQL.
	- Puedes modificar los parámetros de conexión según tu entorno.

- **Unir miniproyectos:**
	- Mantén la estructura modular (cada entidad en su carpeta y con su controlador/vista).
	- Integra los controladores y vistas en el flujo principal del sistema.

## Sugerencias para ampliar
- Sigue el patrón MVC para mantener el código organizado y fácil de entender.
- Documenta cada nuevo módulo o funcionalidad en el README.
- Usa nombres claros para carpetas y archivos.
- Si agregas nuevas tablas, actualiza el archivo `db.sql`.

## Ejecución
Compila y ejecuta `UniversidadVista.java` para ver cómo se conectan y gestionan las entidades.

## Propósito
El objetivo es mostrar de forma sencilla cómo se organiza un sistema MVC y cómo se relacionan los archivos y las rutas. 



## funcionamiento
##
##
##
##

# Sistema Universidad - Proyecto PHP para Localhost (XAMPP)

Este proyecto es un sistema universitario básico con operaciones CRUD para estudiantes, profesores y materias. Está diseñado para funcionar en tu computadora usando XAMPP y MySQL.

## ¿Qué incluye?
- Archivos PHP organizados por modelo, vista y controlador (MVC)
- CRUD completo para estudiantes, profesores y materias
- Archivo de conexión listo para MySQL
- Script SQL para crear la base de datos
- Vistas web para consultar los datos

## ¿Cómo hacerlo funcionar? (Guía paso a paso)

1. **Instala XAMPP**
   - Descarga e instala XAMPP desde https://www.apachefriends.org/es/index.html
   - Abre el panel de control y asegúrate de que Apache y MySQL estén en ejecución

2. **Copia el proyecto**
   - Copia la carpeta `SISTEMA_para_Aprendizaje` (puedes renombrarla a `universidad`) dentro de la carpeta `htdocs` de XAMPP
   - La ruta debe quedar así: `C:/xampp/htdocs/universidad`

3. **Crea la base de datos**
   - Abre tu navegador y entra a `localhost/phpmyadmin`
   - Haz clic en "Importar"
   - Selecciona el archivo `db.sql` que está dentro de la carpeta del proyecto
   - Haz clic en "Continuar" para crear la base de datos y las tablas

4. **Configura la conexión**
   - El archivo `modelo/conexion.php` ya está listo para conectarse a MySQL en localhost con usuario `root` y sin contraseña
   - Si tu configuración es diferente, edita los datos en ese archivo

5. **Accede al sistema desde el navegador**
   - Para ver los estudiantes: entra a `localhost/universidad/vista/estudiantes.php`
   - Para ver los profesores: entra a `localhost/universidad/vista/profesores.php`
   - Para ver las materias: entra a `localhost/universidad/vista/materias.php`

## Estructura del proyecto
