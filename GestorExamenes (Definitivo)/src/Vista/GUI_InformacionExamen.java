package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

/**
 * Esta ventana muestra información básica del examen antes de comenzarlo.
 * Se despliega el nombre del examen, asignatura, número total de preguntas,
 * y un desglose de los tipos de preguntas contenidas.
 */
public class GUI_InformacionExamen extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    private JLabel etiquetaInformacionExamen;     // Título principal de la ventana
    private JLabel etiquetaNombreExamen;          // Muestra el nombre del examen
    private JLabel etiquetaAsignatura;            // Muestra la asignatura
    private JLabel etiquetaTotalPreguntas;        // Muestra el número total de preguntas
    private JLabel etiquetaTipos;                 // Encabezado para el detalle de tipos de pregunta

    private JTextArea cuadroTiposdePregunta;      // Área donde se listan los tipos de preguntas
    private JButton botonContinuar;               // Botón para pasar al examen

    private JPanel panelPrincipal;                // Contenedor principal
    private JPanel panelContenido;                // Panel con las etiquetas informativas
    private JPanel panelBoton;                    // Panel con el botón inferior

    // ==========================
    // Constructor
    // ==========================

    public GUI_InformacionExamen() {
        // --------------------------
        // Configuración general de la ventana
        // --------------------------

        setTitle("Información del Examen");
        setSize(480, 350);
        setLocationRelativeTo(null);      // Centrada
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --------------------------
        // Panel principal con diseño de bordes
        // --------------------------

        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        // --------------------------
        // Título superior
        // --------------------------

        etiquetaInformacionExamen = new JLabel("Información del Examen", JLabel.CENTER);
        etiquetaInformacionExamen.setFont(new Font("Arial", Font.BOLD, 20));
        panelPrincipal.add(etiquetaInformacionExamen, BorderLayout.NORTH);

        // --------------------------
        // Panel central con detalles del examen
        // --------------------------

        panelContenido = new JPanel(new GridBagLayout());
        panelContenido.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Etiqueta nombre
        etiquetaNombreExamen = new JLabel("Nombre Examen: ");
        etiquetaNombreExamen.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelContenido.add(etiquetaNombreExamen, gbc);

        // Etiqueta asignatura
        gbc.gridy++;
        etiquetaAsignatura = new JLabel("Asignatura: ");
        etiquetaAsignatura.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelContenido.add(etiquetaAsignatura, gbc);

        // Etiqueta total preguntas
        gbc.gridy++;
        etiquetaTotalPreguntas = new JLabel("Total de Preguntas: ");
        etiquetaTotalPreguntas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelContenido.add(etiquetaTotalPreguntas, gbc);

        // Encabezado de tipos
        gbc.gridy++;
        etiquetaTipos = new JLabel("Tipos de Preguntas:");
        etiquetaTipos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panelContenido.add(etiquetaTipos, gbc);

        // Cuadro con los tipos de pregunta
        gbc.gridy++;
        cuadroTiposdePregunta = new JTextArea();
        cuadroTiposdePregunta.setRows(5);
        cuadroTiposdePregunta.setColumns(30);
        cuadroTiposdePregunta.setEditable(false);
        cuadroTiposdePregunta.setLineWrap(true);
        cuadroTiposdePregunta.setWrapStyleWord(true);
        cuadroTiposdePregunta.setBackground(Color.WHITE);
        cuadroTiposdePregunta.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        cuadroTiposdePregunta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cuadroTiposdePregunta.setMaximumSize(new Dimension(400, 100));
        panelContenido.add(cuadroTiposdePregunta, gbc);

        panelPrincipal.add(panelContenido, BorderLayout.CENTER);

        // --------------------------
        // Panel inferior con botón
        // --------------------------

        botonContinuar = new JButton("Continuar");
        botonContinuar.setPreferredSize(new Dimension(150, 35));

        panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(Color.WHITE);
        panelBoton.add(botonContinuar);

        panelPrincipal.add(panelBoton, BorderLayout.SOUTH);
    }

    // ==========================
    // Setters requeridos por el controlador
    // ==========================

    public void setText_NombreExamen(String texto) {
        etiquetaNombreExamen.setText("Nombre Examen: " + texto);
    }

    public void setText_Asignatura(String texto) {
        etiquetaAsignatura.setText("Asignatura: " + texto);
    }

    public void setText_TotalPreguntas(int total) {
        etiquetaTotalPreguntas.setText("Total de Preguntas: " + total);
    }

    public void setText_TiposdePregunta(Map<String, Integer> informacion) {
        StringBuilder resultado = new StringBuilder();
        for (Map.Entry<String, Integer> entry : informacion.entrySet()) {
            resultado.append("- ").append(entry.getKey()).append(": ")
                    .append(entry.getValue()).append(" preguntas\n");
        }
        cuadroTiposdePregunta.setText(resultado.toString());
    }

    // ==========================
    // Getters necesarios para el controlador
    // ==========================

    public JLabel getEtiquetaNombreExamen() {
        return etiquetaNombreExamen;
    }

    public JLabel getEtiquetaAsignatura() {
        return etiquetaAsignatura;
    }

    public JLabel getEtiquetaTotalPreguntas() {
        return etiquetaTotalPreguntas;
    }

    public JTextArea getCuadroTiposdePregunta() {
        return cuadroTiposdePregunta;
    }

    public JButton getBotonContinuar() {
        return botonContinuar;
    }

    // Permite conectar funcionalidad desde el controlador
    public void addEvent_BotonContinuar(ActionListener listener) {
        botonContinuar.addActionListener(listener);
    }
}
