
/*
Estoy aplicando el metodo MVC: Modelo-Vista-Controlador
 * Modelo (Model):
 *   - Es la lógica de negocio de la aplicación.
 *   - En Java, el modelo suele representar los objetos que contienen la información (por ejemplo, las clases que se conectan con bases de datos).
 * Vista (View):
 *   - Es la interfaz de usuario (UI).
 *   - Se encarga de mostrar la información al usuario y de enviar las interacciones del usuario al controlador.
 * Controlador (Controller):
 *   - Es el intermediario entre el modelo y la vista.
 *   - Maneja la lógica de cómo se deben manipular los datos y controla las interacciones del usuario, actualizando la vista o el modelo según sea necesario.
*/

import Controlador.*;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            Controlador controlador = new Controlador();
            controlador.Iniciar();
        });
    }
}