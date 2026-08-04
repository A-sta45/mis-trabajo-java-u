package recursividad;

import java.util.Scanner;

public class ejercicioenclase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  x,f,f1,x1;
		double e;
		Scanner entrada = new Scanner(System.in);
		System.out.print("digite un valor");
		x= entrada.nextInt();	
		e = suma(x);
		f1 =fac(x);
		System.out.println("sumatoria = " +e);
	}
	

	private static int fac(int n) {
		if (n == 0)
		    return 1;
		else 
		  return(fac(n-1)*n);
		
	   
	}


	private static double suma(int n) {
		// TODO Auto-generated method stub
		if (n <= 0) 
			   return 0;
		else
			return 1.0 /fac(n-1)+ suma(n-1);
	}

}
