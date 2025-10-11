package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Esta ventana aparece al finalizar completamente el sistema.
 * Muestra un mensaje de despedida y permite cerrar el programa con un botón.
 */
public class GUI_FinalizarPrograma extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    private JButton botonFinalizarPrograma;       // Botón que cierra el programa
    private JLabel mensajeFinal;                  // Mensaje de agradecimiento
    private JPanel panelPrincipal;                // Panel contenedor principal

    // ==========================
    // Constructor
    // ==========================

    public GUI_FinalizarPrograma() {

        // --------------------------
        // Configuración de la ventana
        // --------------------------

        setSize(300, 180);                          // Dimensiones de la ventana
        setTitle("Finalizar Programa");            // Título de la ventana
        setLocationRelativeTo(null);                // Aparece centrada
        setResizable(false);                        // No permite redimensionar
        setDefaultCloseOperation(EXIT_ON_CLOSE);    // Termina el programa al cerrar

        // --------------------------
        // Panel principal con diseño vertical
        // --------------------------

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        // --------------------------
        // Mensaje de cierre
        // --------------------------

        mensajeFinal = new JLabel("Gracias por usar el sistema", JLabel.CENTER);
        mensajeFinal.setFont(new Font("Arial", Font.PLAIN, 16));
        mensajeFinal.setAlignmentX(Component.CENTER_ALIGNMENT);

        // --------------------------
        // Botón para finalizar
        // --------------------------

        botonFinalizarPrograma = new JButton("Finalizar Programa");
        botonFinalizarPrograma.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonFinalizarPrograma.setPreferredSize(new Dimension(200, 40));
        botonFinalizarPrograma.setMaximumSize(new Dimension(220, 40));

        // --------------------------
        // Agregar componentes al panel
        // --------------------------

        panelPrincipal.add(mensajeFinal);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20))); // Espacio entre mensaje y botón
        panelPrincipal.add(botonFinalizarPrograma);
    }

    // ==========================
    // Método para añadir evento al botón desde el controlador
    // ==========================

    public void addEvent_botonFinalizarPrograma(ActionListener evento) {
        botonFinalizarPrograma.addActionListener(evento);
    }
}