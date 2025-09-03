package Vista;

// Importar las Clases Swing y AWT.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GUI_SeleccionarExamen extends JFrame {
 
    // Atributos privados:

    // Componentes

    private JButton botonSelectExamen1;     // Sera manipulado afuera en el controlador por un metodo.
    private JButton botonSelectExamen2;     // Sera manipulado afuera en el controlador por un metodo.
    private JButton botonIngresarExamen;    // Sera manipulado afuera en el controlador por un metodo.

    private JLabel etiquetaExamen1;
    private JLabel etiquetaExamen2;
    private JLabel etiquetaSeleccionarExamen;

    private JPanel panel_FlowLayout_1;
    private JPanel panel_FlowLayout_2;
    private JPanel panel_FlowLayout_3;

    private JPanel panel_BoxLayout;

    // Constructor de la ventana.
    public GUI_SeleccionarExamen() {

        // Configuración de la ventana

        setSize(300,200);        // Tamaño de la ventana
        setTitle("Seleccionar Examen"); // Titulo de la ventana.
        setLocationRelativeTo(null);        // Spawneara en el centro.
        setResizable(false);        // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(300,200)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes

        // Configuración de componentes "Boton"
        botonSelectExamen1 = new JButton("Seleccionar");
        botonSelectExamen2 = new JButton("Seleccionar");
        botonIngresarExamen = new JButton("Ingresar al Examen");

        // Configuración de componentes "etiqueta"
        etiquetaSeleccionarExamen = new JLabel("Seleccionar Examen", JLabel.CENTER);
        etiquetaExamen1 = new JLabel("Examen 1: ");
        etiquetaExamen2 = new JLabel("Examen 2: ");

        // Configuración y organización de los componentes en los paneles.
            
        // Panel "panel_FlowLayout_1"
        panel_FlowLayout_1 = new JPanel(new FlowLayout());    // Creo el panel 1 con el Layout tipo "FlowLayout".
        panel_FlowLayout_1.setBackground(Color.WHITE);

        panel_FlowLayout_1.add(etiquetaExamen1);
        panel_FlowLayout_1.add(botonSelectExamen1);
        
        // Panel "panel_FlowLayout_2"
        panel_FlowLayout_2 = new JPanel(new FlowLayout());    // Creo el panel 2 con el Layout tipo "FlowLayout".
        panel_FlowLayout_2.setBackground(Color.WHITE);

        panel_FlowLayout_2.add(etiquetaExamen2);
        panel_FlowLayout_2.add(botonSelectExamen2);
        
        // Panel "panel_FlowLayout_3"
        panel_FlowLayout_3 = new JPanel(new FlowLayout());
        panel_FlowLayout_3.setBackground(Color.WHITE);

        panel_FlowLayout_3.add(botonIngresarExamen);

        // Panel "panel_BoxLayout"
        panel_BoxLayout = new JPanel();     // Creo el panel. 
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));  /* Configuro el Layout
        con "BoxLayout", especificandole que el contenedor padre de este layout es "panel_BoxLayout" y que se
        cree verticalmente.*/

        panel_BoxLayout.setBackground(Color.WHITE);

        panel_BoxLayout.add(panel_FlowLayout_1);
        panel_BoxLayout.add(panel_FlowLayout_2);
        
        // Configurar y organizar los componentes en la ventana.
        add(etiquetaSeleccionarExamen, BorderLayout.NORTH);
        add(panel_BoxLayout, BorderLayout.CENTER);
        add(panel_FlowLayout_3, BorderLayout.SOUTH);
    }

    /*public static void main(String[] args) {
        GUI_SeleccionarExamen x = new GUI_SeleccionarExamen();
        x.setVisible(true);
    }*/

    // Metodos getters

    // Metodos publicos diponibles sobre los componentes: Se usaran en el controlador.

    // Respecto al "BotonSelectExamen1"
    public void addEvent_BotonSelectExamen1(ActionListener evento) {
        botonSelectExamen1.addActionListener(evento);
    }

    // Respecto al "BotonSelectExamen2"
    public void addEvent_BotonSelectExamen2(ActionListener evento) {
        botonSelectExamen2.addActionListener(evento);
    }

    // Respecto al "BotonIngresarExamen"
    public void addEvent_BotonIngresarExamen(ActionListener evento) {
        botonIngresarExamen.addActionListener(evento);
    }
    
}