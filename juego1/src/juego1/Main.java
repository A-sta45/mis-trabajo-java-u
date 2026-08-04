package juego1;
import javax.swing.JOptionPane;

public class Main {
    public static void Main(String[] args) {
        ElectroDesafio electro = new ElectroDesafio();
        boolean salir = false;

        do {
            String opcion = JOptionPane.showInputDialog(null,
                    "Menú\n" +
                            "1. Jugar\n" +
                            "2. Ver puntaje\n" +
                            "3. Salir",
                    "Trivia de ElectroDesafío", JOptionPane.QUESTION_MESSAGE);

            try {
                int opcionEntera = Integer.parseInt(opcion);

                switch (opcionEntera) {
                    case 1:
                        electro.jugar();
                        break;
                    case 2:
                        electro.getPuntaje();
                        break;
                    case 3:
                        salir = true;
                        JOptionPane.showMessageDialog(null, "¡Gracias por jugar! Hasta la próxima.", "Salir", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida. Intenta de nuevo.", "Error", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingresa un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (!salir);
    }
}
