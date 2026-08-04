package forwork;
import java.util.Scanner; 
public class sumadecuadrados {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner entrada = new Scanner(System.in);
    int n, x=0;
    System.out.println( "escriba la cantidad de numeros que se van a sumar");
	n = entrada.nextInt();
	for (int a=1; a<=n; a++ ) {
		x = x + (a*a);
		
	}
	System.out.println("el resultado de la suma es "  +x);
	}

}
