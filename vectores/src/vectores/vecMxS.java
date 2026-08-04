package vectores;
import java.util.Scanner;
public class vecMxS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		System.out.println("cuantos ele3mentos");
		int n =entrada.nextInt();
		int lis[] = new int[n];
		int lis2[]=new int[n];
		int c =0 , f=0;
			llenar(lis, n);
			llenar(lis2, n);
			System.out.println(" vector 1");
			mostrar(lis, n);
			System.out.println("\n vector 2");
			mostrar(lis2, n); 
			System.out.println("\n el valor de la suma es ");
			System.out.println(multiplicar(lis, n, lis2, c, f ));
	}
	   private static void llenar(int lis[], int n ) {	
	      for (int i = 0; i<= n-1; i++  ) {
		  lis[i] = (int)(Math.random()*6);
	     }
	   }
	  private static void mostrar(int lis[], int n) {	
	     for (int  p = 0; p <= n -1 ; p++  ) {
	     System.out.print(lis[p]+ "\t");
	   }
		 }
	  private static int multiplicar (int lis[], int n ,int lis2[], int c, int f ) {
		  for (int i = 0; i<= n-1; i++) {
			 c = lis[i] * lis2[i];
			 f = f + c; 
		  } 
		  return f;
	  } 
	 }
