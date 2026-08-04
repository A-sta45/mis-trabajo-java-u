package tallercondicional;
import java.util.Scanner; 
public class par_impar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);
		int n1;
		
		System.out.println( "escribe un numero");
		n1 = entrada.nextInt();
	
		
		if(n1%2 == 0){
			System.out.println("es par");
			
		}
		else {
			System.out.println("no es par");
		}
	}

}
