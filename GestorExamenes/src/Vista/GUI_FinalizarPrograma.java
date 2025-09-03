package Vista;

import javax.swing.*;
import java.awt.*;

public class GUI_FinalizarPrograma extends JFrame {
    
    // Atributos privados
    private JButton botonFinalizarPrograma;

    private JPanel panel_FlowLayout;

    // Constructor
    public GUI_FinalizarPrograma() {
        
        // Configuración de la ventana

        setSize(250,150);           // Tamaño de la ventana
        setTitle("Finalizar Programa");    // Titulo de la ventana.
        setLocationRelativeTo(null);           // Spawneara en el centro.
        setResizable(false);           // No se podra ajustar el tamaño con el cursor.
        setMinimumSize(new Dimension(250,150)); // Tamaño minimo de la ventana.
        getContentPane().setBackground(Color.white);         // Le colocamos un color blanco "A LA VENTANA".
        setDefaultCloseOperation(EXIT_ON_CLOSE);             // Establecemos el cierre automatico del programa al cerrar la ventana.

        // Configuración y creación de componentes

        // Configuración de "Boton"
        botonFinalizarPrograma = new JButton("Finalizar Programa");

        // Configuración del panel "FlowLayout"
        panel_FlowLayout = new JPanel(new FlowLayout());
        panel_FlowLayout.setBackground(Color.WHITE);

        panel_FlowLayout.add(botonFinalizarPrograma);

        // Configurar y organizar los componentes en la ventana.
        add(panel_FlowLayout, BorderLayout.CENTER);

        // Listener y evento al "botonFinalizarPrograma"
        botonFinalizarPrograma.addActionListener(e -> {finalizarPrograma();});
        
    }

    public void finalizarPrograma() {
        System.exit(0);
        JOptionPane.showMessageDialog(null, "Programa Finalizado");
    }
    
    /*public static void main(String[] args) {
        GUI_FinalizarPrograma x = new GUI_FinalizarPrograma();
        x.setVisible(true);
    }*/

}