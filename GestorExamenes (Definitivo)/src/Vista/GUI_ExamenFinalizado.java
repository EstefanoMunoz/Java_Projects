package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;
import Modelo.Pregunta; // Usado para calcular el resumen de resultados
import java.lang.Math;

/**
 * Esta ventana aparece al finalizar el examen. Muestra un resumen de resultados,
 * como el número de respuestas correctas, incorrectas y el porcentaje de aciertos.
 * También permite acceder a una revisión detallada de cada pregunta.
 */
public class GUI_ExamenFinalizado extends JFrame {

    // ==========================
    // Atributos privados
    // ==========================

    private JLabel etiquetaExamenFinalizado;             // Título principal de la ventana
    private JTextArea cuadroResumen;                     // Área de texto donde se mostrará el resumen del examen
    private JButton botonRevisarRespuestas;              // Botón que da paso a la revisión de respuestas

    private JScrollPane barraScroll;                     // Scroll en caso de que el resumen sea extenso
    private JPanel panel_BoxLayout;                      // Panel principal con distribución vertical
    private JPanel panel_FlowLayout;                     // Panel inferior que contiene el botón

    // ==========================
    // Constructor
    // ==========================

    public GUI_ExamenFinalizado() {

        // --------------------------
        // Configuración de la ventana
        // --------------------------

        setSize(450, 350);                            // Tamaño de la ventana
        setTitle("Resumen del Examen");              // Título que aparece en la barra
        setLocationRelativeTo(null);                 // Centrada en la pantalla
        setResizable(false);                         // No se puede redimensionar
        setMinimumSize(new Dimension(450, 350));     // Tamaño mínimo asegurado
        getContentPane().setBackground(Color.white); // Color de fondo blanco
        setDefaultCloseOperation(EXIT_ON_CLOSE);     // Cierre automático del programa

        // --------------------------
        // Configuración de componentes
        // --------------------------

        // Etiqueta de encabezado
        etiquetaExamenFinalizado = new JLabel("Examen Finalizado", JLabel.CENTER);
        etiquetaExamenFinalizado.setFont(new Font("Arial", Font.BOLD, 22));

        // Área de texto donde se mostrará el resumen del examen
        cuadroResumen = new JTextArea("");
        cuadroResumen.setBackground(Color.WHITE);
        cuadroResumen.setEditable(false);            // No se puede escribir
        cuadroResumen.setLineWrap(true);             // Ajuste de línea automático
        cuadroResumen.setWrapStyleWord(true);        // Cortes por palabras completas
        cuadroResumen.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Scroll para el resumen (solo aparece si es necesario)
        barraScroll = new JScrollPane(cuadroResumen);
        barraScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Botón para pasar a revisión de respuestas
        botonRevisarRespuestas = new JButton("Revisar Respuestas");
        botonRevisarRespuestas.setPreferredSize(new Dimension(200, 40));

        // --------------------------
        // Organización de paneles
        // --------------------------

        // Panel principal con distribución vertical (BoxLayout)
        panel_BoxLayout = new JPanel();
        panel_BoxLayout.setLayout(new BoxLayout(panel_BoxLayout, BoxLayout.Y_AXIS));
        panel_BoxLayout.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel_BoxLayout.setBackground(Color.WHITE);

        // Se agregan los componentes en orden con espaciado
        panel_BoxLayout.add(etiquetaExamenFinalizado);
        panel_BoxLayout.add(Box.createRigidArea(new Dimension(0, 20)));
        panel_BoxLayout.add(barraScroll);
        panel_BoxLayout.add(Box.createRigidArea(new Dimension(0, 20)));

        // Panel inferior para el botón
        panel_FlowLayout = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel_FlowLayout.setBackground(Color.WHITE);
        panel_FlowLayout.add(botonRevisarRespuestas);

        // Se agrega el panel inferior al panel principal
        panel_BoxLayout.add(panel_FlowLayout);
        setContentPane(panel_BoxLayout);
    }

    // ==========================
    // Getters requeridos por el controlador
    // ==========================

    public JTextArea getCuadroResumen() {
        return cuadroResumen;
    }

    public JButton getBotonRevisarRespuestas() {
        return botonRevisarRespuestas;
    }

    // Método para añadir un ActionListener al botón desde el controlador
    public void addEvent_BotonRevisarRespuestas(ActionListener listener) {
        botonRevisarRespuestas.addActionListener(listener);
    }

    // ==========================
    // Método para calcular el resumen del examen
    // ==========================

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

}
