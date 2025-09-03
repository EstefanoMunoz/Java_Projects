package Modelo;

// Nota: Esta clase esta pensada poder ser modificada en el futuro para crear las preguntas de la "a)" a la "h)". Por ahora solo sera V/F y Opción Multiple.

/**Clase que define por si mismo un tipo de pregunta por una etiqueta de referencia y permite crearlos como
 * objetos manipulables para mostrar en ventanas*/
public class Pregunta {

    // Atributos privados
    private String tipo_Pregunta = "";       // Identicador/etiqueta del tipo de pregunta: VF o OM (por ahora.)
    private String pregunta = "";            // String con la pregunta.
    private String alternativas = "";        // String con las alternativas.
    private String respuesta_correcta = "";  // String con la respuesta correcta.
    private String respuesta_seleccionada = ""; // String con la respuesta seleccionada por el usuario.
    
    // Constructor privado (no se podrá instanciar directamente fuera de la clase)
    private Pregunta() {}

    // Metodos publicos

    /*Método estático "Factory" llamado "separador()" para crear una nueva Pregunta desde un String. Es un control
    centralizado de objetos de este tipo. Asi ya no tengo que definir el constructor y luego un metodo separador()
    para separar un string "preguntacompleta" y convertirlo a objeto "Pregunta" directamente*/

    /**Crea y retorna un objeto de la clase, separando un string con el formato de pregunta completa (etiqueta,
     * pregunta, alternativas, respuesta correcta. En ese orden) y las guarda en los atributos del objeto.*/
    public static Pregunta separador(String preguntaCompleta) {

        Pregunta objPregunta = new Pregunta();

        String[] preguntaSegmentada = preguntaCompleta.split("\n"); // Segmento la Pregunta Completa en: la etiqueta, pregunta y altenativas; en un array estatico.
        
        objPregunta.tipo_Pregunta = preguntaSegmentada[0].toLowerCase();  // Extraigo la etiqueta y lo guardo en el atributo del objeto pregunta.
        objPregunta.pregunta = preguntaSegmentada[1];                     // Extraigo la pregunta y lo guardo en el atributo del objeto pregunta.

        // Extraigo las alternativas si el tipo de pregunta las amerita. (Por ahora, solo "om")
        if (objPregunta.tipo_Pregunta.equals("om")) {   // En el caso de que el atributo "pregunta" del "objeto Pregunta" sea del tipo: "om"

            // Guardo cada altenativa en un solo "String".
            for (int i=2; i<preguntaSegmentada.length-1; i++) {

                if (i == preguntaSegmentada.length-2) { // Es para que en la ultima alternativa, no le agregue un "\n" al final.
                    objPregunta.alternativas += preguntaSegmentada[i];
                } else {
                    objPregunta.alternativas += preguntaSegmentada[i] + "\n";
                }
            }
            //System.out.print(alternativas);

        } else if (objPregunta.tipo_Pregunta.equals("vf")) {
            objPregunta.alternativas = "a) Verdadero\nb) Falso";
        } // Aqui podria definir mas "else if" para otro pregunta de etiquetas diferentes.

        // Extraigo la respuesta correcta
        objPregunta.respuesta_correcta = preguntaSegmentada[preguntaSegmentada.length-1].substring(10);

        return objPregunta; // Se retorna la dirección de memoria del objeto tipo "Pregunta" recien creado, y no una copia.
    }

    // Metodos getters

    public String getTipoPregunta() {
        return tipo_Pregunta;
    }

    public String getPregunta() {
        return pregunta;
    }

    public String getAlternativas() {
        return alternativas;
    }

    public String getRespuestaCorrecta() {
        return respuesta_correcta;
    }

    public String getRespuestaSeleccionada() {
        return respuesta_seleccionada;
    }

    // Metodos setters
    
    public void setRespuestaSeleccionada(String respuesta) {
        respuesta_seleccionada = respuesta;
    }

    /*public void mostrarTodo() {
        System.out.print(tipo_Pregunta + "\n" + pregunta + "\n" + alternativas + "\n" + respuesta_correcta);
    }*/

    /*public static void main(String[] args) {
        /*Pregunta.separador() -> Seria el metodo estatico "Factory" porque solo lo puede llamar la clase
        "Pregunta"; y como "separador()" crea y retorna el objeto creado, no necesito hacer un "new Pregunta()"
        para crear un objeto ya que lo hace "automaticamente"
        
        Pregunta question = Pregunta.separador("OM\n1.¿alfjalskdjflkajsdlf?\na)...\nb)...\nc)...\nd)...\nRespuesta:a)...");
        //System.out.println(question.getAlternativas());
        for (String x : question.getAlternativas().split("\n")){
            System.out.print(x);
        }

        /* Me sirve difinir la creación de objetos "Pregunta" de esta manera porque se leera diferentes strings 
        preguntaCompleta y transformalas en objetos y luego mostrarlos en ventanas
    }*/

}