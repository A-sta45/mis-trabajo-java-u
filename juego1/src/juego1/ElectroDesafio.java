import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Scanner;

public class ElectroDesafio {
    private ArrayList<Pregunta> preguntas = new ArrayList<>();
    private int puntaje = 0;

    public ElectroDesafio() {
        inicializarPreguntas();
    }

    public void inicializarPreguntas() {
        preguntas.add(new Pregunta(
                "¿Cuál es la unidad de resistencia eléctrica?",
                new String[]{"Ohmio", "Amperio", "Voltio", "Faradio"},
                0
        ));
        preguntas.add(new Pregunta(
                "¿Qué tipo de componente es un transistor?",
                new String[]{"Resistor", "Capacitor", "Dispositivo activo", "Diodo"},
                2
        ));
        preguntas.add(new Pregunta(
                "¿Qué ley relaciona voltaje, corriente y resistencia?",
                new String[]{"Ley de Coulomb", "Ley de Ohm", "Ley de Kirchhoff", "Ley de Faraday"},
                1
        ));
        preguntas.add(new Pregunta(
                "¿Qué mide un multímetro?",
                new String[]{"Resistencia", "Corriente", "Voltaje", "Todas las anteriores"},
                3
        ));
    }

    public void jugar() {
        Scanner scanner = new Scanner(System.in);

        for (Pregunta pregunta : preguntas) {
            // Mostrar pregunta y opciones
            System.out.println("\n" + pregunta.getEnunciado());
            String[] opciones = pregunta.getOpciones();
            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". " + opciones[i]);
            }

            System.out.print("Selecciona tu respuesta (1-" + opciones.length + "): ");
            int respuesta = scanner.nextInt();

            // Verificar respuesta
            if (respuesta - 1 == pregunta.getRespuestaCorrecta()) {
                System.out.println("¡Correcto!");
                puntaje += 10; // Aumenta 10 puntos por respuesta correcta
            } else {
                System.out.println("Incorrecto. La respuesta correcta es: " +
                        opciones[pregunta.getRespuestaCorrecta()]);
                puntaje -= 5; // Penalización de 5 puntos por respuesta incorrecta
            }

            // Verificar si ha ganado
            if (puntaje >= 50) {
                JOptionPane.showMessageDialog(null, "¡Felicidades! Has ganado con " + puntaje + " puntos.");
                break; // Salir del bucle al ganar
            }
        }

    }

    public int getPuntaje() {
        return puntaje;
    }
}
	