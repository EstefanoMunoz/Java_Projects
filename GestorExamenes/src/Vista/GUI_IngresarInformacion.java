package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GUI_IngresarInformacion extends JFrame {

    // Atributos privados

    // Atributos para la ventana

    private JLabel etiquetaNombre;
    private JLabel etiquetaRut;
    private JLabel etiquetaFecha;
    private JLabel etiquetaCarrera;
    private JLabel etiquetaIngresarInformacion;

    private JTextField campoNombre;
    private JTextField campoRut;
    private JTextField campoFecha;
    private JTextField campoCarrera;

    private JButton botonContinuar;

    private JPanel panel_BoxLayout;

    private JPanel panel_FlowLayout_1;
    private JPanel panel_FlowLayout_2;
    private JPanel panel_FlowLayout_3;
    private JPanel panel_FlowLayout_4;
    private JPanel panel_FlowLayout_5;

    // Constructor
    public GUI_IngresarInformacion() {

        // Configuración de la Ventana

        setSize(300,220);          // Tamaño de la ventana
        setTitle("Ingresar Información"); // Titulo de la ventana.
        setLocationRelativeTo(null);          // Spawneara en el centro.
        setResizable(false);          // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(250,200)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.
    
        // Configuración y Creación de componentes
        
        // Configuración de "botones"
        botonContinuar = new JButton("Continuar");

        // Configuración de "Etiquetas"
        etiquetaNombre = new JLabel("Nombre: ");
        etiquetaRut = new JLabel("Rut: ");
        etiquetaFecha = new JLabel("Fecha: ");
        etiquetaCarrera = new JLabel("Carrera: ");
        etiquetaIngresarInformacion = new JLabel("Ingresar Información", JLabel.CENTER);
        
        // Configuración de "Campos de texto"
        campoNombre = new JTextField(10);
        campoRut =  new JTextField(10);
        campoFecha = new JTextField(10);
        campoCarrera = new JTextField(10);

        // Configuración y organización de los componentes en los paneles.

        // Configurar el layout de los paneles del tipo "FlowLayout"
        panel_FlowLayout_1 = new JPanel(new FlowLayout());
        panel_FlowLayout_1.setBackground(Color.WHITE);
        panel_FlowLayout_1.add(etiquetaNombre);
        panel_FlowLayout_1.add(campoNombre);

        panel_FlowLayout_2 = new JPanel(new FlowLayout());
        panel_FlowLayout_2.setBackground(Color.WHITE);
        panel_FlowLayout_2.add(etiquetaRut);
        panel_FlowLayout_2.add(campoRut);

        panel_FlowLayout_3 = new JPanel(new FlowLayout());
        panel_FlowLayout_3.setBackground(Color.WHITE);
        panel_FlowLayout_3.add(etiquetaFecha);
        panel_FlowLayout_3.add(campoFecha);

        panel_FlowLayout_4 = new JPanel(new FlowLayout());
        panel_FlowLayout_4.setBackground(Color.WHITE);
        panel_FlowLayout_4.add(etiquetaCarrera);
        panel_FlowLayout_4.add(campoCarrera);

        panel_FlowLayout_5 = new JPanel(new FlowLayout());
        panel_FlowLayout_5.setBackground(Color.WHITE);
        panel_FlowLayout_5.add(botonContinuar);

        // Configurar el layout del panel "panel_BoxLayout"
        panel_BoxLayout = new JPanel();
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));
        panel_BoxLayout.setBackground(Color.WHITE);

        panel_BoxLayout.add(panel_FlowLayout_1);    // Agrego el panel: "Nombre:  -------"
        panel_BoxLayout.add(panel_FlowLayout_2);    // Agrego el panel: "Rut:     -------"
        panel_BoxLayout.add(panel_FlowLayout_3);    // Agrego el panel: "Fecha:   -------"
        panel_BoxLayout.add(panel_FlowLayout_4);    // Agrego el panel: "Carrera: -------"
        panel_BoxLayout.add(panel_FlowLayout_5);    // Agrego el boton: "Continuar"

        // Configurar y organizar los componentes en la ventana.
        add(etiquetaIngresarInformacion, BorderLayout.NORTH);
        add(panel_BoxLayout);

    }

    /*public static void main(String[] args) {
        GUI_IngresarInformacion x = new GUI_IngresarInformacion();
        x.setVisible(true);
    }*/

    // Metodos getter
    /*Notas: Evitar las siguientes malas practicas al definir getters en clases "ventana"...
     * - Crear getters para los componentes. Eso obliga a modificarlos a nuestro antojo en el "controlador", lo
     * que daña el pilar del "encapsulamiento" (limitar la clase u objeto a ciertas cosas solamente).
     * - 
    */

    // Definición de metodos que asignaran "oyentes" a botones.
    public void addEvent_BotonContinuar(ActionListener evento) {
        botonContinuar.addActionListener(evento);
    }

    // No usare estos getters del texto de los campos, pero los defini por si acaso.

    public String getTextoCampoNombre() {
        return campoNombre.getText();
    }

    public String getTextoCampoRut() {
        return campoRut.getText();
    }

    public String getTextoCampoFecha() {
        return campoFecha.getText();
    }

    public String getTextoCampoCarrera() {
        return campoCarrera.getText();
    }

}