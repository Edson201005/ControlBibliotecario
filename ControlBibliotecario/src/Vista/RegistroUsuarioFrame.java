package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import Controlador.UsuarioControlador;
import Controlador.PrestamoControlador;
import Controlador.LibroControlador;

import Modelo.Usuario;
import Modelo.Libro;
import Modelo.Prestamo;

public class RegistroUsuarioFrame extends JFrame {

    private UsuarioControlador usuarioCtrl;
    private PrestamoControlador prestamoCtrl;
    private LibroControlador libroCtrl;

    private DefaultTableModel modeloUsuarios;

    public RegistroUsuarioFrame(UsuarioControlador uCtrl,
                                PrestamoControlador pCtrl,
                                LibroControlador lCtrl) {

        this.usuarioCtrl = uCtrl;
        this.prestamoCtrl = pCtrl;
        this.libroCtrl = lCtrl;

        setTitle("Registro de Usuario y Préstamo");
        setSize(950, 600);
        setLocationRelativeTo(null);

        // PANEL DE FONDO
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

        // FORMULARIO 
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(true);
        form.setBackground(new Color(255, 255, 255, 200));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // CAMPOS
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtTelefono = new JTextField();
        JTextField txtCorreo = new JTextField();
        JTextField txtDireccion = new JTextField();
        JTextField txtIdLibro = new JTextField();
        JTextField txtDias = new JTextField();

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("ID Usuario:"), gbc);
        gbc.gridx = 1;
        form.add(txtId, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 3;
        form.add(txtNombre, gbc);
        row++;

        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        form.add(txtTelefono, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 3;
        form.add(txtCorreo, gbc);
        row++;

        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        form.add(txtDireccion, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("ID Libro:"), gbc);
        gbc.gridx = 3;
        form.add(txtIdLibro, gbc);
        row++;

        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Días préstamo:"), gbc);
        gbc.gridx = 1;
        form.add(txtDias, gbc);
        row++;

        // BOTONES
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        botones.setOpaque(false);

        JButton btnRegistrar = new JButton("Registrar Usuario y Préstamo");
        JButton btnModificar = new JButton("Modificar Usuario");
        JButton btnEliminar = new JButton("Eliminar Usuario");

        botones.add(btnRegistrar);
        botones.add(btnModificar);
        botones.add(btnEliminar);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 4;
        form.add(botones, gbc);

        fondo.add(form, BorderLayout.NORTH);

        modeloUsuarios = new DefaultTableModel(
                new String[]{"ID","Nombre","Teléfono","Correo","Dirección"}, 0
        );

        JTable tablaUsuarios = new JTable(modeloUsuarios);
        tablaUsuarios.setRowHeight(25);
        tablaUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaUsuarios.getTableHeader().setBackground(new Color(230, 230, 230));

        fondo.add(new JScrollPane(tablaUsuarios), BorderLayout.CENTER);

        cargarUsuarios();
        //TABLA
        tablaUsuarios.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                txtId.setText(modeloUsuarios.getValueAt(fila, 0).toString());
                txtNombre.setText(modeloUsuarios.getValueAt(fila, 1).toString());
                txtTelefono.setText(modeloUsuarios.getValueAt(fila, 2).toString());
                txtCorreo.setText(modeloUsuarios.getValueAt(fila, 3).toString());
                txtDireccion.setText(modeloUsuarios.getValueAt(fila, 4).toString());
            }
        });

        btnRegistrar.addActionListener(e -> {

            //Validar campos vacíos
            if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() ||
                txtTelefono.getText().isEmpty() || txtCorreo.getText().isEmpty() ||
                txtDireccion.getText().isEmpty() || txtIdLibro.getText().isEmpty() ||
                txtDias.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Completa todos los campos.");
                return;
            }

            //Validar campos numéricos
            try {
                Integer.parseInt(txtId.getText());
                Integer.parseInt(txtIdLibro.getText());
                Integer.parseInt(txtDias.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ID Usuario, ID Libro y Días deben ser numéricos.");
                return;
            }

            //Validar teléfono
            if (!txtTelefono.getText().matches("\\d{8,10}")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe tener entre 8 y 10 números.");
                return;
            }

            //Validar correo
            if (!txtCorreo.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
                JOptionPane.showMessageDialog(this, "Correo electrónico inválido.");
                return;
            }

            //Validar que días de préstamo sean > 0
            if (Integer.parseInt(txtDias.getText()) <= 0) {
                JOptionPane.showMessageDialog(this, "Los días de préstamo deben ser mayores a 0.");
                return;
            }

            //Validar que el libro existe
            int idLibro = Integer.parseInt(txtIdLibro.getText());
            Libro libro = libroCtrl.buscarLibro(idLibro);

            if (libro == null) {
                JOptionPane.showMessageDialog(this, "El libro no existe.");
                return;
            }

            //Validar stock > 0
            if (libro.getStock() <= 0) {
                JOptionPane.showMessageDialog(this, "No hay stock disponible.");
                return;
            }

            // SI TODO OK → Registrar usuario
            Usuario u = new Usuario(
                    Integer.parseInt(txtId.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    txtDireccion.getText()
            );

            usuarioCtrl.agregarUsuario(u);

            modeloUsuarios.addRow(new Object[]{
                    u.getId(), u.getNombre(), u.getTelefono(), u.getCorreo(), u.getDireccion()
            });

            // Registrar préstamo
            Prestamo p = new Prestamo(
                    idLibro,
                    u.getNombre(),
                    Integer.parseInt(txtDias.getText())
            );

            prestamoCtrl.agregarPrestamo(p);
            libro.disminuirStock();
            libroCtrl.guardarCambios();

            JOptionPane.showMessageDialog(this,
                    "Préstamo registrado.\nFecha entrega: " + p.getFechaEntrega());
        });

        btnModificar.addActionListener(e -> {

            // Validar vacíos
            if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() ||
                txtTelefono.getText().isEmpty() || txtCorreo.getText().isEmpty() ||
                txtDireccion.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Completa todos los campos para modificar.");
                return;
            }

            //Validar ID numérico
            try {
                Integer.parseInt(txtId.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ID de usuario inválido.");
                return;
            }

            //Validar teléfono numerico
            if (!txtTelefono.getText().matches("\\d{8,10}")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe tener entre 8 y 10 números.");
                return;
            }

            //Validar correo
            if (!txtCorreo.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
                JOptionPane.showMessageDialog(this, "Correo inválido.");
                return;
            }

            boolean ok = usuarioCtrl.modificarUsuario(
                    Integer.parseInt(txtId.getText()),
                    txtNombre.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    txtDireccion.getText()
            );

            if (ok) {
                cargarUsuarios();
                JOptionPane.showMessageDialog(this, "Usuario modificado.");
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado.");
            }
        });

        btnEliminar.addActionListener(e -> {

            //Validar ID numérico
            try {
                Integer.parseInt(txtId.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
                return;
            }

            boolean ok = usuarioCtrl.eliminarUsuario(Integer.parseInt(txtId.getText()));

            if (ok) {
                cargarUsuarios();
                JOptionPane.showMessageDialog(this, "Usuario eliminado.");
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado.");
            }
        });
    }

    private void cargarUsuarios() {
        modeloUsuarios.setRowCount(0);
        for (Usuario u : usuarioCtrl.getListaUsuarios()) {
            modeloUsuarios.addRow(new Object[]{
                    u.getId(), u.getNombre(), u.getTelefono(), u.getCorreo(), u.getDireccion()
            });
        }
    }
}
