package parcial;
import java.util.Scanner;
public class parcil11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escribe el limite superior");
        num = entrada.nextInt();
        int[][] matriz = new int[num][num];

        // Llenado de la matriz
        for (int Fill = 0; Fill < num; Fill++) {
            for (int Col = 0; Col <= Fill; Col++) {
                matriz[Fill][Col] = Col + 1;
            }   
        }

        // Impresión de la matriz
        System.out.println("Matriz generada:");
        for (int Fill = 0; Fill < num; Fill++) {
            for (int Col = 0; Col < num; Col++) {
                System.out.print(matriz[Fill][Col] + "\t");
            }
            System.out.println();
        }
    }

}
