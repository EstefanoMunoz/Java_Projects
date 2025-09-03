package Modelo;

//import java.io.File.*;    // Ofrece "readString()": Para leer todo el contenido del archivo ".txt"
import java.io.*;           // Ofrece "BufferReader() y FileReader()": Para leer linea a linea o caracter por caracter de cada linea.
import java.util.*;         // Para utilizar "Scanner", "List" y "Map".

public class LectorExamen {
    
    // Definición de metodos
    private String asignatura = "";
    private String nombre_Examen = "";
    private List<String> bancoPreguntas;
    private Map<String,Integer> informacion;  // Es equivalente a un diccionario con "key:value" de python.

    /**Lee un archivo ".txt" con un formato de preguntas y alternativas. Luego retorna lista con todas ellas en
     * sus indices*/
    public boolean leerArchivoExam(String archivo) {
    
        /*String archivo;
        Scanner reader = new Scanner(System.in);
        
        System.out.print("Ingresa el nombre del archivo: ");
        archivo = reader.nextLine();*/
 
        // Se hace lo siguiente para asegurar que se reinicien los atributos cada que se llama a "leerArchivoExam()":
        /*if (!asignatura.isEmpty() || !nombre_Examen.isEmpty() || bancoPreguntas != null || informacion != null) {
        
            asignatura = "";
            nombre_Examen = "";
            bancoPreguntas = null;
            informacion = null;
        }*/

        bancoPreguntas = new ArrayList<>();
        informacion = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/Modelo/" + archivo))) { // Se intenta leer un archivo, con el nombre almacenado en "archivo".
            
            String linea_texto = "";
            String texto = "";
            String etiqueta_pregunta = "";
            int contador = 1;   // Para asignarle a la primera pregunta.

            // Primero, extraer la asignatura y el nombre del examen.
            asignatura = br.readLine();
            nombre_Examen = br.readLine();

            // Todo esto es para construir y almacenar toda una pregunta y sus alternativas en un solo "String" leido desde el archivo para luego almacenar cada uno en una lista.
            while ((linea_texto = br.readLine()) != null) { // Mientras "linea_texto = br.readLine()" no sea igual a null, es decir, aun no llegua al final del archivo, entonces haz...
        
                /* Dentro de este if, se crearan "items" como registros en el map "informacion" segun el tipo de pregunta donde se llevara un conteo de cada tipo de pregunta leido en el archivo.
                     * Ej: - item 1: "om":2
                     *     - item 2: "vf":4
                */
                if (linea_texto.equals("finalpregunta")) {   // Si ahora "line_texto" es un "", entonces haz...
                    
                    // Si entra aqui, significa que ya se extrajo la etiqueta de la pregunta, la pregunta y sus alterantivas (en ese orden) en un solo String "texto".
                    bancoPreguntas.add(texto.substring(0,3) + contador + ". " + texto.substring(3));   // banco_preguntas.add(texto); -> Estaba asi de simple, pero lo modifique para incertar un contador a cada pregunta.
                    etiqueta_pregunta = texto.substring(0, 2).toLowerCase();    // Aqui "etiqueta_pregunta" guarda "OM" o "VF", es decir, es lo que referencia al tipo de pregunta despues de esa etiqueta de pregunta.

                    if (etiqueta_pregunta.equals("om")) {

                        /*informacion.compute("om", (key, value) -> {
                            if (value == null) return 0; // Si "value" es null (es decir, "key" no existe porque no tiene un valor asociado), crea la clave "om" con valor "0".
                            else return value + 1;  //  En caso contrario, (es decir, "key" si existe porque si tiene un valor asociado), modifica el valor asociado con esta operación "value + 1".
                        });*/
                        
                        // Se crea un nuevo item: "om":1 , si no existe en "informacion" o, solo se actualiza el valor "0" con "value + 1". El "value + 1" se refiere a que cuenta 1 vez por cada que se lee un "om" en el if anterior.
                        informacion.compute("om", (key,value) -> value == null ? 1 : value + 1);    // Es la version contraida de lo comentado arriba.

                    } else if (etiqueta_pregunta.equals("vf")) {

                        // Se crea un nuevo item: "vf":1 , si no existe en "informacion" o, solo se actualiza el valor "0" con "value + 1". El "value + 1" se refiere a que cuenta 1 vez por cada que se lee un "vf" en el if anterior.
                        informacion.compute("vf", (key,value) -> value == null ? 1 : value + 1);
                    }
                    
                    contador++; // Por cada pregunta, se incrementa en 1.
                    texto = ""; // Que se reinicie "texto" como un String "vacio" para poder construir la siguiente pregunta.

                } else {
                    texto += linea_texto + "\n";    // Se va añadiendo cada linea leida del archivo en "texto".
                }
            }

            //System.out.println(bancoPreguntas);
            //System.out.println(informacion);

            return true;    // Para dar a entender que se encontro el archivo y que la lectura de las preguntas fue un exito.

        } catch (IOException e) {   // En caso de que no encuentre el nombre del archivo, genera error. Sin embargo, con "catch (IOException)", lo manejamos.
            //System.out.println("Error de lectura. No se encontro el nombre del archivo.");
            return false;   // Para dar a entender que hubo un error al leer el archivo (no lo encontro). No hizo nada despues de eso.
        }

        //reader.close();
    }

    // Metodos getter

    public String getNombreExamen() {
        return nombre_Examen;
    }

    public String getAsignatura() {
        return asignatura;
    }
    
    public Map<String,Integer> getInformacion() {
        return informacion;
    }

    public List<String> getBancoPreguntas() {
        return bancoPreguntas;
    }

    /*public static void main(String[] args) {
        LectorExamen x = new LectorExamen();
        x.leerArchivoExam("1.txt");
    }*/
}