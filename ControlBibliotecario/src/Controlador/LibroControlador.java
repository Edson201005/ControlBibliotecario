package Controlador;

import Modelo.ConexionDB;
import Modelo.Libro;
import java.sql.*;
import java.util.ArrayList;

public class LibroControlador {

    public LibroControlador() {
        // No cargar desde archivo
    }

    public void agregarLibro(Libro libro) {
        String sql = "INSERT INTO Libros (id, titulo, autor, categoria, stock, disponibilidad) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, libro.getId());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getCategoria());
            ps.setInt(5, libro.getStock());
            ps.setBoolean(6, libro.isdisponibilidad());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Libro> getListaLibros() {
        ArrayList<Libro> listaLibros = new ArrayList<>();
        String sql = "SELECT * FROM Libros";
        try (Statement st = ConexionDB.getConexion().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Libro l = new Libro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("categoria"),
                    rs.getInt("stock"),
                    rs.getBoolean("disponibilidad")
                );
                listaLibros.add(l);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaLibros;
    }

    public Libro buscarLibro(int id) {
        String sql = "SELECT * FROM Libros WHERE id = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Libro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("categoria"),
                        rs.getInt("stock"),
                        rs.getBoolean("disponibilidad")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean eliminarLibro(int id) {
        String sql = "DELETE FROM Libros WHERE id = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean modificarLibro(int id, String titulo, String autor, String categoria, int stock) {
        String sql = "UPDATE Libros SET titulo = ?, autor = ?, categoria = ?, stock = ? WHERE id = ?";
        try (PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.setString(3, categoria);
            ps.setInt(4, stock);
            ps.setInt(5, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void guardarCambios() {
        // En base de datos los cambios se guardan automáticamente
    }
}
