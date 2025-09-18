@echo off
echo ===========================================
echo    SISTEMA DE GESTION EMPRESARIAL
echo ===========================================
echo.
echo Iniciando aplicacion principal...
echo.

cd /d "c:\Users\IVAN\Downloads\LoginMVC"

echo Compilando proyecto...
javac -cp "lib\mysql-connector-j-8.0.33.jar" -d build\classes src\recursos\*.java src\vista\*.java src\modelo\*.java src\config\*.java src\controlador\*.java src\loginmvc\*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilacion exitosa!
    echo.
    echo Ejecutando aplicacion principal...
    java -cp "build\classes;lib\mysql-connector-j-8.0.33.jar" loginmvc.LoginMVC
) else (
    echo Error en la compilacion.
    pause
)