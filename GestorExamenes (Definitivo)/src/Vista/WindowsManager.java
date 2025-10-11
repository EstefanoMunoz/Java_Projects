package Vista;

/**El windowsManager se encarga de:
 * - Crea y almacena las instancias de las ventanas.
 * - Te permite acceder fácilmente a ellas desde el controlador.
 * - Mostrar datos y actualizar su apariencia visual.

 Pero para que eso suceda, yo como programador debo:
 * - Definir los atributos privados de todas las ventanas.
 * - Definir un metodo publico para cada atributo ventana donde se cree un objeto segun su tipo.
 * - 
 */
public class WindowsManager {
    
    // Atributos privados de ventanas segun el orden en que deben de aparecer
    
    // Se mostraran una vez
    private GUI_SeleccionarExamen selecionar_examen;        // Primero
    private GUI_IngresarInformacion ingresar_informacion;   // Segundo
    private GUI_InformacionExamen informacion_examen;       // Tercero
 
    // Se mostraran mas de una vez: Estas 2 apareceran mas de 1 vez, segun la cantidad de preguntas a mostrar: VF o OM
    private GUI_OpcionMultiple opcion_multiple;     // Puede variar el orden despues del Tercero
    private GUI_VerdaderoFalso verdadero_falso;     // Puede variar el orden despues del Tercero

    // Se mostrara una vez
    private GUI_ExamenFinalizado examen_finalizado;         // Se vera despues de mostrar todas las preguntas "opcion_multiple" o "verdadero_falso"

    // Se motrara mas de una vez.
    private GUI_RespuestasCorrectas respuestas_correctas;   // Puede variar la cantidad de veces que se muestra

    // Se motrara una sola vez
    private GUI_FinalizarPrograma finalizar_programa;   // Es la ultima ventana que se mostrara

    // Metodos que habilitaran la visualiación de cada ventana

    // Metodos convencionales:
    
    /**Este metodo iniciara la ventana que desencadenara el seguimiento de ventanas que deben aparecer.*/
    public void Iniciar_SeleccionarExamen() {
        selecionar_examen = new GUI_SeleccionarExamen();
        selecionar_examen.setVisible(true);
    }

    public void Iniciar_IngresarInformacion() {
        ingresar_informacion = new GUI_IngresarInformacion();
        ingresar_informacion.setVisible(true);
    }

    public void Iniciar_InformacionExamen() {
        informacion_examen = new GUI_InformacionExamen();
        informacion_examen.setVisible(true);
    }

    public void Iniciar_OpcionMultiple() {
        opcion_multiple = new GUI_OpcionMultiple();
        //opcion_multiple.setVisible(true);
    }

    public void Iniciar_VerdaderFalso() {
        verdadero_falso = new GUI_VerdaderoFalso();
        //verdadero_falso.setVisible(true);
    }

    public void Iniciar_ExamenFinalizado() {
        examen_finalizado = new GUI_ExamenFinalizado();
        examen_finalizado.setVisible(true);
    }

    public void Iniciar_RespuestasCorrectas() {
        respuestas_correctas = new GUI_RespuestasCorrectas();
        respuestas_correctas.setVisible(true);
    }

    public void Iniciar_FinalizarPrograma() {
        finalizar_programa = new GUI_FinalizarPrograma();
        finalizar_programa.setVisible(true);
    }

    /** Metodos getter: Solo los que necesitare para acceder a sus metodos (los metodos que permiten hacerle algo
    a sus componentes) para mentener el pilar del "Acomplamiento" en el controlador*/

    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_SeleccionarExamen getSeleccionarExamen() {
        return selecionar_examen;
    }

    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_IngresarInformacion getIngresarInformacion() {
        return ingresar_informacion;
    }

    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_InformacionExamen getInformacionExamen() {
        return informacion_examen;
    }
    
    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_OpcionMultiple getOpcionMultiple() {
        return opcion_multiple;
    }

    /** Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_VerdaderoFalso getVerdaderoFalso() {
        return verdadero_falso;
    }
    
    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_ExamenFinalizado getExamenFinalizado() {
        return examen_finalizado;
    }
    
    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes.*/
    public GUI_RespuestasCorrectas getRespuestasCorrectas() {
        return respuestas_correctas;
    }

    /*Para acceder a los metodos que permiten hacer algo a alguno de sus componentes */
    public GUI_FinalizarPrograma getFinalizarPrograma() {
        return finalizar_programa;
    }

}