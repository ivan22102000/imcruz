create table usuarios (
    id int auto_increment primary key,
    usuario varchar(50) not null,
    clave varchar(255) not null
);
CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellido VARCHAR(100),
    direccion VARCHAR(150),
    genero VARCHAR(20),
    edad INT,
    celular VARCHAR(20),
    email VARCHAR(100)
);




-- Tabla para gestión de clientes tipo CRUD
CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellido VARCHAR(100),
    direccion VARCHAR(150),
    genero VARCHAR(20),
    edad INT,
    celular VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE automovil (
    id INT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    año INT NOT NULL,
    color VARCHAR(30) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    tipoCombustible VARCHAR(50),
    numeroPlaca VARCHAR(20) UNIQUE,
    descuento INT DEFAULT 0,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla para gestión de ventas tipo CRUD
CREATE TABLE venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    automovil_id BIGINT,
    fecha DATE,
    monto DECIMAL(10,2),
    metodo_pago VARCHAR(50),
    FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    FOREIGN KEY (automovil_id) REFERENCES automovil(idautomovil)
);

-- Datos de prueba para usuarios
insert into usuarios (usuario, clave) values ('admin', '12345');

-- Datos de prueba para automóviles
insert into automovil (marca, modelo, año, color, precio, tipoCombustible, numeroPlaca, descuento) values 
('Toyota', 'Corolla', 2023, 'Blanco', 25000.00, 'Gasolina', 'ABC-123', 5),
('Honda', 'Civic', 2022, 'Negro', 23500.00, 'Gasolina', 'DEF-456', 3),
('Ford', 'Focus', 2023, 'Azul', 22000.00, 'Gasolina', 'GHI-789', 0),
('Chevrolet', 'Cruze', 2022, 'Rojo', 21500.00, 'Gasolina', 'JKL-012', 2),
('Nissan', 'Sentra', 2023, 'Gris', 24000.00, 'Gasolina', 'MNO-345', 4),
('Volkswagen', 'Jetta', 2022, 'Blanco', 26000.00, 'Gasolina', 'PQR-678', 1),
('Hyundai', 'Elantra', 2023, 'Negro', 23000.00, 'Gasolina', 'STU-901', 0),
('Mazda', 'Mazda3', 2022, 'Azul', 25500.00, 'Gasolina', 'VWX-234', 3);