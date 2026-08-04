package forwork;
import java.util.Scanner; 
public class tablasdemulti {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int  m= 0, y , a= 0;
		System.out.println( "digita un numero entero positivo");
		y = entrada.nextInt();
		
		for (int i = 1; i <= y; i++) {
            if (y % i == 0 && y >= 0 ) 
			a++;	
		}
		if (a == 2) {
			System.out.println(y+ "es primo");
		}else {
			System.out.println(y+ "no es primo");
		}
	}

}
