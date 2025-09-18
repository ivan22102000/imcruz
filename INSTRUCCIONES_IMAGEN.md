# 📁 INSTRUCCIONES PARA AGREGAR LA IMAGEN DE FONDO

## 🎯 Pasos para usar tu imagen de concesionario como fondo:

### 1. **Guardar la imagen**
   - Guarda la imagen del concesionario que me mostraste en la carpeta:
     ```
     c:\Users\IVAN\Downloads\LoginMVC\imagenes\
     ```
   
### 2. **Nombre del archivo**
   - Puedes nombrar la imagen como quieras, por ejemplo:
     - `concesionario.jpg`
     - `fondo.png`
     - `showroom.jpeg`
     - etc.

### 3. **Actualizar el código** (si usas un nombre diferente)
   - Si no usas el nombre `concesionario.jpg`, abre el archivo:
     ```
     src\vista\MenuPrincipal.java
     ```
   - En la línea 19, cambia:
     ```java
     ImagenHelper.establecerImagenFondo("concesionario.jpg");
     ```
   - Por el nombre de tu archivo:
     ```java
     ImagenHelper.establecerImagenFondo("tu_nombre_de_imagen.jpg");
     ```

### 4. **Formatos soportados**
   ✅ JPG/JPEG
   ✅ PNG
   ✅ GIF
   ✅ BMP

### 5. **Recompilación**
   Después de agregar la imagen, ejecuta:
   ```powershell
   cd "c:\Users\IVAN\Downloads\LoginMVC"
   javac -cp "lib\mysql-connector-j-8.0.33.jar;build\classes" -d build\classes src\recursos\*.java
   javac -cp "lib\mysql-connector-j-8.0.33.jar;build\classes" -d build\classes src\vista\*.java
   java -cp "build\classes;lib\mysql-connector-j-8.0.33.jar" loginmvc.LoginMVC
   ```

## 🎨 **Resultado esperado:**
- La imagen se escalará automáticamente para cubrir toda la pantalla
- Se aplicará un overlay oscuro para mejorar la legibilidad del texto
- El área izquierda tendrá un gradiente más oscuro para destacar el texto
- Si no encuentra la imagen, usará el fondo degradado por defecto

## 🔧 **Estructura del proyecto:**
```
LoginMVC/
├── imagenes/           ← 📁 AQUÍ va tu imagen
│   └── concesionario.jpg
├── src/
├── build/
├── lib/
└── ...
```

## 💡 **Consejos:**
- Usa imágenes de alta resolución para mejor calidad
- Las imágenes horizontales se ven mejor en pantallas anchas
- El sistema maneja automáticamente diferentes tamaños de pantalla