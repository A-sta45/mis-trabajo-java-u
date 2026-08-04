package whileee;
import java.util.Scanner;
public class jurandom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner entrada = new Scanner(System.in);
int n, r, t = 0 ;
 n = (int)((Math.random()*100)+1) ;
 System.out.println("digite el numero "); 
 r = entrada.nextInt();
 while (r != n) {
t++;
if (r < n) {
	System.out.println("el numero es mayo");
}else {
	System.out.println("el numero es menor");
}
	
}
System.out.println("adivinaste el numero es " +n+ " y la cantida de intentos fueron " +t); 
}
}
