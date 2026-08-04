package tallercondicional;
import java.util.Scanner;
public class mayor_menor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int n1, n2 , n3;
		
		System.out.println( "escribe el primero numero");
		n1 = entrada.nextInt();
		System.out.println( "escribe el segundo numero");
		n2 = entrada.nextInt();
		System.out.println( "escribe el tercer numero");
		n3 = entrada.nextInt();
		
		if(n1 > n2 && n1> n3 ) {
			System.out.println(n1+ " es mayor que " +n2+ " y " + n3  );
		}
		else {
			if(n2 > n1 && n2> n3 ) {
				System.out.println( n2+ " es mayor que " +n1+ " y " + n3 );
			}
			else {
				
				if(n3 > n2 && n3> n1 ) {
					System.out.println( n3+ " es mayor que " +n2+ " y " + n1 );
				}
				else {
					System.out.println( "los numeros son iguales");
				}
			}
		}
		
		
	}

}
