package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**Esta ventana se creará una vez, y funcionará como esqueleto para no tener que crear varios objetos de esta
 * ventana y tener que llevar una referencia de cada uno. Entonces, por cada que se quiera mostrar una ventana de
 * la pregunta, esta tomará este esqueleto y mostrará los datos de la pregunta anterior o posterior.*/
public class GUI_OpcionMultiple extends JFrame {

    // Atributos privados

    private JTextArea cuadroPregunta; // Sera manipulado afuera en el controlador por un metodo.

    private JButton botonA; // Se asignará desde el controlador con el método: setText_BotonA(String texto)
    private JButton botonB;
    private JButton botonC;
    private JButton botonD;

    private JButton botonAtras;
    private JButton botonDinamico;  // Este botón cambiará de "Siguiente" a "Enviar Respuestas" en la última pregunta.

    private JPanel panelPrincipal;
    private JPanel panelOpciones;
    private JPanel panelNavegacion;

    private String comandoA;
    private String comandoB;
    private String comandoC;
    private String comandoD;

    private final Color COLOR_SELECCIONADO = new Color(144, 238, 144); // Verde
    private final Color COLOR_NORMAL = UIManager.getColor("Button.background");

    // Constructor
    public GUI_OpcionMultiple() {

        setSize(500, 400);
        setTitle("Examen");
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setBackground(Color.WHITE);
        setContentPane(panelPrincipal);

        cuadroPregunta = new JTextArea();
        cuadroPregunta.setEditable(false);
        cuadroPregunta.setLineWrap(true);
        cuadroPregunta.setWrapStyleWord(true);
        cuadroPregunta.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cuadroPregunta.setBackground(Color.WHITE);
        cuadroPregunta.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        cuadroPregunta.setRows(4);
        cuadroPregunta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        panelPrincipal.add(cuadroPregunta);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        panelOpciones = new JPanel(new GridLayout(2, 2, 10, 10));
        panelOpciones.setBackground(Color.WHITE);

        botonA = new JButton("a)");
        botonB = new JButton("b)");
        botonC = new JButton("c)");
        botonD = new JButton("d)");

        botonA.addActionListener(e -> {
            botonA.setBackground(COLOR_SELECCIONADO);
            botonB.setBackground(COLOR_NORMAL);
            botonC.setBackground(COLOR_NORMAL);
            botonD.setBackground(COLOR_NORMAL);
        });

        botonB.addActionListener(e -> {
            botonB.setBackground(COLOR_SELECCIONADO);
            botonA.setBackground(COLOR_NORMAL);
            botonC.setBackground(COLOR_NORMAL);
            botonD.setBackground(COLOR_NORMAL);
        });

        botonC.addActionListener(e -> {
            botonC.setBackground(COLOR_SELECCIONADO);
            botonA.setBackground(COLOR_NORMAL);
            botonB.setBackground(COLOR_NORMAL);
            botonD.setBackground(COLOR_NORMAL);
        });

        botonD.addActionListener(e -> {
            botonD.setBackground(COLOR_SELECCIONADO);
            botonA.setBackground(COLOR_NORMAL);
            botonB.setBackground(COLOR_NORMAL);
            botonC.setBackground(COLOR_NORMAL);
        });

        panelOpciones.add(botonA);
        panelOpciones.add(botonB);
        panelOpciones.add(botonC);
        panelOpciones.add(botonD);

        panelPrincipal.add(panelOpciones);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        panelNavegacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        panelNavegacion.setBackground(Color.WHITE);

        botonAtras = new JButton("Atrás");
        botonDinamico = new JButton("Siguiente");

        panelNavegacion.add(botonAtras);
        panelNavegacion.add(botonDinamico);

        panelPrincipal.add(panelNavegacion);
    }

    public void setText_CuadroPregunta(String pregunta, String alternativas) {
        this.cuadroPregunta.setText(pregunta + "\n" + alternativas);
    }

    public void setText_BotonDinamico(String texto) {
        botonDinamico.setText(texto);
    }

    public void addActionComand_Botones(String alternativas) {
        String[] lista = alternativas.split("\n");
        if (lista.length >= 4) {
            botonA.setActionCommand(lista[0]);
            botonB.setActionCommand(lista[1]);
            botonC.setActionCommand(lista[2]);
            botonD.setActionCommand(lista[3]);

            comandoA = lista[0];
            comandoB = lista[1];
            comandoC = lista[2];
            comandoD = lista[3];
        }
    }

    // Método para resetear colores al pasar de pregunta
    public void resetSeleccion() {
        botonA.setBackground(COLOR_NORMAL);
        botonB.setBackground(COLOR_NORMAL);
        botonC.setBackground(COLOR_NORMAL);
        botonD.setBackground(COLOR_NORMAL);
    }

    public String get_ActionComand_BotonA() { return comandoA; }
    public String get_ActionComand_BotonB() { return comandoB; }
    public String get_ActionComand_BotonC() { return comandoC; }
    public String get_ActionComand_BotonD() { return comandoD; }

    public void addEvent_BotonA(ActionListener listener) { botonA.addActionListener(listener); }
    public void addEvent_BotonB(ActionListener listener) { botonB.addActionListener(listener); }
    public void addEvent_BotonC(ActionListener listener) { botonC.addActionListener(listener); }
    public void addEvent_BotonD(ActionListener listener) { botonD.addActionListener(listener); }
    public void addEvent_BotonAtras(ActionListener listener) { botonAtras.addActionListener(listener); }
    public void addEvent_BotonDinamico(ActionListener listener) { botonDinamico.addActionListener(listener); }
}
