Lector y Evaluador de Exámenes desde Archivos .txt (Java - MVC)
Descripción:
Este proyecto es un sistema de escritorio desarrollado en Java Swing que permite a un usuario realizar exámenes de selección múltiple o verdadero/falso. La característica principal es su capacidad para leer y estructurar preguntas automáticamente a partir de archivos de texto plano (.txt) con un formato fijo predefinido.

Implementado bajo el patrón de diseño Modelo-Vista-Controlador (MVC), el sistema gestiona el flujo de las preguntas, registra las respuestas del usuario y finaliza mostrando un resumen de resultados y una opción para revisar las respuestas correctas.

Funcionalidades Principales
Lectura Dinámica de Exámenes: Carga la totalidad del examen desde un archivo .txt (como 1.txt o 2.txt) que contiene el texto de la pregunta, sus alternativas y la respuesta correcta, separados por etiquetas.

Patrón MVC: Clara separación de responsabilidades:

Modelo: Maneja la lógica de negocio (lectura del archivo, creación de objetos Pregunta).

Vista: Contiene todas las interfaces de usuario (formularios, examen, resultados).

Controlador: Actúa como intermediario, manejando la lógica de flujo y eventos entre la Vista y el Modelo.

Interfaz de Usuario (Swing):

Ventana de Selección de Examen y Datos del Estudiante.

Ventana de Examen Dinámico que se adapta a preguntas de Opción Múltiple (OM) o Verdadero/Falso (VF).

Ventana de Resultados con resumen estadístico (porcentaje de aciertos/errores).

Ventana de Revisión Detallada de cada pregunta, mostrando la respuesta del usuario vs. la correcta.

Registro de Respuestas: Las respuestas seleccionadas por el estudiante se guardan directamente en el objeto Pregunta correspondiente, permitiendo la navegación y revisión posterior sin perder el estado.

Arquitectura del Proyecto (MVC)
El proyecto se organiza en tres paquetes principales para seguir el patrón MVC:

1. Modelo (Modelo)
Contiene la lógica de los datos y el negocio.

Archivo	Rol
Pregunta.java	Clase que representa una pregunta, incluyendo tipo, texto, alternativas, respuesta correcta y respuesta seleccionada por el usuario. Actúa como una clase de datos.
LectorExamen.java	Clase encargada de leer y parsear el archivo .txt para generar la lista de objetos Pregunta.
1.txt, 2.txt	Archivos de entrada que contienen los exámenes en un formato fijo.
2. Vista (Vista)
Contiene todas las clases de la interfaz gráfica (Java Swing) y el gestor de ventanas.

Archivo	Rol
WindowsManager.java	Gestor central de ventanas. Crea y mantiene la referencia única a cada ventana (Singleton-like), facilitando el acceso a la interfaz desde el controlador.
GUI_*.java	Clases que definen la estructura y componentes de cada ventana (ej: GUI_OpcionMultiple, GUI_ExamenFinalizado). No contienen lógica de negocio ni de flujo.
3. Controlador (Controlador)
Contiene la lógica del flujo de la aplicación, decidiendo qué ventana mostrar y cuándo modificar el Modelo.

Archivo	Rol
Controlador.java	Clase principal que maneja los eventos de usuario (clics en botones), carga el Modelo (LectorExamen), actualiza la Vista (GUI_*.java a través de WindowsManager) y gestiona la secuencia del examen.
Tecnologías Utilizadas
Lenguaje: Java

Librería Gráfica: Java Swing (javax.swing.*, java.awt.*)

Patrón de Diseño: Modelo-Vista-Controlador (MVC)

Cómo Ejecutar el Programa
Asegúrate de tener instalado el JDK (Java Development Kit) en tu sistema.

Clona este repositorio en tu máquina local.

Abre el proyecto en tu IDE favorito (NetBeans, Eclipse, IntelliJ IDEA, VS Code).

Asegúrate de que los archivos .txt (como 1.txt y 2.txt) estén ubicados correctamente en el directorio del Modelo (según lo indicado en la clase LectorExamen).

Ejecuta la clase principal: Main.java.

Java

// Main.java
public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            Controlador controlador = new Controlador();
            controlador.Iniciar(); // Inicia la secuencia de ventanas
        });
    }
}
Notas Adicionales
Formato de Archivo: El éxito de la lectura del examen depende del formato estricto de las etiquetas en el .txt (OM, VF, Respuesta:, finalpregunta). Cualquier cambio en este formato requerirá modificar la lógica de parsing en la clase LectorExamen.java.

Factoría de Objetos: La clase Pregunta utiliza un método estático Factory (Pregunta.separador(...)) para controlar la creación de objetos Pregunta a partir de la cadena de texto leída, lo que simplifica la lógica de instanciación.

Gestión del Estado: Para evitar crear múltiples instancias de ventanas, la Vista reutiliza los esqueletos (GUI_OpcionMultiple y GUI_VerdaderoFalso), y es el Controlador quien se encarga de inyectar el contenido de la Pregunta actual en la ventana visible, manteniendo la arquitectura ligera.