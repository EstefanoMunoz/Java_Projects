package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Esta ventana permite al usuario seleccionar entre dos exámenes disponibles
 * y luego ingresar al examen seleccionado. Está diseñada con un layout simple
 * y opciones claramente visibles.
 */
public class GUI_SeleccionarExamen extends JFrame {

    // ==========================
    // Componentes de la interfaz
    // ==========================

    private JButton botonSelectExamen1;        // Botón para seleccionar el Examen 1
    private JButton botonSelectExamen2;        // Botón para seleccionar el Examen 2
    private JButton botonIngresarExamen;       // Botón para ingresar al examen seleccionado

    private JLabel etiquetaExamen1;            // Texto "Examen 1:"
    private JLabel etiquetaExamen2;            // Texto "Examen 2:"
    private JLabel etiquetaSeleccionarExamen;  // Título superior

    private JPanel panel_FlowLayout_1;         // Panel con Examen 1 y su botón
    private JPanel panel_FlowLayout_2;         // Panel con Examen 2 y su botón
    private JPanel panel_BoxLayout;            // Panel principal con diseño vertical

    // ==========================
    // Constructor
    // ==========================

    public GUI_SeleccionarExamen() {
        // Configuración básica de la ventana
        setTitle("Seleccionar Examen");
        setSize(500, 350);
        setLocationRelativeTo(null);        // Centrada en pantalla
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --------------------------
        // Panel principal (BoxLayout)
        // --------------------------

        panel_BoxLayout = new JPanel();
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));
        panel_BoxLayout.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        panel_BoxLayout.setBackground(Color.WHITE);
        setContentPane(panel_BoxLayout);

        // --------------------------
        // Título superior
        // --------------------------

        etiquetaSeleccionarExamen = new JLabel("Seleccionar Examen");
        etiquetaSeleccionarExamen.setFont(new Font("Arial", Font.BOLD, 22));
        etiquetaSeleccionarExamen.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel_BoxLayout.add(etiquetaSeleccionarExamen);

        panel_BoxLayout.add(Box.createRigidArea(new Dimension(0, 30))); // Espaciado vertical

        // --------------------------
        // Primer bloque: Examen 1
        // --------------------------

        panel_FlowLayout_1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel_FlowLayout_1.setBackground(Color.WHITE);

        etiquetaExamen1 = new JLabel("Examen 1:");
        etiquetaExamen1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        botonSelectExamen1 = new JButton("Seleccionar");

        panel_FlowLayout_1.add(etiquetaExamen1);
        panel_FlowLayout_1.add(botonSelectExamen1);
        panel_BoxLayout.add(panel_FlowLayout_1);

        // --------------------------
        // Segundo bloque: Examen 2
        // --------------------------

        panel_FlowLayout_2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel_FlowLayout_2.setBackground(Color.WHITE);

        etiquetaExamen2 = new JLabel("Examen 2:");
        etiquetaExamen2.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        botonSelectExamen2 = new JButton("Seleccionar");

        panel_FlowLayout_2.add(etiquetaExamen2);
        panel_FlowLayout_2.add(botonSelectExamen2);
        panel_BoxLayout.add(panel_FlowLayout_2);

        panel_BoxLayout.add(Box.createRigidArea(new Dimension(0, 30))); // Espacio vertical

        // --------------------------
        // Botón inferior para ingresar
        // --------------------------

        botonIngresarExamen = new JButton("Ingresar al Examen");
        botonIngresarExamen.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonIngresarExamen.setPreferredSize(new Dimension(200, 40));
        botonIngresarExamen.setMaximumSize(new Dimension(200, 40));
        panel_BoxLayout.add(botonIngresarExamen);
    }

    // ==========================
    // Getters requeridos por el controlador
    // ==========================

    public JButton getBotonSelectExamen1() {
        return botonSelectExamen1;
    }

    public JButton getBotonSelectExamen2() {
        return botonSelectExamen2;
    }

    public JButton getBotonIngresarExamen() {
        return botonIngresarExamen;
    }

    // ==========================
    // Métodos para añadir eventos
    // ==========================

    public void addEvent_BotonSelectExamen1(ActionListener listener) {
        botonSelectExamen1.addActionListener(listener);
    }

    public void addEvent_BotonSelectExamen2(ActionListener listener) {
        botonSelectExamen2.addActionListener(listener);
    }

    public void addEvent_BotonIngresarExamen(ActionListener listener) {
        botonIngresarExamen.addActionListener(listener);
    }
}
