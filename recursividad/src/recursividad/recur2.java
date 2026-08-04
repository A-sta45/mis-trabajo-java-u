package recursividad;

import java.util.Scanner;

public class recur2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  x,f;
		Scanner entrada = new Scanner(System.in);
		System.out.print("el numerto de digitos");
		x= entrada.nextInt();	
		System.out.println(" los digitos son "	+digitos(x) );
		f = digitos(x);

	}

	private static int digitos(int x) {
		// TODO Auto-generated method stub
		if (x < 10) {
		  return 1;
		}
		return  1 + digitos(x/10);
	}

}
