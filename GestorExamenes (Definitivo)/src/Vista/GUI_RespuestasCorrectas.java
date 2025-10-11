package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Esta ventana se encarga de mostrar al usuario una revisión de la pregunta que acaba de responder,
 * incluyendo su respuesta, la respuesta correcta y si acertó o no. También permite avanzar o retroceder
 * entre preguntas.
 */
public class GUI_RespuestasCorrectas extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    private JTextArea cuadroPregunta;                 // Área de texto donde se muestra la pregunta

    private JLabel etiquetaRespuestaSeleccionada;     // Muestra la respuesta que seleccionó el usuario
    private JLabel etiquetaRespuestaCorrecta;         // Muestra cuál era la respuesta correcta
    private JLabel etiquetaRespuestaBuenaMala;        // Indica si fue correcta o incorrecta la respuesta

    private JButton botonAtras;                       // Botón para ir a la pregunta anterior
    private JButton botonDinamico;                    // Botón que cambia entre "Siguiente" y "Finalizar"

    private JPanel panelPrincipal;                    // Panel principal
    private JPanel panelRespuestas;                   // Panel que contiene las respuestas mostradas
    private JPanel panelNavegacion;                   // Panel de los botones inferiores

    // ==========================
    // Constructor
    // ==========================

    public GUI_RespuestasCorrectas() {

        // --------------------------
        // Configuración de la ventana
        // --------------------------

        setSize(500, 350);                                // Tamaño de la ventana
        setTitle("Revisión de Respuestas");               // Título de la ventana
        setLocationRelativeTo(null);                      // Aparece en el centro de la pantalla
        setResizable(false);                              // No se puede redimensionar
        setDefaultCloseOperation(EXIT_ON_CLOSE);          // Cierra la app al cerrar ventana

        // --------------------------
        // Panel principal
        // --------------------------

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        // --------------------------
        // Área de texto de la pregunta
        // --------------------------

        cuadroPregunta = new JTextArea("¿Cuál de las siguientes estructuras no permite elementos duplicados en Java?");
        cuadroPregunta.setEditable(false);               // Desactiva edición
        cuadroPregunta.setLineWrap(true);                // Ajusta líneas automáticamente
        cuadroPregunta.setWrapStyleWord(true);           // Rompe líneas solo entre palabras
        cuadroPregunta.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cuadroPregunta.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        cuadroPregunta.setBackground(Color.WHITE);
        panelPrincipal.add(cuadroPregunta);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20))); // Espacio vertical

        // --------------------------
        // Panel con etiquetas de resultados
        // --------------------------

        panelRespuestas = new JPanel();
        panelRespuestas.setLayout(new GridLayout(3, 1, 5, 5));
        panelRespuestas.setBackground(Color.WHITE);

        etiquetaRespuestaBuenaMala = new JLabel("Respuesta Correcta", JLabel.CENTER); // Por defecto, dice que fue correcta
        etiquetaRespuestaBuenaMala.setFont(new Font("Arial", Font.BOLD, 18));

        etiquetaRespuestaSeleccionada = new JLabel("Seleccionaste: a) ...");           // Se actualiza con lo que seleccionó el usuario
        etiquetaRespuestaSeleccionada.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        etiquetaRespuestaCorrecta = new JLabel("Respuesta correcta: b) ...");           // Se actualiza con la opción correcta
        etiquetaRespuestaCorrecta.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        panelRespuestas.add(etiquetaRespuestaBuenaMala);
        panelRespuestas.add(etiquetaRespuestaSeleccionada);
        panelRespuestas.add(etiquetaRespuestaCorrecta);

        panelPrincipal.add(panelRespuestas);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 30))); // Espacio antes de botones

        // --------------------------
        // Panel de navegación con botones
        // --------------------------

        panelNavegacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        panelNavegacion.setBackground(Color.WHITE);

        botonAtras = new JButton("Atrás");             // Regresa a la pregunta anterior
        botonDinamico = new JButton("Siguiente");      // Avanza a la siguiente pregunta o finaliza

        panelNavegacion.add(botonAtras);
        panelNavegacion.add(botonDinamico);

        panelPrincipal.add(panelNavegacion);
    }

    // ==========================
    // Métodos para actualizar el contenido desde el controlador
    // ==========================

    public void setText_CuadroPregunta(String texto) {
        this.cuadroPregunta.setText(texto);
    }

    public void setText_RespuestaSeleccionada(String texto) {
        this.etiquetaRespuestaSeleccionada.setText("Seleccionaste: " + texto);
    }

    public void setText_RespuestaCorrecta(String texto) {
        this.etiquetaRespuestaCorrecta.setText("Respuesta correcta: " + texto);
    }

    public void setText_RespuestaBuenaMala(String seleccionada, String correcta) {
        // Determina si la respuesta fue correcta o incorrecta
        if (seleccionada.equals(correcta)) {
            etiquetaRespuestaBuenaMala.setText("¡Respuesta Correcta!");
            etiquetaRespuestaBuenaMala.setForeground(new Color(0, 128, 0)); // Verde
        } else {
            etiquetaRespuestaBuenaMala.setText("Respuesta Incorrecta");
            etiquetaRespuestaBuenaMala.setForeground(Color.RED);
        }
    }

    public void setText_BotonDinamico(String texto) {
        botonDinamico.setText(texto);
    }

    // ==========================
    // Getters requeridos por el controlador
    // ==========================

    public JTextArea getCuadroPregunta() {
        return cuadroPregunta;
    }

    public JLabel getEtiquetaRespuestaBuenaMala() {
        return etiquetaRespuestaBuenaMala;
    }

    public JLabel getEtiquetaRespuestaSeleccionada() {
        return etiquetaRespuestaSeleccionada;
    }

    public JLabel getEtiquetaRespuestaCorrecta() {
        return etiquetaRespuestaCorrecta;
    }

    public JButton getBotonAtras() {
        return botonAtras;
    }

    public JButton getBotonDinamico() {
        return botonDinamico;
    }

    public void addEvent_BotonAtras(ActionListener listener) {
        botonAtras.addActionListener(listener);
    }

    public void addEvent_BotonDinamico(ActionListener listener) {
        botonDinamico.addActionListener(listener);
    }
}
