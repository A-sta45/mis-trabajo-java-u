package clases;
import java.util.Scanner;
public class clasfor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub  

		
		
		
		int n, i, j=0;
		Scanner entrada = new Scanner(System.in);
		System.out.print( "escribe la cantidad de pares que quieres obtener");
		n = entrada.nextInt();
		for(i = 2; i<= n * 2 ; i+= 2) {
		j = j + i;
	    System.out.println(j);		
	}	
		
		
	}

}
