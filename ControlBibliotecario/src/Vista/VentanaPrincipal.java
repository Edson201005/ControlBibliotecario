package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Controlador.LibroControlador;
import Controlador.PrestamoControlador;
import Controlador.UsuarioControlador;

public class VentanaPrincipal extends JFrame {

    private UsuarioControlador usuarioCtrl = new UsuarioControlador();
    private PrestamoControlador prestamoCtrl = new PrestamoControlador();
    private LibroControlador libroCtrl = new LibroControlador();

    public VentanaPrincipal() {

        setTitle("Menú Principal");
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // PANEL DE FONDO 
        JPanel fondo = new JPanel() {
            Image bg = new ImageIcon(
                    getClass().getResource("/recursos/biblioteca.jpg")
            ).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };

        fondo.setLayout(new BorderLayout());
        add(fondo);

        JLabel titulo = new JLabel("BIBLIOTECA UNIVERSAL", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
            }
        };

        titulo.setFont(new Font("Georgia", Font.BOLD, 42));
        titulo.setForeground(Color.WHITE);

        JPanel tituloPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(0, 0, 0, 130)); // panel semitransparente
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };

        tituloPanel.setOpaque(false);
        tituloPanel.setLayout(new BorderLayout());
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));
        tituloPanel.add(titulo, BorderLayout.CENTER);

        fondo.add(tituloPanel, BorderLayout.NORTH);

        JPanel card = new JPanel();
        card.setOpaque(false);
        card.setLayout(new GridLayout(3, 1, 20, 20));
        card.setBorder(BorderFactory.createEmptyBorder(40, 160, 40, 160));

        fondo.add(card, BorderLayout.CENTER);

        card.add(crearBoton("Registro de Libros", e ->
                new LibrosFrame(libroCtrl).setVisible(true)
        ));

        card.add(crearBoton("Registro de Usuario y Préstamo", e ->
                new RegistroUsuarioFrame(usuarioCtrl, prestamoCtrl, libroCtrl).setVisible(true)
        ));

        card.add(crearBoton("Gestión de Préstamos / Devoluciones", e ->
                new GestionDePrestamosFrame(prestamoCtrl, libroCtrl).setVisible(true)
        ));
    }

    private JButton crearBoton(String texto, ActionListener accion) {

        JButton btn = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color base = new Color(239, 164, 96, 215);     // naranja cálido
                Color hover = new Color(214, 139, 69, 230);    // naranja profundo

                if (getModel().isRollover()) {
                    g2.setColor(hover);
                } else {
                    g2.setColor(base);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);
                super.paintComponent(g);
            }
        };

        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setForeground(Color.WHITE);

        btn.setPreferredSize(new Dimension(260, 55)); // delgados y más modernos

        btn.addActionListener(accion);

        return btn;
    }
}

