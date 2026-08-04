package vectores;
import java.util.Scanner;
public class nxvector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		System.out.println("cuantos elementos");
		int n =entrada.nextInt();	
        int vec[] = new int[n];
		for (int i = 0; i<= n-1; i++  ) {	
		vec[i]= (int)(Math.random()*6);
		System.out.print("\n los elemnetos son " + vec[i]);		
		}

		System.out.println("\n cuantos elementos");
		int f  =entrada.nextInt();	
		for (int i = 0; i<= n-1; i++  ){
			System.out.println(" el resultador tras multiplicar el vector por "+f+ " es \n" + vec[i]*f);
		}
		
	}

}
