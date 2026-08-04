package recursividad;
import java.util.Scanner;
public class recur3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  x,f;
		Scanner entrada = new Scanner(System.in);
		System.out.print("el numerto de digitos");
		x= entrada.nextInt();	
		System.out.println(" los digitos son "	+ fibonacci(x) );
		f = fibonacci(x);


	}

	private static int fibonacci(int x) {
		// TODO Auto-generated method stub
		if (x <=1)
			return x;
		else 
			return fibonacci(x-1) + fibonacci(x-2);
	}

}
