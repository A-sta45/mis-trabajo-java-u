package recursividad;
import java.util.Scanner;
public class recur1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  x,f;
		Scanner entrada = new Scanner(System.in);
		System.out.print("el numero hasta el limite de la suma");
		x= entrada.nextInt();	
		System.out.println("la suma de 1 hasta "+ x + " es igual " +	suma(x) );
		f = suma(x);
	}

	private static int suma(int x) {
		// TODO Auto-generated method stu
		if (x <= 1) {
		   return 1;
		}
		return x+ suma(x-1) ;
	}

}
