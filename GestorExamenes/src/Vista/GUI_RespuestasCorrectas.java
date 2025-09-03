package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GUI_RespuestasCorrectas extends JFrame {

    // Atributos privados
    private JTextArea cuadroPregunta;   // Sera manipulado afuera en el controlador por un metodo.
    
    private JLabel etiquetaRespuestaSeleccionada;
    private JLabel etiquetaRespuestaCorrecta;
    private JLabel etiquetaRespuestaBuenaMala;    // Puede decir: "Respuesta correcta" o "Respuesta mala". Sera manipulado afuera en el controlador por un metodo.

    private JButton botonAtras;     // Sera manipulado afuera en el controlador por un metodo.
    private JButton botonDinamico;  // Es boton luego puede cambiar de "Siguiente" a "Finalizar". Sera manipulado afuera en el controlador por un metodo.

    private JPanel panel_FlowLayout;
    private JPanel panel_BoxLayout_1;
    private JPanel panel_BoxLayout_2;

    // Constructor
    public GUI_RespuestasCorrectas() {
        
        // Configuración de la ventana

        setSize(375,180);           // Tamaño de la ventana
        setTitle("Respuestas Correctas");  // Titulo de la ventana.
        setLocationRelativeTo(null);           // Spawneara en el centro.
        setResizable(false);           // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(375,180)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes
        
        // Configuración de "Area de Texto"
        cuadroPregunta = new JTextArea("¿Cuál de las siguientes estructuras no permite elementos duplicados en Java?");
        cuadroPregunta.setBackground(Color.WHITE);

        cuadroPregunta.setEditable(false);           // Así evitas que el usuario intente escribir o modificar la pregunta.
        cuadroPregunta.setLineWrap(true);         // Se habilita el ajuste automatico de la linea para que se corte en el limite horizonal de la ventana.
        cuadroPregunta.setWrapStyleWord(true);    // El corte de palabras (ajustadas) sera por palabras y no por mitad de alguna.

        
        // Configuración de "Etiquetas"
        etiquetaRespuestaBuenaMala = new JLabel("Respuesta Correcta", JLabel.CENTER);
        etiquetaRespuestaSeleccionada = new JLabel("a) ...");
        etiquetaRespuestaCorrecta = new JLabel("b)...");

        // Configuración de "Boton"
        botonAtras = new JButton("Atras");
        botonDinamico = new JButton("Siguiente");

        // Configuración y organización de los componentes en los paneles.

        // Configuración panel "FlowLayout"
        panel_FlowLayout = new JPanel(new FlowLayout());
        panel_FlowLayout.setBackground(Color.WHITE);

        panel_FlowLayout.add(botonAtras);
        panel_FlowLayout.add(botonDinamico);

        // Configuracion panel "BoxLayout"
        
        panel_BoxLayout_1 = new JPanel();
        panel_BoxLayout_1.setLayout(new BoxLayout(panel_BoxLayout_1, BoxLayout.X_AXIS));
        panel_BoxLayout_1.setBackground(Color.WHITE);
        
        panel_BoxLayout_1.add(etiquetaRespuestaBuenaMala);
        
        panel_BoxLayout_2 = new JPanel();
        panel_BoxLayout_2.setLayout(new BoxLayout(panel_BoxLayout_2, BoxLayout.Y_AXIS));
        panel_BoxLayout_2.setBackground(Color.WHITE);
        
        panel_BoxLayout_2.add(etiquetaRespuestaSeleccionada);
        panel_BoxLayout_2.add(etiquetaRespuestaCorrecta);
        panel_BoxLayout_2.add(panel_BoxLayout_1);

        // Configurar y organizar los componentes en la ventana.
        add(cuadroPregunta, BorderLayout.NORTH);
        add(panel_BoxLayout_2, BorderLayout.CENTER);
        add(panel_FlowLayout, BorderLayout.SOUTH);
        
    }

    /*public static void main(String[] args) {
        GUI_RespuestasCorrectas x = new GUI_RespuestasCorrectas();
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
    public void setText_CuadroPregunta(String texto) {
        cuadroPregunta.setText(texto);
    }

    // Respecto a la etiqueta "etiquetaRespuestaBuenaMala"
    public void setText_RespuestaBuenaMala(String respuestaSeleccionada, String respuestaCorrecta) {
    
        if (respuestaSeleccionada.equals(respuestaCorrecta)) {
            etiquetaRespuestaBuenaMala.setText("Respuesta Correcta");
        } else {
            etiquetaRespuestaBuenaMala.setText("Respuesta Incorrecta");
        }
        
    }

    // Respecto a la etiqueta "etiquetaRespuestaSeleccionada"
    public void setText_RespuestaSeleccionada(String texto) {
        etiquetaRespuestaSeleccionada.setText("Opcion seleccionada: " + texto);
    }

    // Respecto a la etiqueta "etiquetaRespuestaCorrecta"
    public void setText_RespuestaCorrecta(String texto) {
        etiquetaRespuestaCorrecta.setText("Opcion Correcta: " + texto);
    }

    // Respecto al boton "BotonAtras"
    public void addEvent_BotonAtras(ActionListener evento) {
        botonAtras.addActionListener(evento);
    }

    // Respecto al boton "BotonDinamico"
    public void addEvent_BotonDinamico(ActionListener evento) {
        botonDinamico.addActionListener(evento);
    }
    public void setText_BotonDinamico(String texto) {
        botonDinamico.setText(texto);
    }

}
