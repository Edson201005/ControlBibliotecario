package Controlador;

import Modelo.ConexionDB;
import Modelo.Prestamo;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class PrestamoControlador {

    public PrestamoControlador() {
        // No cargamos desde archivo
    }

    public void agregarPrestamo(Prestamo p) {
        String sql = "INSERT INTO Prestamos (idLibro, persona, fechaPrestamo, fechaEntrega, devuelto) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, p.getIdLibro());
            ps.setString(2, p.getPersona());
            ps.setDate(3, Date.valueOf(p.getFechaPrestamo()));
            ps.setDate(4, Date.valueOf(p.getFechaEntrega()));
            ps.setBoolean(5, p.isDevuelto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Prestamo> getPrestamos() {
        ArrayList<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT * FROM Prestamos";
        try (Statement st = ConexionDB.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Prestamo p = new Prestamo(
                    rs.getInt("idLibro"),
                    rs.getString("persona"),
                    rs.getDate("fechaPrestamo").toLocalDate(),
                    rs.getDate("fechaEntrega").toLocalDate(),
                    rs.getBoolean("devuelto")
                );
                prestamos.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return prestamos;
    }

    // Buscar préstamo por ID de libro y persona (para devoluciones)
    public Prestamo buscarPrestamo(int idLibro, String persona) {
        String sql = "SELECT * FROM Prestamos WHERE idLibro = ? AND persona = ? AND devuelto = 0";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idLibro);
            ps.setString(2, persona);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Prestamo(
                        rs.getInt("idLibro"),
                        rs.getString("persona"),
                        rs.getDate("fechaPrestamo").toLocalDate(),
                        rs.getDate("fechaEntrega").toLocalDate(),
                        rs.getBoolean("devuelto")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ELIMINAR PRÉSTAMO POR ID Y PERSONA
    public boolean eliminarPrestamo(int idLibro, String persona) {
        String sql = "DELETE FROM Prestamos WHERE idLibro = ? AND persona = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idLibro);
            ps.setString(2, persona);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Guardar préstamos
    public void guardarPrestamos() {
        // En base de datos los cambios se guardan automáticamente
    }
}
