package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:sqlserver://localhost;databaseName=ControlBibliotecario;integratedSecurity=true;encrypt=true;trustServerCertificate=true;";
    
    private static Connection conexion = null;
    
    public static Connection getConexion() {
        if (conexion == null) {
            try {
                // El driver se carga automáticamente en JDBC 4.0+
                conexion = DriverManager.getConnection(URL);
                System.out.println("Conexión a la base de datos establecida exitosamente.");
            } catch (SQLException e) {
                System.err.println("Error al conectar a la base de datos: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return conexion;
    }
    
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
