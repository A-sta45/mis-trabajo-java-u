package tallercondicional;
import java.util.Scanner;
public class triangulos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			Scanner entrada = new Scanner(System.in);
			int n1, n2 , n3;
			
			System.out.println( "escribe el primero lado del triangulo");
			n1 = entrada.nextInt();
			System.out.println( "escribe el segundo lado del triangulo");
			n2 = entrada.nextInt();
			System.out.println( "escribe el tercer lado del triangulo");
			n3 = entrada.nextInt();
			
			if(n1 == n2 && n1 == n3 ) {
				System.out.println( "equilatero");
			}
			else {
				if (n1 != n2 && n1 != n3 && n2 != n3 ) {
					System.out.println( "escaleno");
				}
				else {
					System.out.println( "isoceles");
				}
			}
			
	}

}
