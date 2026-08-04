package corte3;
import java.util.Scanner;

public class parte3 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int a[] = new int[10];

        llenar(a);
        System.out.println("Vector 1:");
        mostrar(a);

        int[] b = elementos(a);
        System.out.println("\nElementos Repetidos:");
        mostrar(b);
    }

    private static void llenar(int a[]) {
        for (int i = 0; i < 10; i++) {
            a[i] = (int) ((Math.random() * 5) + 1);
        }
    }

    private static void mostrar(int a[]) {
        for (int p = 0; p < a.length; p++) {
            System.out.print(a[p] + "\t");
        }
    }

    private static int[] elementos(int a[]) {
        int[] b = new int[10]; 
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
            b[i]= a[i];
     }}}
 return b;    
    }}
   