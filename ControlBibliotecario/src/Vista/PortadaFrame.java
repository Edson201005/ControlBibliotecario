package Vista;

import javax.swing.*;
import java.awt.*;

public class PortadaFrame extends JFrame {

    public PortadaFrame() {
        setTitle("Biblioteca Universal");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel con imagen de fondo
        JPanel fondoPanel = new JPanel() {
            private Image imagen = new ImageIcon(
                getClass().getResource("/recursos/biblioteca.jpg")
            ).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
            }
        };
        fondoPanel.setLayout(new BorderLayout());

        JButton btnEntrar = new JButton("Entrar al sistema") {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Colores cálidos combinados con tu imagen
                Color base = new Color(239, 164, 96, 220);   // naranja suave
                Color hover = new Color(214, 139, 69, 230);  // naranja más fuerte

                if (getModel().isRollover()) {
                    g2.setColor(hover);
                } else {
                    g2.setColor(base);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                super.paintComponent(g);
            }
        };

        // Ajustes del botón
        btnEntrar.setOpaque(false);
        btnEntrar.setContentAreaFilled(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setFocusPainted(false);

        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setPreferredSize(new Dimension(200, 45));

        // Acción del botón
        btnEntrar.addActionListener(e -> {
            new VentanaPrincipal().setVisible(true);
            dispose();
        });

        // Padding para que no pegue al borde
        JPanel panelBoton = new JPanel();
        panelBoton.setOpaque(false);
        panelBoton.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panelBoton.add(btnEntrar);

        fondoPanel.add(panelBoton, BorderLayout.SOUTH);

        setContentPane(fondoPanel);
    }
}