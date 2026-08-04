package trabajoscorte3;
import java.util.Scanner;
public class Tvectores2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		System.out.println("cuantos elementos");
		int n =entrada.nextInt();
		int a3[] = new int[n];	
		int a[] = new int[n];
		int a2[]=new int[n];
			llenar(a, n);
			llenar(a2, n);
			System.out.println(" vector 1");
			mostrar(a);
			System.out.println("\n vector 2");
			mostrar(a2); ;
			System.out.println("\n la suma de los vectores es ");
			suma (a, a2, a3);
			mostrar(a3);
	}
	   private static void llenar(int a[], int n ) {	
	      for (int i = 0; i<= n-1; i++  ) {
		  a[i] = (int)(Math.random()*6);
	     }
	   }
	  private static void mostrar(int a[]) {	
	     for (int  p = 0; p <= a.length-1 ; p++  ) {
	     System.out.print(a[p]+ "\t");
	      }
	   }
	 private static void suma(int a[],int a2[],int a3[]) {
		
		 for (int i = 0; i<= a.length-1; i++  ) {
			  a3[i] = (a[i]+ a2[i]);
		 }
  }
}

