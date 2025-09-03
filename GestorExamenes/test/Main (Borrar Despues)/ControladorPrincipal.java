package Main;

import java.util.*;
import javax.swing.*;

import Modelo.LectorExamen;
import Modelo.Pregunta;
import Vista.GUI_IngresarInformacion;
import Vista.GUI_SeleccionarExamen;

// Examen1_Formato.txt

public class ControladorPrincipal {
    
    public static void main(String[] args) {
        
        String[] aviso = {""};  // Se actualizara y almacenara el nombre de la accion del boton que haya sido presionado.
        String[] path = {""};   // Solo para almacenar el nombre del archivo. 
        LectorExamen lector = new LectorExamen();
        List<Pregunta> preguntas = new ArrayList<>();

        // Logica del programa.

        // Logica respecto a la primera ventana.
        GUI_SeleccionarExamen seleccionar_examen = new GUI_SeleccionarExamen();
        seleccionar_examen.setVisible(true);
        
        seleccionar_examen.getBotonSelectExamen1().addActionListener(e -> {   
            path[0] = "Examen1_Formato.txt";
            JOptionPane.showMessageDialog(seleccionar_examen, "Seleccionaste el " + path[0]);
        });  // Si el usuario selecciona el primer examen.
    
        seleccionar_examen.getBotonSelectExamen2().addActionListener(e -> {
            path[0] = "Examen2_Formato.txt";
            JOptionPane.showMessageDialog(seleccionar_examen, "Seleccionaste el " + path[0]);
        });  // Si el usuario selecciona el segundo examen.
        System.out.println(path[0]);

        seleccionar_examen.getBotonIngresarExamen().addActionListener(e -> {
            
            if (path[0].isEmpty()) {
                JOptionPane.showMessageDialog(seleccionar_examen, "Debes seleccionar primero algun examen.");
            
            } else {

                // Avisamos que ya se preciono el boton "Ingresar información"
                aviso[0] = e.getActionCommand();
                lector.LecturaArchivoExam(path[0]);

                /*Creación de las preguntas separadas por: tipo de pregunta, pregunta, alternativas y respuesta
                correcta.*/
                for (String full_pregunta : lector.getBancoPreguntas()){   // Extraigo cada pregunta en su formato String.
            
                    Pregunta pregunta = new Pregunta(); // Se crea un objeto pregunta por cada iteración.
                    pregunta.separador(full_pregunta);  // Envio el String pregunta para que lo transforme en un objeto "Pregunta".
                    preguntas.add(pregunta);            // Agrego el objeto pregunta a una lista de objetos "Pregunta".
                }
                // Tecnicamente, deberia de modificarse "pregunta", porque funciona con referencias y no como una variable local en el lambda...
                //JOptionPane.showMessageDialog(seleccionar_examen,lector.getBancoPreguntas());   // Efectivamente, si lo esta.
                seleccionar_examen.dispose();   // Se cierra la ventana.
                
            }
                
        });
        
        GUI_IngresarInformacion ingresar_informacion = new GUI_IngresarInformacion();
        ingresar_informacion.setVisible(true);
        /*ingresar_informacion.getBotonContinuar().addActionListener(e -> {
            
        });*/
    }

}