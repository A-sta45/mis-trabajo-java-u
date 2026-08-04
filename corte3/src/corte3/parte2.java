package corte3;
import java.util.Scanner;
public class parte2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		System.out.println("escriba la cantidad de elementos del vector");
		int n = entrada.nextInt();
		int a[] = new int[n];
		int d[] = new int[10];
			llenar(a,n );
			System.out.println(" vector 1");
		   d=ocurrencias(a);
		   mostrar(d);
	}
	
	 private static void llenar(int a[], int n ) {	
	      for (int i = 0; i<= n -1; i++  ) {
		  a[i] = (int)(Math.random()*10);
	     }
	   }
	  private static void mostrar(int a[]) {	
		     for (int  p = 0; p <=a.length-1 ; p++  ) {
		     System.out.print(a[p]+ "\t");
		      }
		   }
     private static int[] ocurrencias(int a[]) {
    	 int d[] = {0,0,0,0,0,0,0,0,0,0};
    	 int n;
    	 for (int  p = 0; p < 100 ; p++  ) {
			  n = (int)(Math.random()*10);
			  d[n]++;
			  }
    	 return d;
     } 
}
