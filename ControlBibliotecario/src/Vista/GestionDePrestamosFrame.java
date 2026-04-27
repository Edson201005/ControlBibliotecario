package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import Controlador.PrestamoControlador;
import Controlador.LibroControlador;
import Modelo.Prestamo;
import Modelo.Libro;

public class GestionDePrestamosFrame extends JFrame {

    private PrestamoControlador prestamoCtrl;
    private LibroControlador libroCtrl;

    private DefaultTableModel modelo;
    private JTable tabla;

    public GestionDePrestamosFrame(PrestamoControlador pCtrl,
                                   LibroControlador lCtrl) {

        this.prestamoCtrl = pCtrl;
        this.libroCtrl = lCtrl;

        setTitle("Gestión de Préstamos / Devoluciones");
        setSize(900, 580);
        setLocationRelativeTo(null);

        //FONDO
        JPanel fondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                Color arriba = new Color(58, 46, 37);
                Color abajo  = new Color(201, 195, 190);

                g2.setPaint(new GradientPaint(0, 0, arriba, 0, getHeight(), abajo));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        fondo.setLayout(new BorderLayout(10, 10));
        setContentPane(fondo);

        //PANEL SUPERIOR
        JPanel tarjeta = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        tarjeta.setOpaque(true);
        tarjeta.setBackground(new Color(255, 255, 255, 200));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // BOTONES CLÁSICOS
        JButton btnDevolver = botonClasico("Devolver Libro");
        JButton btnEliminar = botonClasico("Eliminar Registro");

        tarjeta.add(btnDevolver);
        tarjeta.add(btnEliminar);

        fondo.add(tarjeta, BorderLayout.NORTH);


        // TABLA
        modelo = new DefaultTableModel(
                new String[]{"ID Libro","Persona","F. Préstamo","F. Entrega","Estado"}, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(new Color(230, 230, 230));

        fondo.add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarPrestamos();

        btnDevolver.addActionListener(e -> devolverLibro());
        btnEliminar.addActionListener(e -> eliminarPrestamo());
    }

    private JButton botonClasico(String texto) {
        JButton btn = new JButton(texto);

        btn.setFocusPainted(false);
        btn.setBackground(new Color(235, 240, 255));
        btn.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 170), 2));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(180, 35));

        return btn;
    }

    // CARGAR PRÉSTAMOS
    private void cargarPrestamos() {
        modelo.setRowCount(0);

        for (Prestamo p : prestamoCtrl.getPrestamos()) {

            String estado;

            if (p.isDevuelto()) {
                if (p.devueltoTarde()) estado = "Devuelto Tarde";
                else estado = "Devuelto a Tiempo";
            } else {
                if (p.estaVencido()) estado = "Vencido";
                else estado = "En curso";
            }

            modelo.addRow(new Object[]{
                p.getIdLibro(),
                p.getPersona(),
                p.getFechaPrestamo(),
                p.getFechaEntrega(),
                estado
            });
        }
    }

    // DEVOLVER LIBRO
    private void devolverLibro() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un préstamo");
            return;
        }

        int idLibro = (int) modelo.getValueAt(fila, 0);
        String persona = (String) modelo.getValueAt(fila, 1);

        Prestamo p = prestamoCtrl.buscarPrestamo(idLibro, persona);
        Libro libro = libroCtrl.buscarLibro(idLibro);

        if (p != null && libro != null && !p.isDevuelto()) {

            p.marcarDevuelto();
            libro.aumentarStock();

            libroCtrl.guardarCambios();
            prestamoCtrl.guardarPrestamos();

            cargarPrestamos();

            JOptionPane.showMessageDialog(this,
                "Libro devuelto correctamente.\nStock actualizado.");
        } else {
            JOptionPane.showMessageDialog(this,
                "Este préstamo ya fue devuelto o no existe.");
        }
    }

    // ELIMINAR REGISTRO
    private void eliminarPrestamo() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un registro");
            return;
        }

        int idLibro = (int) modelo.getValueAt(fila, 0);
        String persona = (String) modelo.getValueAt(fila, 1);

        Prestamo p = prestamoCtrl.buscarPrestamo(idLibro, persona);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Préstamo no encontrado");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar este registro permanentemente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        // Si no estaba devuelto: aumentar stock
        if (!p.isDevuelto()) {
            Libro libro = libroCtrl.buscarLibro(idLibro);
            if (libro != null) {
                libro.aumentarStock();
                libroCtrl.guardarCambios();
            }
        }

        prestamoCtrl.eliminarPrestamo(idLibro, persona);
        prestamoCtrl.guardarPrestamos();

        cargarPrestamos();

        JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.");
    }
}