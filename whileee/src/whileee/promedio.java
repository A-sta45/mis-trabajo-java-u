package whileee;
import java.util.Scanner;
public class promedio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
Scanner entrada = new Scanner(System.in);
int n, s=0, p, q=0 ;
System.out.println("digite la cantidad de numeros "); 
n = entrada.nextInt();
while(s != n) {
	s++;
	System.out.println("digite el numero "); 
	p = entrada.nextInt();
	q = q + p;
}
System.out.println("el promedio es " +(float)q/n); 
	}

}
