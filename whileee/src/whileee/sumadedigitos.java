package whileee;
import java.util.Scanner;
public class sumadedigitos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n, s=0, d=0;
		
		Scanner entrada = new Scanner(System.in);
		System.out.println("digite el numero "); 
		n = entrada.nextInt();
		while(n >0) {
			d = n % 10;
			s = s + d;
			n = n / 10;
			
		}
		System.out.println("la suma de los digitos es " +s);
	}

}
