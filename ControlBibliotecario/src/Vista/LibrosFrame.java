package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import Controlador.LibroControlador;
import Modelo.Libro;

public class LibrosFrame extends JFrame {

    private LibroControlador libroCtrl;
    private DefaultTableModel modelo;
    private JTable tabla;

    public LibrosFrame(LibroControlador libroCtrl) {

        this.libroCtrl = libroCtrl;

        setTitle("Registro de Libros");
        setSize(900, 550);
        setLocationRelativeTo(null);

        //Fondo
        JPanel fondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color arriba = new Color(58, 46, 37);
                Color abajo = new Color(201, 195, 190);

                GradientPaint gp = new GradientPaint(0, 0, arriba, 0, getHeight(), abajo);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        fondo.setLayout(new BorderLayout(10, 10));
        setContentPane(fondo);

        //Formulario
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setOpaque(true);
        panelForm.setBackground(new Color(255, 255, 255, 180));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JTextField txtId = new JTextField();
        JTextField txtTitulo = new JTextField();
        JTextField txtAutor = new JTextField();
        JTextField txtCategoria = new JTextField();
        JTextField txtStock = new JTextField();

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtId, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Título:"), gbc);
        gbc.gridx = 3;
        panelForm.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(new JLabel("Autor:"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtAutor, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Categoría:"), gbc);
        gbc.gridx = 3;
        panelForm.add(txtCategoria, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtStock, gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        botones.setOpaque(false);

        JButton btnAgregar = new JButton("Agregar Libro");
        JButton btnModificar = new JButton("Modificar Libro");
        JButton btnEliminar = new JButton("Eliminar Libro");

        botones.add(btnAgregar);
        botones.add(btnModificar);
        botones.add(btnEliminar);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 4;
        panelForm.add(botones, gbc);

        fondo.add(panelForm, BorderLayout.NORTH);

        // TABLA ESTILIZADA
        modelo = new DefaultTableModel(
                new String[]{"ID", "Título", "Autor", "Categoría", "Stock"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(new Color(235, 235, 235));
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        fondo.add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarTabla();

        // EVENTOS
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtTitulo.setText(modelo.getValueAt(fila, 1).toString());
                txtAutor.setText(modelo.getValueAt(fila, 2).toString());
                txtCategoria.setText(modelo.getValueAt(fila, 3).toString());
                txtStock.setText(modelo.getValueAt(fila, 4).toString());
            }
        });

        // AGREGAR LIBRO
        btnAgregar.addActionListener(e -> {

            //VALIDACIÓN: CAMPOS VACÍOS
            if (txtId.getText().isEmpty() || txtTitulo.getText().isEmpty() ||
                txtAutor.getText().isEmpty() || txtCategoria.getText().isEmpty() ||
                txtStock.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            //VALIDACIÓN: ID Y STOCK SON NÚMEROS
            try {
                Integer.parseInt(txtId.getText());
                Integer.parseInt(txtStock.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID y Stock deben ser números enteros.");
                return;
            }

            //VALIDACIÓN: STOCK NO NEGATIVO
            if (Integer.parseInt(txtStock.getText()) < 0) {
                JOptionPane.showMessageDialog(this, "El stock no puede ser negativo.");
                return;
            }

            // agregar libro
            Libro libro = new Libro(
                    Integer.parseInt(txtId.getText()),
                    txtTitulo.getText(),
                    txtAutor.getText(),
                    txtCategoria.getText(),
                    Integer.parseInt(txtStock.getText()),
                    rootPaneCheckingEnabled
            );

            libroCtrl.agregarLibro(libro);
            cargarTabla();
            limpiar(txtId, txtTitulo, txtAutor, txtCategoria, txtStock);
        });


        btnModificar.addActionListener(e -> {

            //VALIDAR CAMPOS VACÍOS Y TIPOS
            if (txtId.getText().isEmpty() ||
                txtTitulo.getText().isEmpty() ||
                txtAutor.getText().isEmpty() ||
                txtCategoria.getText().isEmpty() ||
                txtStock.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Completa todos los campos.");
                return;
            }

            try {
                Integer.parseInt(txtId.getText());
                Integer.parseInt(txtStock.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ID y Stock deben ser numéricos.");
                return;
            }

            boolean ok = libroCtrl.modificarLibro(
                    Integer.parseInt(txtId.getText()),
                    txtTitulo.getText(),
                    txtAutor.getText(),
                    txtCategoria.getText(),
                    Integer.parseInt(txtStock.getText())
            );

            if (ok) {
                cargarTabla();
                limpiar(txtId, txtTitulo, txtAutor, txtCategoria, txtStock);
            } else {
                JOptionPane.showMessageDialog(this, "Libro no encontrado.");
            }
        });


        btnEliminar.addActionListener(e -> {

            //VALIDAR ID NUMÉRICO
            try {
                Integer.parseInt(txtId.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
                return;
            }

            if (libroCtrl.eliminarLibro(Integer.parseInt(txtId.getText()))) {
                cargarTabla();
                limpiar(txtId, txtTitulo, txtAutor, txtCategoria, txtStock);
            } else {
                JOptionPane.showMessageDialog(this, "No existe un libro con ese ID.");
            }
        });
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Libro l : libroCtrl.getListaLibros()) {
            modelo.addRow(new Object[]{l.getId(), l.getTitulo(), l.getAutor(),
                    l.getCategoria(), l.getStock()});
        }
    }

    private void limpiar(JTextField... campos) {
        for (JTextField c : campos) c.setText("");
    }
}

