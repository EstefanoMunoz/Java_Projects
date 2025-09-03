package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**Esta ventana se creara una vez, y funcionara como esqueleto para no tener que crear varios objetos de esta
 * venta y tener que llevar una referencia de cada uno. Entonces, por cada que se quiera mostrar una ventana de
 * la pregunta, esta tomara este esqueleto y mostrara los datos de la pregunta anterior o posterior.*/
public class GUI_VerdaderoFalso extends JFrame{
    
    // Atributos privados

    private JTextArea cuadroPregunta; // Sera manipulado afuera en el controlador por un metodo.
    
    private JButton botonA;     // Sera manipulado afuera en el controlador por un metodo.
    private JButton botonB;     // Sera manipulado afuera en el controlador por un metodo.
 
    private JButton botonAtras;     // Sera manipulado afuera en el controlador por un metodo.
    private JButton botonDinamico;  // Sera manipulado afuera en el controlador por un metodo. Ese boton cambiara de nombre entre: "Siguiente" y "Enviar Respuestas"
 
    private JPanel panel_FlowLayout_1;
    private JPanel panel_FlowLayout_2;

    // Constructor
    public GUI_VerdaderoFalso() {
        
        // Configuración de la ventana

        setSize(400,200);        // Tamaño de la ventana
        setTitle("Examen");             // Titulo de la ventana.
        setLocationRelativeTo(null);        // Spawneara en el centro.
        setResizable(false);        // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(400,200)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes

        // Configuración de "Area de texto" -> Puedo ponerlo en un "JScrollPane"
        cuadroPregunta = new JTextArea("");//"En Java, una variable declarada como final puede cambiar su valor una vez asignado.\n\na) Verdadero\nb) Falso");
        cuadroPregunta.setBackground(Color.WHITE);


        cuadroPregunta.setEditable(false);           // Así evitas que el usuario intente escribir o modificar la pregunta.
        cuadroPregunta.setLineWrap(true);         // Se habilita el ajuste automatico de la linea para que se corte en el limite horizonal de la ventana.
        cuadroPregunta.setWrapStyleWord(true);    // El corte de palabras (ajustadas) sera por palabras y no por mitad de alguna.

        // Configuració de "Botone"

        botonA = new JButton("a)");
        botonB = new JButton("b)");

        botonAtras = new JButton("Atras");
        botonDinamico = new JButton("Siguiente");

        // Configuración y organización de los componentes en los paneles.
        
        // Configuración paneles "FlowLayout"
        panel_FlowLayout_1 = new JPanel(new FlowLayout());
        panel_FlowLayout_1.setBackground(Color.WHITE);

        panel_FlowLayout_1.add(botonA);
        panel_FlowLayout_1.add(botonB);

        panel_FlowLayout_2 = new JPanel(new FlowLayout());
        panel_FlowLayout_2.setBackground(Color.WHITE);

        panel_FlowLayout_2.add(botonAtras);
        panel_FlowLayout_2.add(botonDinamico);
        
        // Configurar y organizar los componentes en la ventana.
        add(cuadroPregunta, BorderLayout.NORTH);
        add(panel_FlowLayout_1, BorderLayout.CENTER);
        add(panel_FlowLayout_2, BorderLayout.SOUTH);
        
    }

    /*public static void main(String[] args) {
        GUI_VerdaderoFalso x = new GUI_VerdaderoFalso();
        x.setVisible(true);
    }*/

    // Metodos getter
    /*Notas: Evitar las siguientes malas practicas al definir getters en clases "ventana"...
     * - Crear getters para los componentes. Eso obliga a modificarlos a nuestro antojo en el "controlador", lo
     * que daña el pilar del "encapsulamiento" (limitar la clase u objeto a ciertas cosas solamente).
     * - 
    */

    // Metodos publicos diponibles sobre los componentes: Se usaran en el controlador.

    // Respecto al cuadro de texto "cuadroPregunta"
    public void setText_CuadroPregunta(String texto_1, String texto_2) {
        cuadroPregunta.setText(texto_1 + "\n\n" + texto_2);
    }
    
    // Respecto al "BotonA"
    public void addEvent_BotonA(ActionListener evento) {
        botonA.addActionListener(evento);
    }
    public void addActionComand_BotonA(String texto) {  // Es para asignar una referencia de la pregunta que selecionara el alumno.
        botonA.setActionCommand(texto);
    }
    public String get_ActionComand_BotonA() {   // Es para obtener la referencia de la pregunta que selecciono el alumno.
        return botonA.getActionCommand();
    }

    // Respecto al "BotonB"
    public void addEvent_BotonB(ActionListener evento) {
        botonB.addActionListener(evento);
    }
    public void addActionComand_BotonB(String texto) {  // Es para asignar una referencia de la pregunta que selecionara el alumno.
        botonB.setActionCommand(texto);
    }
    public String get_ActionComand_BotonB() {   // Es para obtener la referencia de la pregunta que selecciono el alumno.
        return botonB.getActionCommand();
    }
 
    // Respecto al "BotonAtras"
    public void addEvent_BotonAtras(ActionListener evento) {
        botonAtras.addActionListener(evento);
    }

    // Respecto al "BotonDinamico"
    public void addEvent_BotonDinamico(ActionListener evento) { // Para cambiar la accion del boton que hace de referencia al presionarlo. 
        botonDinamico.addActionListener(evento);
    }
    public void setText_BotonDinamico(String texto) {   // Para cambiar el nombre entre "Continuar" o "Enviar Respuestas"
        botonDinamico.setText(texto);
    }    

}