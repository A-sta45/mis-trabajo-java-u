package ejemplo;
import java.util.Arrays;
public class ejemplo {


	    
	    // Definir el número de ciudades
	    private static final int NUM_CIUDADES = 4;

	    // Definir una matriz de distancias entre las ciudades
	    private static final int[][] distancias = {
	        {0, 10, 15, 20},
	        {10, 0, 35, 25},
	        {15, 35, 0, 30},
	        {20, 25, 30, 0}
	    };

	    // Calcular la distancia total de una ruta
	    public static int calcularDistancia(int[] ruta) {
	        int distanciaTotal = 0;
	        for (int i = 0; i < ruta.length - 1; i++) {
	            distanciaTotal += distancias[ruta[i]][ruta[i+1]];
	        }
	        // Agregar la distancia para volver a la ciudad de origen
	        distanciaTotal += distancias[ruta[ruta.length - 1]][ruta[0]];
	        return distanciaTotal;
	    }

	    // Método principal para resolver el problema del Agente Viajero
	    public static void main(String[] args) {
	        int[] ciudades = {0, 1, 2, 3};  // Representa las ciudades
	        int[] mejorRuta = Arrays.copyOf(ciudades, ciudades.length);
	        int mejorDistancia = calcularDistancia(mejorRuta);

	        // Generar todas las permutaciones posibles para encontrar la mejor ruta
	        while (siguientePermutacion(ciudades)) {
	            int distanciaActual = calcularDistancia(ciudades);
	            if (distanciaActual < mejorDistancia) {
	                mejorDistancia = distanciaActual;
	                mejorRuta = Arrays.copyOf(ciudades, ciudades.length);
	            }
	        }

	        // Imprimir la mejor ruta y la distancia mínima
	        System.out.println("Mejor ruta: " + Arrays.toString(mejorRuta));
	        System.out.println("Distancia mínima: " + mejorDistancia);
	    }

	    // Función para generar la siguiente permutación en lexicográfico orden
	    private static boolean siguientePermutacion(int[] ciudades) {
	        int i = ciudades.length - 2;
	        while (i >= 0 && ciudades[i] >= ciudades[i + 1]) i--;

	        if (i < 0) return false;

	        int j = ciudades.length - 1;
	        while (ciudades[j] <= ciudades[i]) j--;

	        intercambiar(ciudades, i, j);

	        for (int k = i + 1, l = ciudades.length - 1; k < l; k++, l--) {
	            intercambiar(ciudades, k, l);
	        }

	        return true;
	    }

	    // Función para intercambiar dos elementos
	    private static void intercambiar(int[] ciudades, int i, int j) {
	        int temp = ciudades[i];
	        ciudades[i] = ciudades[j];
	        ciudades[j] = temp;
	    }
	}

