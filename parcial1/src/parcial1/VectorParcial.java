package parcial1;
import java.util.Scanner;
public class VectorParcial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int n;
		int []vector;
		// definir el tamaño del vecto mayor a 5
		
		do {
			System.out.println("DIGITE UN DATO PARA EL VECTOR MAYOR A 5");
			n =entrada.nextInt();
			vector = new int[n];
	    }while (n <= 5);
		
		// digite los datos del vector
		for (int i = 0; i<= n-1; i++  ) {
			System.out.println("DIGITA LOS DATOS DEL VECTOR");
			vector[i] = entrada.nextInt();
		}
		// imprimir el vector original
		for (int i = 0; i<= n-1; i++  ) {
			System.out.print(vector[i]+"\t");
		}
		
		// tamaño del vector es par- impar
		if (n%2 == 0) {
			int v = n/2; 
			ordenar(vector, 0, v);
			ordenar(vector, v, n ); 
		}else {
			int f = (n+1)/2; 
			ordenar(vector, 0, f-1);
			ordenar(vector, f, n ); 
		} 
		
		// imprimir el vector corregido
		System.out.print("EL VECTOR ORDENADO ES \t");
		for (int i = 0; i<= n-1; i++  ) {
			System.out.print(vector[i]+"\t");
		}
	}
	// funcion para el ordenamiento del vector
	private static void ordenar( int vector[],int inicio, int finall ) {
		for (int i = inicio; i < finall-1; i++ ) {
			int auxiliar = i;
			for (int j = i+1 ; j< finall; j++  ) {
				if (vector[j]< vector[auxiliar]) {
					auxiliar = j;
				}
			}
			int x = vector[i];
			vector[i] = vector[auxiliar];
			vector[auxiliar]=x;
		}
	}
	
}
