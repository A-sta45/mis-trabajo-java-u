package ejemplo;
import java.util.Arrays;
import java.util.Scanner;

public class vacunas1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Paso 1: Ingresar el número de centros de distribución
        System.out.print("Ingrese el número de centros de distribución: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
            scanner.next(); 
        }
        int numCentros = scanner.nextInt();

        // Validar que haya al menos un centro
        if (numCentros < 1) {
            System.out.println("El número de centros debe ser al menos 1.");
            scanner.close();
            return;
        }

        // Paso 2: Ingresar los nombres de los centros
        String[] centros = new String[numCentros];
        System.out.println("Ingrese los nombres de los centros de distribución:");
        for (int i = 0; i < numCentros; i++) {
            System.out.print("Centro " + (i + 1) + ": ");
            centros[i] = scanner.next();
        }

        // Paso 3: Ingresar la matriz de distancias
        int[][] distancias = new int[numCentros][numCentros];
        System.out.println("\nIngrese las distancias entre los centros (en kilómetros):");
        for (int i = 0; i < numCentros; i++) {
            for (int j = 0; j < numCentros; j++) {
                if (i == j) {
                    distancias[i][j] = 0;
                } else if (j > i) { // Evitar ingresar dos veces la misma distancia
                    System.out.print("Distancia desde " + centros[i] + " hasta " + centros[j] + ": ");
                    int distancia = scanner.nextInt();
                    // Validar que la distancia sea positiva
                    while (distancia < 0) {
                        System.out.print("La distancia debe ser un número positivo. Inténtalo de nuevo: ");
                        distancia = scanner.nextInt();
                    }
                    distancias[i][j] = distancia;
                    distancias[j][i] = distancia; // Matriz simétrica
                }
            }
        }

        // Paso 4: Aplicar el Algoritmo Greedy para determinar la ruta de distribución
        boolean[] visitado = new boolean[numCentros];
        int[] rutaIndices = new int[numCentros + 1]; // Incluye retorno al origen
        int distanciaTotal = 0;

        // Empezamos desde el primer centro ingresado (índice 0)
        int centroActual = 0;
        rutaIndices[0] = centroActual;
        visitado[centroActual] = true;

        for (int i = 1; i < numCentros; i++) {
            int centroMasCercano = -1;
            int distanciaMinima = Integer.MAX_VALUE;

            for (int j = 0; j < numCentros; j++) {
                if (!visitado[j] && distancias[centroActual][j] < distanciaMinima) {
                    centroMasCercano = j;
                    distanciaMinima = distancias[centroActual][j];
                }
            }

            if (centroMasCercano != -1) {
                centroActual = centroMasCercano;
                rutaIndices[i] = centroActual;
                visitado[centroActual] = true;
                distanciaTotal += distanciaMinima;
            }
        }

        // Retornar al centro de origen
        distanciaTotal += distancias[centroActual][rutaIndices[0]];
        rutaIndices[numCentros] = rutaIndices[0];

        // Convertir los índices de la ruta a nombres para la salida
        String[] rutaNombres = new String[numCentros + 1];
        for (int i = 0; i < rutaIndices.length; i++) {
            rutaNombres[i] = centros[rutaIndices[i]];
        }

        // Paso 5: Imprimir la ruta y la distancia total
        System.out.println("\nRuta de Distribución de Vacunas (Algoritmo Greedy):");
        for (int i = 0; i < rutaNombres.length; i++) {
            System.out.print(rutaNombres[i]);
            if (i < rutaNombres.length - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("\nDistancia Total a Recorrer: " + distanciaTotal + " km");
    }
}
