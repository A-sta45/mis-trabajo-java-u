package corte3;
import java.util.Scanner;
public class funcion1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		System.out.println("escriba la cantidad de elementos del vector");
		int n = entrada.nextInt();
		int a[] = new int[n];
		int di[] = new int[2];
		int s=0;
			llenar(a, n);
			System.out.println(" vector 1");
			mostrar(a);
		 di = numeros(a);
		 System.out.println("\n pares e impares ");
		 mostrar(di);
	}

	  private static void llenar(int a[], int n ) {	
	      for (int i = 0; i<= n-1; i++  ) {
		  a[i] = (int)(Math.random()*6);
	     }
	   }
	  private static void mostrar(int a[]) {	
		     for (int  p = 0; p <= a.length-1; p++  ) {
		     System.out.print(a[p]+ "\t");
		      }
		   }
	  private static int[]  numeros (int a[]) {
		  int d[] = {0,0};
		  for (int  p = 0; p <= a.length-1 ; p++  ) {
			  if (a[p]% 2 == 0 ) {
				  d[0]++;
			  }else {
				  d[1]++;
			  }
		  }
		return d;
		 
	  }
}
