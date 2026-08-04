package corte3;

import java.util.Scanner;

public class quizz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int a[] = new int[10];
		int b[] = new int[10];


			llenar(a);
			System.out.println(" vector 1");
			mostrar(a);
			System.out.println("\n vector 2");
			System.out.println("\n" +elementos(a));
	}

	private static void llenar(int a[] ) {	
	      for (int i = 0; i< 10; i++  ) {
		  a[i] = (int)((Math.random()*5)+1);
		 
	     }
	   }
	  private static void mostrar(int a[]) {	
	     for (int  p = 0; p < 10 ; p++  ) {
	     System.out.print(a[p]+ "\t");
	      }
	   }
	  private static int[]  elementos(int a[]) { 
		int b[] = {0,0,0,0,0,0,0,0,0,0};
		for (int  p = 0; p < 10 ; p++  ) {
		if (a[0] == a[p] ) {
	  }
		}
		return b;
		}
	    
}
