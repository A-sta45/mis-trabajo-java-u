package whileee;
import java.util.Scanner; 
public class sumaN {

public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner entrada = new Scanner(System.in); 
	int n, s =0, j= 0;
	System.out.println("digite el numero "); 
	n = entrada.nextInt();
	while(s != n ) {
		s++;
		j = j + s;
	}
	System.out.println("la suma de los numeros es " +j); 
	}

}
