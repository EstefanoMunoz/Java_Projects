package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;

//import Modelo.LectorExamen; // Solo era para hacer pruebas en el main().
import Modelo.Pregunta; // No se si rompo algun pilar por llamar a esto...
import java.lang.Math;

public class GUI_ExamenFinalizado extends JFrame {

    // Atributos privados

    private JLabel etiquetaExamenFinalizado;
    private JTextArea cuadroResumen;            // Sera manipulado afuera en el controlador por un metodo.

    private JButton botonRevisarRespuestas;     // Sera manipulado afuera en el controlador por un metodo.

    private JScrollPane barraScroll;
    
    private JPanel panel_BoxLayout;
    private JPanel panel_FlowLayout;

    // Constructor
    public GUI_ExamenFinalizado() {
        
        // Configuración de la ventana

        setSize(300,210);        // Tamaño de la ventana
        setTitle("Resumen Examen");     // Titulo de la ventana.
        setLocationRelativeTo(null);        // Spawneara en el centro.
        setResizable(false);        // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(300,210)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes

        // Configuración de "Etiquetas"
        etiquetaExamenFinalizado = new JLabel("Examen Finalizado", JLabel.CENTER);
        
        // Configuración de "Area de Texto"
        cuadroResumen = new JTextArea("");//"   Preguntas VF:\n\t4 correctas - 90%\n\t7 fallidas - 1%\n   Pregunta OM:\n\t4 correctas - 70%\n\t1 fallidas - 5%\n   Preguntas VF:\n\t4 correctas - 90%\n\t7 fallidas - 1%\n   Pregunta OM:\n\t4 correctas - 70%\n\t1 fallidas - 5%\n");
        cuadroResumen.setBackground(Color.WHITE);
        
        cuadroResumen.setEditable(false);           // Así evitas que el usuario intente escribir o modificar la pregunta.
        cuadroResumen.setLineWrap(true);         // Se habilita el ajuste automatico de la linea para que se corte en el limite horizonal de la ventana.
        cuadroResumen.setWrapStyleWord(true);    // El corte de palabras (ajustadas) sera por palabras y no por mitad de alguna.

        // Configuració de "Botone"
        botonRevisarRespuestas = new JButton("Revisar Respuestas");

        // Configuración y organización de los componentes en los paneles.
        
        // Configuración del "ScrollPane".
        barraScroll = new JScrollPane(cuadroResumen);   // Por si el "cuadroResumen" es es muy grande verticalmente, tendra un "scroll bar" para bajar.

        // Configuración panel "BoxLayout"
        panel_BoxLayout = new JPanel();
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));
        panel_BoxLayout.setBackground(Color.WHITE);
        
        panel_BoxLayout.add(barraScroll);   // Tengo que enviar el "barraScroll" y no el "cuadroResumen" si quiero que aparezca con el "scroll bar".
        
        // Configuración panel "FlowLayout"
        panel_FlowLayout = new JPanel();
        panel_FlowLayout.setBackground(Color.WHITE);

        panel_FlowLayout.add(botonRevisarRespuestas);

        // Configurar y organizar los componentes en la ventana.
        add(etiquetaExamenFinalizado, BorderLayout.NORTH);
        add(panel_BoxLayout, BorderLayout.CENTER);
        add(panel_FlowLayout, BorderLayout.SOUTH);
        
    }

    /*public static void main(String[] args) {
        
        // Para hacer pruebas.
        GUI_ExamenFinalizado x = new GUI_ExamenFinalizado();    // Para crear la ventana con el resumen de las preguntas
        LectorExamen z = new LectorExamen();            // "z" para invocar al metodo ".LecturaArchivoExamn()"
        List<Pregunta> list_quest = new ArrayList<>();  // Lista donde se almacenaran las preguntas.
        
        z.LecturaArchivoExam("1.txt");
        for (String pregunta : z.getBancoPreguntas()){
            list_quest.add(Pregunta.separador(pregunta));   // Almaceno cada "objetoPregunta" que apunta a la dirección de memoria de cada objeto creado en "separador()"
        }

        // Simulando que se seleccionan estas alternativas. Sobre el "1.txt"
        list_quest.get(0).setRespuestaSeleccionada("b) Falso"); //b) Falso
        list_quest.get(1).setRespuestaSeleccionada("x) HashSet"); //c) HashSet
        list_quest.get(2).setRespuestaSeleccionada("a) IndexOutOfBoundsException"); //a) IndexOutOfBoundsException
        list_quest.get(3).setRespuestaSeleccionada("x) Falso"); //b) Falso
        list_quest.get(4).setRespuestaSeleccionada("x) extends"); //c) extends
        list_quest.get(5).setRespuestaSeleccionada("b) Falso"); //b) Falso
        list_quest.get(6).setRespuestaSeleccionada("x) Runnable"); //d) Runnable
        list_quest.get(7).setRespuestaSeleccionada("a) Verdadero"); //a) Verdadero
        list_quest.get(8).setRespuestaSeleccionada("a) x -> x + 1"); //a) x -> x + 1
        list_quest.get(9).setRespuestaSeleccionada("x) Verdadero"); //a) Verdadero
        list_quest.get(10).setRespuestaSeleccionada("a) Verdadero"); //a) Verdadero


        x.setVisible(true);
        x.setText_CuadroResumen(list_quest);        
    }*/

    // Respecto a al campo de texto "cuadroResumen"

    /**Genera el formato y el resumen con la cantidad de preguntas correctas y fallidas segun su tipo, asi como
     * tambien el porcentaje asociado a cada uno.*/
    public void setText_CuadroResumen(List<Pregunta> preguntas) {
        
        String texto = "";
        double porcentaje_correctas;
        double porcentaje_incorrectas;
        Map<String,Integer[]> registro_respuestas = new HashMap<>();    // Visualmente, el map sera construido asi: "{OM:[a,b], VF:[a,b]}", donde "a": es la cantidad de correctas y "b" la cantidad de incorrectas.
        
        for (Pregunta question : preguntas) {
            
            if (question.getRespuestaSeleccionada().equals(question.getRespuestaCorrecta())) {   // Si la pregunta seleccionada no es la misma que la pregunta correcta, entonces...
                //System.out.println(question.getRespuestaSeleccionada() + " | " + question.getRepuestaCorrecta() + " -> Bien");
                registro_respuestas.compute(question.getTipoPregunta(), (key,value) -> {    // Ojo: "question.getTipoPregunta()" sera: OM o VF. Ese es el "key" que analizara.
                    
                    if (value == null) {            // Si value es "null", es porque aun no a sido creado la el key "question.getTipoPregunta()", el cual puede ser "VF" o "OM"
                        value = new Integer[]{1,0}; // Se crea el registro de respuesta correcta e incorrecta en el array. Tuve que buscar como se inicializaba esto...
                    } else {
                        value[0] += 1;  // Si es correcta la alternativa seleccionada, se aumenta el contador de preguntas correctas sobre el "key": "question.getTipoPregunta()", este seria el indice "0".
                    }

                    return value; // Aqui le digo al ".compute()": "Este es el nuevo valor llamado "value" asociado a la clave llamada "key", guardalo.
                });

            } else {    // En caso de que la pregunta seleccionada no sea igual que la pregunta correcta, entonces...
                //System.out.println(question.getRespuestaSeleccionada() + " | " + question.getRepuestaCorrecta() + " -> Mal");
                registro_respuestas.compute(question.getTipoPregunta(), (key,value) -> {     // Ojo: "question.getTipoPregunta()" sera: OM o VF. Ese es el "key" que analizara.
                    
                    if (value == null) {            // Si value es "null", es porque aun no a sido creado la el key "question.getTipoPregunta()", el cual puede ser "VF" o "OM"
                        value = new Integer[]{0,1}; // Se crea el registro de respueseta correcta e incorrecta en el array. Tuve que buscar como se inicializaba esto...
                    } else {
                        value[1] += 1;  // Si no es correcta la alternativa seleccionada, se aumenta el contador de preguntas incorrectas sobre el "key": "question.getTipoPregunta()", este seria el indice "1".
                    }

                    return value; // Aqui le digo al ".compute()": "Este es el nuevo valor llamado "value" asociado a la clave llamada "key", guardalo.
                });

            }

        }
        
        //System.out.println(registro_respuestas);
    
        for (String key : registro_respuestas.keySet()) {

            porcentaje_correctas = 0.0;
            porcentaje_correctas = ((double)registro_respuestas.get(key)[0] / (registro_respuestas.get(key)[0] + registro_respuestas.get(key)[1])) * 100.0;    // La formula es: (A / A + B) * 100 -> (cantidad_correctas / cantidad_correctas + cantidad_incorrectas) * 100
            porcentaje_correctas = Math.round(porcentaje_correctas * 100.0) / 100.0;       // Aqui redondeo a 2 decimales -> Tuve que buscar como hacerlo...
            
            porcentaje_incorrectas = 0.0;
            porcentaje_incorrectas = ((double)registro_respuestas.get(key)[1] / (registro_respuestas.get(key)[1] + registro_respuestas.get(key)[0])) * 100.0;  // La formula es: (A / A + B) * 100 -> (cantidad_correctas / cantidad_correctas + cantidad_incorrectas) * 100
            porcentaje_incorrectas = Math.round(porcentaje_incorrectas * 100.0) / 100.0;   // Aqui redondeo a 2 decimales -> Tuve que buscar como hacerlo...
    
            texto += "\nPreguntas " + key.toUpperCase() + ":\n\t> " + registro_respuestas.get(key)[0] + " correctas - " + porcentaje_correctas + " %" + "\n\t> " + registro_respuestas.get(key)[1] + " incorrectas - " + porcentaje_incorrectas + " %";
        }
    
        cuadroResumen.setText(texto);
    }

    // Respecto al "BotonRevisarRespuestas"
    public void addEvent_BotonRevisarRespuestas(ActionListener evento) {
        botonRevisarRespuestas.addActionListener(evento);
    }
}
