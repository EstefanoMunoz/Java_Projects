package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class GUI_InformacionExamen extends JFrame {

    // Atributos privados
    private JLabel etiquetaInformacionExamen;   // Su "String" sera modificado por un getter aqui.
    private JLabel etiquetaNombreExamen;        // Su "String" sera modificado por un getter aqui.
    private JLabel etiquetaAsignatura;          // Su "String" sera modificado por un getter aqui.
    private JLabel etiquetaTotalPreguntas;      // Su "String" sera modificado por un getter aqui.
    
    private JTextArea cuadroTiposdePregunta;    // Su "String" sera modificado por un getter aqui.

    private JButton botonContinuar;             // Se le asignara un oyente por un getter definido aqui, pero añadido en el controlador.

    private JPanel panel_BoxLayout;
    private JPanel panel_FlowLayout_1;
    private JPanel panel_FlowLayout_2;
    private JPanel panel_FlowLayout_3;
    private JPanel panel_FlowLayout_4;

    // Constructor
    public GUI_InformacionExamen() {

        // Configuración de la ventana

        setSize(320,220);        // Tamaño de la ventana -> width: ancho , height: altura
        setTitle("Información Examen"); // Titulo de la ventana.
        setLocationRelativeTo(null);        // Spawneara en el centro.
        setResizable(false);        // No se podra ajustar el tamaño con el cursor.
        //setMinimumSize(new Dimension(220,240)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes

        // Configuración de componentes "etiqueta"
        etiquetaInformacionExamen = new JLabel("Información Examen", JLabel.CENTER);
        
        etiquetaNombreExamen = new JLabel("", JLabel.LEFT);//"Nombre Examen: ...");
        //etiquetaNombreExamen.setAlignmentX(Component.LEFT_ALIGNMENT);    // Como lo contendre en un "BoxLayout", lo obligo a que centre el componente entero horizontalmente. -> No esta funcionando.
        
        etiquetaAsignatura = new JLabel("", JLabel.LEFT);//"Asignatura: ...");
        //etiquetaAsignatura.setAlignmentX(Component.LEFT_ALIGNMENT);      // Como lo contendre en un "BoxLayout", lo obligo a que centre el componente entero horizontalmente. -> No esta funcionando.
        
        etiquetaTotalPreguntas = new JLabel("", JLabel.LEFT);//"Total Preguntas: ...");
        //etiquetaTotalPreguntas.setAlignmentX(Component.LEFT_ALIGNMENT);  // Como lo contendre en un "BoxLayout", lo obligo a que centre el componente entero horizontalmente. -> No esta funcionando.
        
        // Configuración de "Area de Texto"
        cuadroTiposdePregunta = new JTextArea("");//("Tipos de Preguntas:\n                - VF: 2 preguntas\n                - OM: 4 preguntas");
        cuadroTiposdePregunta.setBackground(Color.white);
        cuadroTiposdePregunta.setEditable(false);           // ...
        cuadroTiposdePregunta.setLineWrap(true);         // Se habilita el ajuste automatico de la linea para que se corte en el limite horizonal de la ventana.
        cuadroTiposdePregunta.setWrapStyleWord(true);    // El corte de palabras (ajustadas) sera por palabras y no por mitad de alguna.

        // Configuración de componentes "boton"
        botonContinuar = new JButton("Continuar");

        // Configuración y organización de los componentes en los paneles.
        
        // Configuración paneles "FlowLayout"
        panel_FlowLayout_1 = new JPanel(new FlowLayout());
        panel_FlowLayout_1.setBackground(Color.WHITE);
        panel_FlowLayout_1.add(etiquetaNombreExamen);

        panel_FlowLayout_2 = new JPanel(new FlowLayout());
        panel_FlowLayout_2.setBackground(Color.WHITE);
        panel_FlowLayout_2.add(etiquetaAsignatura);

        panel_FlowLayout_3 = new JPanel(new FlowLayout());
        panel_FlowLayout_3.setBackground(Color.WHITE);
        panel_FlowLayout_3.add(etiquetaTotalPreguntas);
        
        panel_FlowLayout_4 = new JPanel(new FlowLayout());
        panel_FlowLayout_4.setBackground(Color.WHITE);
        panel_FlowLayout_4.add(botonContinuar);

        // Configuración panel "BoxLayout"
        panel_BoxLayout = new JPanel();
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));
        panel_BoxLayout.setBackground(Color.WHITE);

        panel_BoxLayout.add(panel_FlowLayout_1);
        panel_BoxLayout.add(panel_FlowLayout_2);
        panel_BoxLayout.add(panel_FlowLayout_3);
        panel_BoxLayout.add(cuadroTiposdePregunta);

        // Configurar y organizar los componentes en la ventana.
        add(etiquetaInformacionExamen, BorderLayout.NORTH);
        add(panel_BoxLayout, BorderLayout.CENTER);
        add(panel_FlowLayout_4, BorderLayout.SOUTH);
    }

    /*public static void main(String[] args) {
        GUI_InformacionExamen x = new GUI_InformacionExamen();
        Map<String,Integer> m = new HashMap<>();
        
        m.put("VF", 3);
        m.put("OM",5);

        x.setVisible(true);
        x.setText_TiposdePregunta(m);
    }*/
    
    // Metodos getter
    /*Notas: Evitar las siguientes malas practicas...
     * - Crear getters para los componentes. Eso obliga a modificarlos a nuestro antojo en el "controlador", lo
     * que daña el pilar del "encapsulamiento" (limitar la clase u objeto a ciertas cosas solamente).
     * - 
    */

    // Definición de metodos que asignaran "oyentes y eventos" a botones.
    public void addEvent_BotonContinuar(ActionListener evento) {
        botonContinuar.addActionListener(evento);
    }

    // Definición de metodos que modificaran el texto de las etiquetas.
    public void setText_NombreExamen(String texto) {
        etiquetaNombreExamen.setText("Nombre Examen: " + texto);
    }
    
    public void setText_Asignatura(String texto) {
        etiquetaAsignatura.setText("Asignatura: " + texto);
    }
    
    public void setText_TotalPreguntas(int cantidad) {
        etiquetaTotalPreguntas.setText("Total Preguntas: " + cantidad);
    }
    
    public void setText_TiposdePregunta(Map<String,Integer> info) {
        
        String texto = "";
        for (String key : info.keySet()) {
            texto += "\n\t- " + key.toUpperCase() + ": " + info.get(key) + " preguntas.";
        }
        cuadroTiposdePregunta.setText("Tipos de Preguntas:" + texto);
    }
}