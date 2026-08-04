package trabajoscorte3;
import java.util.Scanner;
public class Tvectores1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner entrada = new Scanner(System.in);
		  System.out.println("escribe la cantidad del vector");
		    int n =entrada.nextInt();
	        int a[] = new int[n];
	        
	        llenar(a, n);
	        System.out.println("Vector 1:");
	        mostrar(a);
	        System.out.println("\n escribe un valor ");
	        int f = entrada.nextInt();
	        multiplicar(a, f, n);
	        System.out.println("Vector 2:");
	        mostrar( multiplicar(a, f, n));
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
	 private static int[] multiplicar(int[] a, int f, int n) {
		  int b[] = new int[n];
		 for (int  p = 0; p <= a.length-1; p++  ) {
			 b[p] = a[p]*f;
		 }
		 return b; 
		}
}
