package corte3;

import java.util.Scanner;
import java.util.Scanner;
public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int f, x;
		Scanner entrada = new Scanner(System.in);
		System.out.print("numero de factorial");
		x= entrada.nextInt();	
        f =fac(x);
System.out.println("FACTORIAL DE " + x +  " ES " +f);
	}

	private static int fac(int n) {
		if (n == 0)
		    return 1;
		else 
		  return(fac(n-1)*n);
		
	}

}
