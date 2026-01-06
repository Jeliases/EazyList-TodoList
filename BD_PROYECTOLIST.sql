-- Crear base de datos
CREATE DATABASE BD_GestionTareas;

USE BD_GestionTareas;

-- Crear tabla Usuario
CREATE TABLE Usuario (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Correo VARCHAR(150) NOT NULL UNIQUE,
    Clave VARCHAR(100) NOT NULL
);

-- Crear tabla Categoria
CREATE TABLE Categoria (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL
);

-- Crear tabla Tarea
CREATE TABLE Tarea (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    Descripcion VARCHAR(255) NOT NULL,
    Fecha_Creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    Fecha_Limite DATE,
    Prioridad ENUM('Baja', 'Media', 'Alta') DEFAULT 'Media',
    Estado ENUM('Pendiente', 'En Progreso', 'Completada') DEFAULT 'Pendiente',
    Fecha_Finalizacion DATETIME,
    Usuario_ID INT,
    Categoria_ID INT,
    FOREIGN KEY (Usuario_ID) REFERENCES Usuario(ID),
    FOREIGN KEY (Categoria_ID) REFERENCES Categoria(ID)
);

-- Insertar valores en Categoría
INSERT INTO Categoria (Nombre) VALUES
('Personal'),
('Trabajo'),
('Estudios'),
('Compras'),
('Otros');

-- Insertar valores en Usuario (simulados)
INSERT INTO Usuario (Nombre, Correo, Clave) VALUES
('DayanaADMIN', 'I202412605@cibertec.edu.pe', 'adminpass'),
('Jorge', 'j.luisestrada98@gmail.com', '123'),
('Carlos', 'I202413973@cibertec.edu.pe', '456'),
('Roland', 'I202414100@cibertec.edu.pe', '789'),
('Palomino', 'I202412575@cibertec.edu.pe', '001');

-- Insertar valores en Tarea
-- Categoría: Personal (ID = 1)
INSERT INTO Tarea (Descripcion, Fecha_Limite, Prioridad, Estado, Usuario_ID, Categoria_ID) VALUES
('Caminar 30 minutos en la mañana', '2025-05-03', 'Media', 'Pendiente', 1, 1),
('Organizar el armario', '2025-05-04', 'Baja', 'Pendiente', 1, 1),
('Leer 10 páginas de un libro', '2025-05-05', 'Media', 'Pendiente', 1, 1),
('Hacer seguimiento al pago de servicios', '2025-05-06', 'Alta', 'Pendiente', 1, 1),
('Agendar corte de cabello', '2025-05-07', 'Baja', 'Pendiente', 1, 1);

-- Categoría: Trabajo (ID = 2)
INSERT INTO Tarea (Descripcion, Fecha_Limite, Prioridad, Estado, Usuario_ID, Categoria_ID) VALUES
('Enviar informe semanal al jefe', '2025-05-02', 'Alta', 'Pendiente', 2, 2),
('Revisar los tickets pendientes', '2025-05-03', 'Media', 'En Progreso', 2, 2),
('Asistir a la reunión de equipo', '2025-05-04', 'Alta', 'Pendiente', 2, 2),
('Actualizar presentación del proyecto', '2025-05-05', 'Alta', 'Pendiente', 2, 2),
('Responder correos acumulados', '2025-05-06', 'Media', 'Pendiente', 2, 2);

-- Categoría: Estudios (ID = 3)
INSERT INTO Tarea (Descripcion, Fecha_Limite, Prioridad, Estado, Usuario_ID, Categoria_ID) VALUES
('Resolver ejercicios de álgebra', '2025-05-02', 'Alta', 'Pendiente', 1, 3),
('Leer capítulo 4 de historia', '2025-05-03', 'Media', 'Pendiente', 1, 3),
('Practicar código en Java', '2025-05-04', 'Alta', 'En Progreso', 1, 3),
('Preparar exposición de biología', '2025-05-06', 'Alta', 'Pendiente', 1, 3),
('Hacer resumen de lectura asignada', '2025-05-07', 'Media', 'Pendiente', 1, 3);

-- Categoría: Compras (ID = 4)
INSERT INTO Tarea (Descripcion, Fecha_Limite, Prioridad, Estado, Usuario_ID, Categoria_ID) VALUES
('Comprar frutas y verduras', '2025-05-02', 'Media', 'Pendiente', 1, 4),
('Adquirir útiles escolares', '2025-05-03', 'Alta', 'Pendiente', 1, 4),
('Reponer artículos de limpieza', '2025-05-04', 'Media', 'Pendiente', 1, 4),
('Comprar regalo para cumpleaños', '2025-05-05', 'Alta', 'Pendiente', 1, 4),
('Ir al centro comercial por zapatillas', '2025-05-06', 'Baja', 'Pendiente', 1, 4);

-- Categoría: Otros (ID = 5)
INSERT INTO Tarea (Descripcion, Fecha_Limite, Prioridad, Estado, Usuario_ID, Categoria_ID) VALUES
('Publicar anuncio de venta en línea', '2025-05-02', 'Media', 'Pendiente', 2, 5),
('Revisar ideas para nuevo emprendimiento', '2025-05-03', 'Media', 'Pendiente', 2, 5),
('Ordenar archivos antiguos del computador', '2025-05-04', 'Baja', 'Pendiente', 2, 5),
('Crear una lista de películas por ver', '2025-05-05', 'Baja', 'Pendiente', 2, 5),
('Actualizar perfil en LinkedIn', '2025-05-06', 'Alta', 'Pendiente', 2, 5);

-- SP para obtener tareas por categoría
DELIMITER $$

CREATE PROCEDURE SP_ObtenerTareasPorCategoria(IN categoriaID INT)
BEGIN
    SELECT 
        T.ID,
        T.Descripcion,
        T.Fecha_Creacion,
        T.Fecha_Limite,
        T.Prioridad,
        T.Estado,
        T.Fecha_Finalizacion,
        T.Categoria_ID,
        C.Nombre AS NombreCategoria
    FROM 
        Tarea T
    LEFT JOIN 
        Categoria C ON T.Categoria_ID = C.ID
    WHERE
        T.Categoria_ID = categoriaID;
END $$

DELIMITER ;

CALL SP_ObtenerTareasPorCategoria(2);

DELIMITER //

-- SP para buscar tarea por ID
CREATE PROCEDURE SP_BuscarTareaPorID(IN tareaID INT)
BEGIN
    SELECT 
        T.ID,
        T.Descripcion,
        T.Fecha_Creacion,
        T.Fecha_Limite,
        T.Prioridad,
        T.Estado,
        T.Fecha_Finalizacion,
        T.Categoria_ID,
        C.Nombre AS NombreCategoria
    FROM 
        Tarea T
    LEFT JOIN 
        Categoria C ON T.Categoria_ID = C.ID
    WHERE 
        T.ID = tareaID;
END //

DELIMITER ;

-- CALL SP_BuscarTareaPorID(1);
