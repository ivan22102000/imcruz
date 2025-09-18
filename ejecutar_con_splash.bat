@echo off
echo ===========================================
echo    SISTEMA DE GESTION EMPRESARIAL v2.0
echo    CON MEJORAS VISUALES Y ANIMACIONES
echo ===========================================
echo.
echo Iniciando aplicacion con splash screen...
echo.

cd /d "c:\Users\IVAN\Downloads\LoginMVC"

echo Compilando proyecto...
javac -cp "lib\mysql-connector-j-8.0.33.jar" -d build\classes src\recursos\*.java src\vista\*.java src\modelo\*.java src\config\*.java src\controlador\*.java src\loginmvc\*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilacion exitosa!
    echo.
    echo Ejecutando aplicacion con splash screen...
    java -cp "build\classes;lib\mysql-connector-j-8.0.33.jar" vista.SplashScreen
) else (
    echo Error en la compilacion.
    pause
)