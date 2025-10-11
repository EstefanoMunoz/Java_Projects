package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Esta ventana permite al estudiante ingresar sus datos personales antes de iniciar el examen.
 * Se solicita nombre, RUT, fecha y carrera, y se valida desde el controlador.
 */
public class GUI_IngresarInformacion extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    // Etiquetas que identifican cada campo a completar
    private JLabel etiquetaNombre;
    private JLabel etiquetaRut;
    private JLabel etiquetaFecha;
    private JLabel etiquetaCarrera;
    private JLabel etiquetaIngresarInformacion;

    // Campos de texto donde el usuario digita su información
    private JTextField campoNombre;
    private JTextField campoRut;
    private JTextField campoFecha;
    private JTextField campoCarrera;

    // Botón que permite continuar luego de completar los datos
    private JButton botonContinuar;

    // Panel principal y contenedor de campos
    private JPanel panelPrincipal;
    private JPanel panelFormulario;

    // ==========================
    // Constructor
    // ==========================

    public GUI_IngresarInformacion() {

        // --------------------------
        // Configuración de la Ventana
        // --------------------------

        setTitle("Ingresar Información del Estudiante");  // Título que aparece en la ventana
        setSize(450, 350);                                // Dimensiones de la ventana
        setLocationRelativeTo(null);                      // Centrada en pantalla
        setResizable(false);                              // No se puede redimensionar
        setDefaultCloseOperation(EXIT_ON_CLOSE);          // Finaliza el programa al cerrar

        // --------------------------
        // Panel principal (estructura vertical)
        // --------------------------

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(20, 20));  // Espaciado entre secciones
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        // --------------------------
        // Título superior
        // --------------------------

        etiquetaIngresarInformacion = new JLabel("Ingresar Información", JLabel.CENTER);
        etiquetaIngresarInformacion.setFont(new Font("Arial", Font.BOLD, 22));
        panelPrincipal.add(etiquetaIngresarInformacion, BorderLayout.NORTH);

        // --------------------------
        // Panel del formulario de datos
        // --------------------------

        panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);              // Márgenes entre campos
        gbc.anchor = GridBagConstraints.WEST;                // Alineación izquierda

        // Fila 1: Nombre
        etiquetaNombre = new JLabel("Nombre:");
        campoNombre = new JTextField(20);
        agregarCampoFormulario(gbc, 0, etiquetaNombre, campoNombre);

        // Fila 2: RUT
        etiquetaRut = new JLabel("RUT:");
        campoRut = new JTextField(20);
        agregarCampoFormulario(gbc, 1, etiquetaRut, campoRut);

        // Fila 3: Fecha
        etiquetaFecha = new JLabel("Fecha:");
        campoFecha = new JTextField(20);
        agregarCampoFormulario(gbc, 2, etiquetaFecha, campoFecha);

        // Fila 4: Carrera
        etiquetaCarrera = new JLabel("Carrera:");
        campoCarrera = new JTextField(20);
        agregarCampoFormulario(gbc, 3, etiquetaCarrera, campoCarrera);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        // --------------------------
        // Botón inferior para continuar
        // --------------------------

        botonContinuar = new JButton("Continuar");
        botonContinuar.setPreferredSize(new Dimension(150, 35));

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(Color.WHITE);
        panelBoton.add(botonContinuar);

        panelPrincipal.add(panelBoton, BorderLayout.SOUTH);
    }

    // ==========================
    // Método auxiliar para construir el formulario
    // ==========================
    private void agregarCampoFormulario(GridBagConstraints gbc, int fila, JLabel etiqueta, JTextField campo) {
        etiqueta.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        gbc.gridx = 0;
        gbc.gridy = fila;
        panelFormulario.add(etiqueta, gbc);

        gbc.gridx = 1;
        panelFormulario.add(campo, gbc);
    }

    // ==========================
    // Getters requeridos por el controlador
    // ==========================

    public JTextField getCampoNombre() {
        return campoNombre;
    }

    public JTextField getCampoRut() {
        return campoRut;
    }

    public JTextField getCampoFecha() {
        return campoFecha;
    }

    public JTextField getCampoCarrera() {
        return campoCarrera;
    }

    public JButton getBotonContinuar() {
        return botonContinuar;
    }

    // Agrega funcionalidad al botón desde el controlador
    public void addEvent_BotonContinuar(ActionListener listener) {
        botonContinuar.addActionListener(listener);
    }
}