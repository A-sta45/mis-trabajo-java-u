package whileee;
import java.util.Scanner; 
public class sum100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		int n = 0, s=0 , p=0;
		while (p <= 100) {
			s++;
			System.out.println("digite el numero "); 
			n = entrada.nextInt();
			p = p + n;
			System.out.println(p); 
		}
		System.out.println(s); 
	}

}
