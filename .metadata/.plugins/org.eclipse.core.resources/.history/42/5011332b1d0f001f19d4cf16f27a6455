package vectores;

import java.util.Scanner;

public class p4 {



		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Scanner entrada = new Scanner(System.in);
			System.out.println("cuantos ele3mentos");
			int n =entrada.nextInt();
			int a3[] = new int[n];	 
			int a[] = new int[n];
			int a2[]=new int[n];
			boolean f;
				llenar(a, n);
				llenar(a2, n);
				System.out.println(" vector 1");
				mostrar(a, n);
				 System.out.println("\n escogue el elemento");
				 int t =entrada.nextInt();
				 f = verdad(a, n, t );
				 if (f == true ) {
				 System.out.println("el numero escogido esta");	 
				 }else {
					 System.out.println("el numero escogido no esta");	 	 
				 }
					 
				 
		}
		   private static void llenar(int a[], int n ) {	
		      for (int i = 0; i<= n-1; i++  ) {
			  a[i] = (int)(Math.random()*6);
		     }
		   }
		  private static void mostrar(int a[], int n) {	
		     for (int  p = 0; p <= n -1 ; p++  ) {
		     System.out.print(a[p]+ "\t");
		      }
		   }
		 private static void suma(int a[],int a2[],int a3[], int n) {
			 
			 for (int i = 0; i<= n-1; i++  ) {
				  a3[i] = (a[i]+ a2[i]);
			 } 
	   }

		 
		private static boolean verdad (int a[], int n, int t ) {
			 for (int i = 0; i<= n-1; i++) {
              if (a[i]== t) {
              return true;
              }
              
			 }
			 return false;
		} 
	}

