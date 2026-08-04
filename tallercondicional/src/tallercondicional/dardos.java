package tallercondicional;
import java.util.Scanner;

public class dardos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		double x, y, h, x2, y2 ;
		
		System.out.println( "escribe la cordenada x");
		x = entrada.nextDouble();
		System.out.println( "escribe la cordenada y");
		y = entrada.nextDouble();
		
		//h2 = x2 + y2
		x2 = (x*x);
		y2 = (y*y);
		h = Math.sqrt(x2 + y2 );
		
		if(h <= 1.0 ) {
			System.out.println("tu puntaje es 15");
		}else if(h <= 2.0) {
			System.out.println("tu puntaje es 9");
		}else if (h <= 3.0) {
			System.out.println("tu puntaje es 5");
		}else if (h <= 4.0) {
			System.out.println("tu puntaje es 2");
		}else if (h <= 5.0) {
			System.out.println("tu puntaje es 1");
		}
		else {
			System.out.println("tu puntaje es nulo no le diste");
		}
		
		
		
		
	}

}
