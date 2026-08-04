package Rokola;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class main {

public static void main(String[] args) {
		// TODO Auto-generated method stub
        rokola rockola = new rokola();
        boolean salir = false;

        while (!salir) {
            String[] opciones = {"Agregar canción", "Ver canciones en la cola", "Ver total de canciones", 
                                 "Ver primera y última canción", "Reproducir canción", "Salir"};
            int opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Menú Rockola",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0: // Agregar canción
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre de la canción:");
                    String duracionStr = JOptionPane.showInputDialog("Ingrese la duración de la canción (en segundos):");
                    try {
                        int duracion = Integer.parseInt(duracionStr);
                        rockola.agregarCancion(nombre, duracion);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Duración inválida. Debe ser un número entero.");
                    }
                    break;
                case 1: // Ver canciones en la cola
                    rockola.verCanciones();
                    break;
                case 2: // Ver total de canciones en la cola
                    rockola.verTotalCanciones();
                    break;
                case 3: // Ver primera y última canción
                    rockola.verPrimeraYUltimaCancion();
                    break;
                case 4: // Reproducir canción
                    rockola.reproducirCancion();
                    break;
                case 5: // Salir
                    salir = true;
                    JOptionPane.showMessageDialog(null, "Saliendo de la Rockola...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    
	}
}