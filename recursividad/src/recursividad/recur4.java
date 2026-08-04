package recursividad;

import java.util.Scanner;

public class recur4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int f,  x;
		Scanner entrada = new Scanner(System.in);
		System.out.print("el numerto de digitos");
		x= entrada.nextInt();	
		System.out.println(" los digitos son "	+ binario(x) );
		f = binario(x);
	}

	private static int binario(int x) {
		// TODO Auto-generated method stub
		if(x <= 1)
		return 1;
		else
		return binario(x/2) + binario(x%2); 	
	}

}
