package forwork;
import java.util.Scanner;
public class factorialNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int  m = 1, y ;
		System.out.println( "tope de tabla de multiplicar");
		y = entrada.nextInt();
		for(int x=1; x <=y ; x++) {
			m = x*m;
		} 
		System.out.println( m);
	}
}
