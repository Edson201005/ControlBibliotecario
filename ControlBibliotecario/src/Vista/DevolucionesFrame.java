package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import Controlador.LibroControlador;
import Controlador.PrestamoControlador;
import Modelo.Prestamo;
import Modelo.Libro;

public class DevolucionesFrame extends JFrame {

    private PrestamoControlador prestamoCtrl;
    private LibroControlador libroCtrl;
    private DefaultTableModel modelo;
    private JTable tabla;

    public DevolucionesFrame(LibroControlador libroCtrl, PrestamoControlador prestamoCtrl) {
        this.prestamoCtrl = prestamoCtrl;
        this.libroCtrl = libroCtrl;

        setTitle("Devolución de Libros");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== Tabla =====
        modelo = new DefaultTableModel(
                new String[]{"ID Libro", "Persona", "F. Préstamo", "F. Entrega", "Estado"}, 0);

        tabla = new JTable(modelo);
        cargarTabla();

        // ===== Botón =====
        JButton devolver = new JButton("Marcar como Devuelto");
        devolver.addActionListener(e -> marcarDevolucion());

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(devolver, BorderLayout.SOUTH);
    }

    private void cargarTabla() {
        modelo.setRowCount(0);

        for (Prestamo p : prestamoCtrl.getPrestamos()) {
            modelo.addRow(new Object[]{
                    p.getIdLibro(),
                    p.getPersona(),
                    p.getFechaPrestamo(),
                    p.getFechaEntrega(),
                    p.getEstado()
            });
        }
    }

    private void marcarDevolucion() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un préstamo");
            return;
        }

        int idLibro = (int) modelo.getValueAt(fila, 0);
        String persona = (String) modelo.getValueAt(fila, 1);

        // Buscar el préstamo correcto (por ID de libro y persona)
        Prestamo p = prestamoCtrl.buscarPrestamo(idLibro, persona);

        if (p != null && !p.getEstado().equals("Devuelto")) {
            // Marcar como devuelto
            p.marcarDevuelto();

            // Actualizar stock del libro
            Libro libro = libroCtrl.buscarLibro(idLibro);
            if (libro != null) {
                libro.aumentarStock();
                libroCtrl.guardarCambios();
            }

            // Actualizar tabla y guardar cambios de préstamo
            modelo.setValueAt("Devuelto", fila, 4);
            prestamoCtrl.guardarPrestamos();

            JOptionPane.showMessageDialog(this, "Libro devuelto correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "Ese préstamo ya fue devuelto o no existe");
        }
    }
}