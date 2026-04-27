IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'ControlBibliotecario')
BEGIN
    CREATE DATABASE [ControlBibliotecario];
END
GO
USE [ControlBibliotecario];
GO
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Usuarios]') AND type in (N'U'))
BEGIN
    CREATE TABLE Usuarios (
        id INT PRIMARY KEY,
        nombre VARCHAR(100),
        telefono VARCHAR(20),
        correo VARCHAR(100),
        direccion VARCHAR(255)
    );
END
GO
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Libros]') AND type in (N'U'))
BEGIN
    CREATE TABLE Libros (
        id INT PRIMARY KEY,
        titulo VARCHAR(200),
        autor VARCHAR(150),
        categoria VARCHAR(100),
        stock INT,
        disponibilidad BIT
    );
END
GO
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Prestamos]') AND type in (N'U'))
BEGIN
    CREATE TABLE Prestamos (
        id INT IDENTITY(1,1) PRIMARY KEY,
        idLibro INT,
        persona VARCHAR(100),
        fechaPrestamo DATE,
        fechaEntrega DATE,
        devuelto BIT,
        FOREIGN KEY (idLibro) REFERENCES Libros(id)
    );
END
GO
