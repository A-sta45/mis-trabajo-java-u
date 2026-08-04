package forwork;
import java.util.Scanner; 
public class menornumero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
	    int n, x, y;
	    System.out.println( "escriba la cantidad de numeros que vas a dijistar");
		n = entrada.nextInt();
		System.out.println( "escribe un numero");
		y = entrada.nextInt();
		for (int a=1; a<=n-1; a++ ) {
			System.out.println( "escribe un numero");
			x = entrada.nextInt();
			if (x < y)  
			y = x;
		}
		System.out.println( "la cantidad minima es " +y);
	}

}
