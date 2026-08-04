package parcial;
import java.util.Scanner;

public class Parcial2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        do {
            System.out.print("Ingrese el tamaño del vector: ");
            n = scanner.nextInt();
        } while (n < 5);

        int[] vector = new int[n];
        System.out.println("Ingrese los números del vector:");
        for (int i = 0; i < n; i++) vector[i] = scanner.nextInt();

        int mitad = n / 2;
        int[] seg1 = new int[mitad], seg2 = new int[mitad];

      
        if (n % 2 == 1) {
            for (int i = 0; i < mitad; i++) seg1[i] = vector[i];
            for (int i = mitad + 1, j = 0; i < n; i++, j++) seg2[j] = vector[i];

            burbuja(seg1);
            insercion(seg2);

            mostrar(seg1, seg2, vector[mitad]);
        } else {
            for (int i = 0; i < mitad; i++) {
                seg1[i] = vector[i];
                seg2[i] = vector[mitad + i];
            }

            burbuja(seg1);
            insercion(seg2);

            mostrar(seg1, seg2, -1);
        }

        scanner.close();
    }

    public static void burbuja(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    public static void insercion(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i], j = i - 1;
            while (j >= 0 && arr[j] > key) arr[j + 1] = arr[j--];
            arr[j + 1] = key;
        }
    }

    public static void mostrar(int[] seg1, int[] seg2, int excluido) {
        for (int i : seg1) System.out.print(i + " ");
        if (excluido != -1) System.out.print(excluido + " ");
        for (int i : seg2) System.out.print(i + " ");
        System.out.println();
    }
}
