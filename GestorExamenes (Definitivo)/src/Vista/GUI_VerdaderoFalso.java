package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Esta ventana se creará una vez, y funcionará como esqueleto para no tener que crear varios objetos de esta
 * ventana y tener que llevar una referencia de cada uno. Entonces, por cada que se quiera mostrar una ventana de
 * la pregunta, esta tomará este esqueleto y mostrará los datos de la pregunta anterior o posterior.
 */
public class GUI_VerdaderoFalso extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    private JTextArea cuadroPregunta;           // Muestra la pregunta en pantalla

    private JButton botonA;                     // Opción a: Verdadero
    private JButton botonB;                     // Opción b: Falso

    private JButton botonAtras;                 // Botón para retroceder a la pregunta anterior
    private JButton botonDinamico;              // Botón que cambia entre "Siguiente" y "Enviar Respuestas"

    private JPanel panelPrincipal;              // Panel contenedor principal
    private JPanel panelOpciones;               // Panel para las opciones (botones de respuesta)
    private JPanel panelNavegacion;             // Panel inferior con botones de navegación

    private String comandoA;                    // Comando asociado al botón A
    private String comandoB;                    // Comando asociado al botón B

    private final Color COLOR_SELECCIONADO = new Color(144, 238, 144); // Verde
    private final Color COLOR_NORMAL = UIManager.getColor("Button.background");

    // ==========================
    // Constructor
    // ==========================
    

    public GUI_VerdaderoFalso() {

        // --------------------------
        // Configuración de la Ventana
        // --------------------------

        setSize(500, 300);                                // Tamaño de la ventana
        setTitle("Examen");                               // Título de la ventana
        setLocationRelativeTo(null);                      // Centrada en pantalla
        setResizable(false);                              // No redimensionable
        setDefaultCloseOperation(EXIT_ON_CLOSE);          // Cierre automático al cerrar

        // --------------------------
        // Panel Principal (estructura vertical)
        // --------------------------

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        // --------------------------
        // Cuadro de Pregunta
        // --------------------------

        cuadroPregunta = new JTextArea();
        cuadroPregunta.setEditable(false);            // No se puede editar
        cuadroPregunta.setLineWrap(true);             // Ajuste de línea automático
        cuadroPregunta.setWrapStyleWord(true);        // Corte por palabras completas
        cuadroPregunta.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cuadroPregunta.setBackground(Color.WHITE);
        cuadroPregunta.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        cuadroPregunta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100)); // Altura máxima visible

        panelPrincipal.add(cuadroPregunta);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20))); // Espacio vertical

        // --------------------------
        // Panel de Opciones (botones a y b)
        // --------------------------

        panelOpciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        panelOpciones.setBackground(Color.WHITE);

        botonA = new JButton("a) Verdadero");
        botonB = new JButton("b) Falso");

        // Estilo visual al seleccionar un botón
        botonA.addActionListener(e -> {
            botonA.setBackground(COLOR_SELECCIONADO);
            botonB.setBackground(COLOR_NORMAL);
        });

        botonB.addActionListener(e -> {
            botonB.setBackground(COLOR_SELECCIONADO);
            botonA.setBackground(COLOR_NORMAL);
        });

        panelOpciones.add(botonA);
        panelOpciones.add(botonB);

        panelPrincipal.add(panelOpciones);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 30))); // Espacio vertical

        // --------------------------
        // Panel de Navegación (botón Atrás y botón Siguiente)
        // --------------------------

        panelNavegacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        panelNavegacion.setBackground(Color.WHITE);

        botonAtras = new JButton("Atrás");
        botonDinamico = new JButton("Siguiente");

        panelNavegacion.add(botonAtras);
        panelNavegacion.add(botonDinamico);

        panelPrincipal.add(panelNavegacion);
    }

    // ==========================
    // Métodos requeridos por el controlador
    // ==========================

    public void setText_CuadroPregunta(String pregunta, String alternativas) {
        cuadroPregunta.setText(pregunta); // Solo se muestra la pregunta (las alternativas son fijas)
    }

    public void addActionComand_BotonA(String comando) {
        botonA.setActionCommand(comando);  // Se asocia un valor a la acción del botón A
        this.comandoA = comando;
    }

    public void addActionComand_BotonB(String comando) {
        botonB.setActionCommand(comando);  // Se asocia un valor a la acción del botón B
        this.comandoB = comando;
    }

    public String get_ActionComand_BotonA() {
        return this.comandoA; // Devuelve el comando asociado al botón A
    }

    public String get_ActionComand_BotonB() {
        return this.comandoB; // Devuelve el comando asociado al botón B
    }

    public void setText_BotonDinamico(String texto) {
        botonDinamico.setText(texto); // Cambia el texto del botón según el contexto (Siguiente o Enviar)
    }
    public void resetSeleccion() {
        botonA.setBackground(COLOR_NORMAL);
        botonB.setBackground(COLOR_NORMAL);
    }
    // ==========================
    // Getters requeridos por el controlador
    // ==========================

    public JTextArea getCuadroPregunta() {
        return cuadroPregunta;
    }

    public JButton getBotonA() {
        return botonA;
    }

    public JButton getBotonB() {
        return botonB;
    }

    public JButton getBotonAtras() {
        return botonAtras;
    }

    public JButton getBotonDinamico() {
        return botonDinamico;
    }

    public void addEvent_BotonA(ActionListener listener) {
        botonA.addActionListener(listener);
    }

    public void addEvent_BotonB(ActionListener listener) {
        botonB.addActionListener(listener);
    }

    public void addEvent_BotonAtras(ActionListener listener) {
        botonAtras.addActionListener(listener);
    }

    public void addEvent_BotonDinamico(ActionListener listener) {
        botonDinamico.addActionListener(listener);
    }
}