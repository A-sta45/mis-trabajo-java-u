package parciales;
import java.util.Scanner;
public class parcial3 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		double x = 0, j ; 
		int n ;
	    Scanner entrada = new Scanner(System.in);
		System.out.print( "escribe n para determinar la suma");
		n = entrada.nextInt();
		for(int i = 1 ; i<= n  ; i++) {
		j  =(float) 1/i;
		x = x + j;
		System.out.println(j);
		}
		System.out.print(x);
		
	}

}
