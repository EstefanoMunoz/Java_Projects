package Controlador;

import javax.swing.*;
import java.util.*;

import Modelo.*;
import Vista.*;

/*
   Un punto fuerte de lo que sucedera aqui es lo siguiente: ya que las preguntas son los datos y las ventanas
   son la vista, se debe guardar el estado del usuario (respuestas) dentro de los objetos Pregunta, no dentro
   de la ventana. Las ventanas seran el esqueleto, y se completaran (temporalmente) cada que lean el contenido
   de un objeto "Pregunta"
*/

/**Buenas practicas que debo realizar como programador en el controlador:
 *    - Crear siempre un metodo publico "inicio()" que comience, o mejor dicho, desencadene el seguimiento y
   llamado logico de cada metodo segun corresponda.
      - Solo el metodo "iniciar()" es publico, todos los demas seran privados para que se llemen unicamente en
   el "controlador".
      - No tengo que instanciar un objeto del controlador para llamar a sus metodos, eso se arregla poniendo los
   metodos en "private" para llamarlos directamente. (Verificar si esta afirmación es correcta)
*/

/**El controlador se encarga de:
 * - Es el intermediario entre el modelo y la vista.
 * - Maneja la lógica del flujo del programa.
 * - Decide cuándo y que ventana mostrar o calcular, y qué hacer con los datos.
 *    - Para ser mas precisos, en el "WindowsManager" se debio definir "mostrar" la ventana con (.setvisible(true))
 *      para que aqui en el controlador se decida si "destruir" la ventana (.dispose()) u "ocultarla" (.setvisible(false))
 * - Añade los listeners (eventos de botones).
 * - Se comunica con el WindowsManager para mostrar ventanas o modificar elementos.*/
public class Controlador {

   // Atributos privados: Estos seran siempre el "WindowsManager" del archivo "Vista", y los modulos de archivo "Modelo".

   // Estos atributos servirar para acceder a determinadas cosas.
   private WindowsManager windowsmanager = new WindowsManager();
   private LectorExamen lectorexamen = new LectorExamen();

   /* Estos atributos serviran para almacenar los datos pertinentes para la logica. Asi se evita tener que crear
    * algun objeto interno en los metodos y tener que retornarlos a cada metodo que sea llamado.*/
   private String path = "";
   private int cantidad = 0;
   private List<Pregunta> lista_preguntas = new ArrayList<>();
   private Pregunta general_question;
   private int i = 0, j = 0;          // Lo defino como atributo para no tener problemas al usarlo en el "lambda"

   /**Inicia el desencadenamiento de la llamada a los metodos y ventanas en "Modelo" y "Vista". En este caso, se
    * inicia mostrando la primera ventana que debe aparecer.*/
   public void Iniciar() {
      
      windowsmanager.Iniciar_SeleccionarExamen();
      
      // Evento para el boton "botonSelectExamen1"
      windowsmanager.getSeleccionarExamen().addEvent_BotonSelectExamen1(e -> {
         
         path = "examen1.txt";
         if (lectorexamen.leerArchivoExam(path)) {  // Si ".leerArchivoExamen()" arroja "true", significa que no hubo problema de lectura, entonces continuamos...
            JOptionPane.showMessageDialog(null, "Seleccionaste el examen número 1.");
         
         } else {
         
            JOptionPane.showMessageDialog(null, "Error de lectura. No se encontro el nombre del archivo. Vuelva a iniciar el programa.");
            windowsmanager.getSeleccionarExamen().dispose();   // Se cierra inesperadamente la ventana.
         }
      });

      // Evento para el boton "botonSelectExamen1"
      windowsmanager.getSeleccionarExamen().addEvent_BotonSelectExamen2(e -> {
         
         path = "examen2.txt";
         if (lectorexamen.leerArchivoExam(path)) {  // Si ".leerArchivoExamen()" arroja "true", significa que no hubo problema de lectura, entonces continuamos...
            JOptionPane.showMessageDialog(null, "Seleccionaste el examen número 2.");
         
         } else {
         
            JOptionPane.showMessageDialog(null, "Error de lectura. No se encontro el nombre del archivo. Vuelva a iniciar el programa.");
            windowsmanager.getSeleccionarExamen().dispose();   // Se cierra inesperadamente la ventana.
         }

      });

      // Llamo al siguiente metodo.
      a();  // Comentario 1: Hay que saber cuando dejarlo afuera del boton...

   }

   /**Aqui primero se inicia la lectura del archivo con las preguntas; luego se asigna un evento al boton de la
    * ventana anterior para que al precionarlo se cierre y aparezca la siguiente ventana correspondiente.*/
   private void a() {

      windowsmanager.getSeleccionarExamen().addEvent_BotonIngresarExamen(e -> {

         // Cuando se presione el boton "Ingresar Examen"...

         // Analiza primero si ya selecciono el examen 1 o el examen 2...
         if (path.isEmpty()) {   // Si path esta vacio, significa que no preciono boton "seleccionar".
            JOptionPane.showMessageDialog(windowsmanager.getIngresarInformacion(), "Debes de seleccionar primero algun examen.");
            
         } else { // En caso contrario, entonces...
            windowsmanager.getSeleccionarExamen().dispose();   // Se cerrara/eliminara la ventana anterior.
            windowsmanager.Iniciar_IngresarInformacion();      // Y se muestra la siguiente ventana.

            // Llamo al siguiente metodo.
            b();  // Comentario 2: Y hay que saber cuando dejarlo adentro del boton...
         }

      });
   
   }
   
   /**Aqui se...*/
   private void b() {

      // Cuando el usuario termine de ingresar su información, tendra que precionar el "botonContinuar"...     
      windowsmanager.getIngresarInformacion().addEvent_BotonContinuar(e -> {  // Cuando se precione el boton "Continuar"...
      
         windowsmanager.getIngresarInformacion().dispose();    // Inmediatamente se debe cerrar la ventan anterior...
         windowsmanager.Iniciar_InformacionExamen();  // Y mostrar la siguiente ventana, el cual es "Información Examen"...

         // Ya que ahora si esta activo la ventana "InformacionExamen", le envio los datos pertinentes:
         windowsmanager.getInformacionExamen().setText_NombreExamen(lectorexamen.getNombreExamen());  // Se le envia el nombre del examen a la ventana "InformacionExamen".
         windowsmanager.getInformacionExamen().setText_Asignatura(lectorexamen.getAsignatura());      // Se le envia la asignatura a la ventana "InformacionExamen".
         
         // Se suma la cantidad de  preguntas que hay en el Map "informacion" por cada etiqueta asociada en el.
         for (String key : (lectorexamen.getInformacion()).keySet()) {
            cantidad += lectorexamen.getInformacion().get(key);
         }
         windowsmanager.getInformacionExamen().setText_TiposdePregunta(lectorexamen.getInformacion());   // Se le envia el Map "informacion" a la ventana "InformacionExamen".
         windowsmanager.getInformacionExamen().setText_TotalPreguntas(cantidad);    // Se le envia la cantidad de preguntas que leio del archivo el metodo "leerArchivoExamen()" a la ventana "InformacionExamen".
         
         windowsmanager.getInformacionExamen().addEvent_BotonContinuar(b -> { // Cuando precione el "botonContinuar" de la anterior ventana "InformaciónExamen", hara lo siguiente...

            windowsmanager.getInformacionExamen().dispose();   // Cierro la ventana actual: "InformaciónExamen", entonces...
            
            // Llamo al siguiente metodo.
            c();

         });
      });
      
   }
   
   private void c() {

      // Inicializo (pero los habilito aun para que este "visibles" con ".setVisible(true)") las ventanas "esqueletos" que mostraran las preguntas.
      windowsmanager.Iniciar_OpcionMultiple();
      windowsmanager.Iniciar_VerdaderFalso();

      configuracion_AtrasAdelante_GUI_OM();
      configuracion_AtrasAdelante_GUI_VF();

      // Convierto las preguntas completas de "String" a un objeto "Pregunta".
      for (String pregunta : lectorexamen.getBancoPreguntas()) {
         lista_preguntas.add(Pregunta.separador(pregunta));    // Cada objeto "Pregunta" que retorna "Pregunta.separador(pregunta)" lo guardo en la lista de objetos "Pregunta".
      }
      
      // Aqui empieza el inicio de la muestra de preguntas en las ventanas "OpcionMultiple" y/o "VerdaderoFalso"
         
      /* La logica aqui dentro es que: para llevar la cuenta de cuando pasar de una pregunta a otra en
      la lista de pregunta, usaremos un indice controlado, del que pueda ser "restado" para retroceder
      una pregunta o "sumado" para pasar a la siguiente pregunta...*/

      analizarMostrarPregunta(); // Verifica si sigue mostrando las preguntas, o si tiene que terminar de mostrarlas...
      
   }
   
   // Van en el metodo "c()":
   private void analizarMostrarPregunta() {
      
      //System.out.println(i);
      general_question = lista_preguntas.get(i);
      if (general_question.getTipoPregunta().equals("om")) {   // Si el programa detecta que la pregunta que se esta leyendo es del tipo "OpcionMultiple", por la etiqueta "om", entonces...
               
         respectoOM();
                  
      } else if (general_question.getTipoPregunta().equals("vf")) {   // Si el programa detecta que la pregunta que se esta leyendo es del tipo "VerdaderoFalso", por la etiqueta "vf", entonces...
         
         respectoVF();

      } else {
            JOptionPane.showMessageDialog(null, "No se que paso. No deberia haber llegado aqui.");
      }

   }
   
   private void respectoOM() {

      windowsmanager.getOpcionMultiple().setVisible(true);
      windowsmanager.getOpcionMultiple().setText_CuadroPregunta(general_question.getPregunta(), general_question.getAlternativas());   // Le envio el "String" con la pregunta a la ventana
      windowsmanager.getOpcionMultiple().resetSeleccion(); // ← Nueva línea
      windowsmanager.getOpcionMultiple().addActionComand_Botones(general_question.getAlternativas());    // Le envio el "String" con las alternativas para que la ventan las asiigne a los botones pregunta.
            
      // Le defino eventos a los botones de la ventana "OpcionMultiple"
      // "BotonA"
      windowsmanager.getOpcionMultiple().addEvent_BotonA(a -> {   // Si preciona este "BotonA"...
         general_question.setRespuestaSeleccionada(windowsmanager.getOpcionMultiple().get_ActionComand_BotonA()); // El programa guardara la accion de referencia de este boton en la pregunta "Pregunta" como opcion seleccionada.
      });

      // "BotonB"
      windowsmanager.getOpcionMultiple().addEvent_BotonB(a -> {   // Si preciona este "BotonB"...
         general_question.setRespuestaSeleccionada(windowsmanager.getOpcionMultiple().get_ActionComand_BotonB()); // El programa guardara la accion de referencia de este boton en la pregunta "Pregunta" como opcion seleccionada.
      });

      // "BotonC"
      windowsmanager.getOpcionMultiple().addEvent_BotonC(a -> {   // Si preciona este "BotonC"...
         general_question.setRespuestaSeleccionada(windowsmanager.getOpcionMultiple().get_ActionComand_BotonC()); // El programa guardara la accion de referencia de este boton en la pregunta "Pregunta" como opcion seleccionada.
      });

      // "BotonD"
      windowsmanager.getOpcionMultiple().addEvent_BotonD(a -> {   // Si preciona este "BotonD"...
         general_question.setRespuestaSeleccionada(windowsmanager.getOpcionMultiple().get_ActionComand_BotonD()); // El programa guardara la accion de referencia de este boton en la pregunta "Pregunta" como opcion seleccionada.
      });

   }

   private void configuracion_AtrasAdelante_GUI_OM() {

      // "BotonAtras"
      windowsmanager.getOpcionMultiple().addEvent_BotonAtras(a -> {  // Si preciona el "botonAtras"...
               
         if (i == 0) {  // Evaluamos si esta en la primera pregunta...
            JOptionPane.showMessageDialog(null, "Ya no puedes retroceder mas."); // Si es la primera pregunta, significa que ya no puede retroceder mas.
         } else { // En caso de que no sea la primera pregunta, significa que si puede seguir retrocediendo, entonces...
            i--;  // Se resta "1" al indice para retronceder a la anterior pregunta en la linea "general_question = lista_preguntas.get(i)".
            if (i == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
            windowsmanager.getOpcionMultiple().setText_BotonDinamico("Enviar Respuestas");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Enviar Respuestas"
            } else {
               windowsmanager.getOpcionMultiple().setText_BotonDinamico("Continuar");
            }
            windowsmanager.getOpcionMultiple().setVisible(false); // Se oculta la ventana actual para no interferir con la decisión de la proxima ventana.
            analizarMostrarPregunta();
         }
      });

      // "BotonDinamico"
      windowsmanager.getOpcionMultiple().addEvent_BotonDinamico(a -> { // Si presiona el "botonDinamico", puede ser 2 opciones, que sea para enviar las respuestas o para seguir a la siguiente preguntas, entonces...

         if (i == lista_preguntas.size()-1) {   // Evaluamos si la pregunta es la ultima...
                  
            int respuesta = JOptionPane.showConfirmDialog(null, "¿Seguro quieres enviar las respuestas?", "Finalizar Examen", JOptionPane.YES_NO_OPTION);   // Si es la primera pregunta, le consultamos si queire enviar las respuestas o no, entonces...
            if (respuesta == JOptionPane.YES_OPTION) {   // Si responde que si, entonces...
               // Cerramos la ventana y pasamos a la ventana de "Resumen Examen".
               windowsmanager.getOpcionMultiple().dispose();
               d();

            } else if (respuesta == JOptionPane.NO_OPTION) {
               // No se hace nada. Se mantiene en la ventana.
            }

         } else {
         
            i++;  // Se suma "1" al indice para avanzar a la pregunta siguiente en la linea "general_question = lista_preguntas.get(i)".
            if (i == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
            windowsmanager.getOpcionMultiple().setText_BotonDinamico("Enviar Respuestas");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Enviar Respuestas"
            } else {
               windowsmanager.getOpcionMultiple().setText_BotonDinamico("Continuar");
            }

            windowsmanager.getOpcionMultiple().setVisible(false); // Se oculta la ventana actual para no interferir con la decisión de la proxima ventana.
            analizarMostrarPregunta();
         }

      });
   }

   private void respectoVF() {

      windowsmanager.getVerdaderoFalso().setVisible(true);
      windowsmanager.getVerdaderoFalso().setText_CuadroPregunta(general_question.getPregunta(), general_question.getAlternativas());   // Le envio el "String" con la pregunta a la ventana
      windowsmanager.getVerdaderoFalso().resetSeleccion(); // ← Nueva línea
            
      // Asigno las acciones de referencia que va a significar cada boton.
      windowsmanager.getVerdaderoFalso().addActionComand_BotonA("a) Verdadero"); // Asigno que este boton realizara la accion de referirse a seleccionar "Verdadero"
      windowsmanager.getVerdaderoFalso().addActionComand_BotonB("b) Falso");     // Asigno que este boton realizara la accion de referirse a seleccionar "Falso"

      // Le defino eventos a los botones de la ventana "VerdaderoFalso"
      // "BotonA"
      windowsmanager.getVerdaderoFalso().addEvent_BotonA(a -> {
         general_question.setRespuestaSeleccionada(windowsmanager.getVerdaderoFalso().get_ActionComand_BotonA());
      });

      // "BotonB"
      windowsmanager.getVerdaderoFalso().addEvent_BotonB(a -> {
         general_question.setRespuestaSeleccionada(windowsmanager.getVerdaderoFalso().get_ActionComand_BotonB());
      });

   }

   private void configuracion_AtrasAdelante_GUI_VF() {
      
      // "BotonAtras"
      windowsmanager.getVerdaderoFalso().addEvent_BotonAtras(a -> {  // Si preciona el "botonAtras"...
               
         if (i == 0) {  // Evaluamos si esta en la primera pregunta...
            JOptionPane.showMessageDialog(null, "Ya no puedes retroceder mas."); // Si es la primera pregunta, significa que ya no puede retroceder mas.
         } else { // En caso de que no sea la primera pregunta, significa que si puede seguir retrocediendo, entonces...
            i--;  // Se resta "1" al indice para retronceder a la anterior pregunta en la linea "general_question = lista_preguntas.get(i)".
            if (i == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
               windowsmanager.getVerdaderoFalso().setText_BotonDinamico("Enviar Respuestas");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Enviar Respuestas"
            } else {
               windowsmanager.getVerdaderoFalso().setText_BotonDinamico("Continuar");
            }
            windowsmanager.getVerdaderoFalso().setVisible(false); // Se oculta la ventana actual para no interferir con la decisión de la proxima ventana.
            analizarMostrarPregunta();
         }

      });
               
      // "BotonDinamico"               
      windowsmanager.getVerdaderoFalso().addEvent_BotonDinamico(a -> {
                     
         if (i == lista_preguntas.size()-1) {
               
            int respuesta = JOptionPane.showConfirmDialog(null, "¿Seguro quieres enviar las respuestas?", "Finalizar Examen", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
               // Cerramos la ventana y pasamos a la ventana de "Examen Finalizado".
               windowsmanager.getVerdaderoFalso().dispose();
               d();

            } else if (respuesta == JOptionPane.NO_OPTION) {
               // No se hace nada. Se mantiene en la ventana.
            }

         } else {

            i++;  // Para avanzar a la pregunta siguiente en la linea "153".
            if (i == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
               windowsmanager.getVerdaderoFalso().setText_BotonDinamico("Enviar Respuestas");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Enviar Respuestas"
            } else {
               windowsmanager.getVerdaderoFalso().setText_BotonDinamico("Continuar");
            }
            windowsmanager.getVerdaderoFalso().setVisible(false); // Se oculta la ventana actual para no interferir con la decisión de la proxima ventana.
            analizarMostrarPregunta();

         }

      });
   }

   private void d() {

      windowsmanager.Iniciar_ExamenFinalizado();
      windowsmanager.getExamenFinalizado().setText_CuadroResumen(lista_preguntas);

      windowsmanager.getExamenFinalizado().addEvent_BotonRevisarRespuestas(c -> {

         windowsmanager.getExamenFinalizado().dispose(); // Cierro la ventana actual...
         windowsmanager.Iniciar_RespuestasCorrectas();   // Muestro la siguiente ventana.

         // Configuro los botones "botonAtras" y "botonDinamico" de la ventana "RespuestasCorrectas"
         configuracion_AtrasAdelante_GUI_RespCorr();
         
         // Llamo al siguiente metodo.
         e();
      });
   
   }

   private void e() {

      System.out.println(j);
      general_question = lista_preguntas.get(j);
      windowsmanager.getRespuestasCorrectas().setText_CuadroPregunta(general_question.getPregunta());    // Le envio la pregunta a la ventana
      
      // Actualizo en la ventana la alternativa seleccionada (la izquierda) y la alternatica correcta (la derecha)
      windowsmanager.getRespuestasCorrectas().setText_RespuestaSeleccionada(general_question.getRespuestaSeleccionada());
      windowsmanager.getRespuestasCorrectas().setText_RespuestaCorrecta(general_question.getRespuestaCorrecta());
      
      // Le envio la respuesta seleccionada y la correcta a la ventana para que analice si son las mismas o no.
      windowsmanager.getRespuestasCorrectas().setText_RespuestaBuenaMala(general_question.getRespuestaSeleccionada(), general_question.getRespuestaCorrecta());  
   
   }

   private void configuracion_AtrasAdelante_GUI_RespCorr() {

      // "BotonAtras"
      windowsmanager.getRespuestasCorrectas().addEvent_BotonAtras(a -> {  // Si preciona el "botonAtras"...
               
         if (j == 0) {  // Evaluamos si esta en la primera pregunta...
            JOptionPane.showMessageDialog(null, "Ya no puedes retroceder mas."); // Si es la primera pregunta, significa que ya no puede retroceder mas.
         } else { // En caso de que no sea la primera pregunta, significa que si puede seguir retrocediendo, entonces...
            j--;  // Se resta "1" al indice para retronceder a la anterior pregunta en la linea "general_question = lista_preguntas.get(j)".
            if (j == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
            windowsmanager.getRespuestasCorrectas().setText_BotonDinamico("Finalizar Revisión");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Finalizar Revision"
            } else {
               windowsmanager.getRespuestasCorrectas().setText_BotonDinamico("Continuar");
            }
            
            e();  // Cambiamos de pregunta y actualizamos la ventana con los datos pertinentes.
         }
      });

      // "BotonDinamico"
      windowsmanager.getRespuestasCorrectas().addEvent_BotonDinamico(a -> { // Si presiona el "botonDinamico", puede ser 2 opciones, que sea para enviar las respuestas o para seguir a la siguiente preguntas, entonces...

         if (j == lista_preguntas.size()-1) {   // Evaluamos si la pregunta es la ultima...
                  
            int respuesta = JOptionPane.showConfirmDialog(null, "¿Seguro quieres finalizar la revision?", "Finalizar Revision", JOptionPane.YES_NO_OPTION);   // Si es la primera pregunta, le consultamos si queire enviar las respuestas o no, entonces...
            if (respuesta == JOptionPane.YES_OPTION) {   // Si responde que si, entonces...
               // Cerramos la ventana para pasar a la ventana "Finalizar Programa".
               windowsmanager.getRespuestasCorrectas().dispose();
               f();  // Llamo al siguiente metodo.

            } else if (respuesta == JOptionPane.NO_OPTION) {
               // No se hace nada. Se mantiene en la ventana.
            }

         } else {
         
            j++;  // Se suma "1" al indice para avanzar a la pregunta siguiente en la linea "general_question = lista_preguntas.get(j)".
            if (j == lista_preguntas.size()-1) {   // Si el indice representa a la ultima pregunta de "lista_preguntas", entonces...
            windowsmanager.getRespuestasCorrectas().setText_BotonDinamico("Finalizar Revisión");   // Cambiamos el nombre del "botonDinamico" de "Siguiente" a "Finalizar Revision"
            } else {
               windowsmanager.getRespuestasCorrectas().setText_BotonDinamico("Continuar");
            }

            e();  // Cambiamos de pregunta y actualizamos la ventana con los datos pertinentes.
         }

      });
   }

   private void f() {

    windowsmanager.Iniciar_FinalizarPrograma();

    windowsmanager.getFinalizarPrograma().addEvent_botonFinalizarPrograma(k -> {
        windowsmanager.getFinalizarPrograma().dispose();
        JOptionPane.showMessageDialog(null, "Programa Finalizado");

        System.exit(0); // 🔧 Esta línea asegura que todo el programa se detenga correctamente
    });
}

}