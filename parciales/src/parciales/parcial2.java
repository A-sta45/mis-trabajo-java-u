package parciales;
import java.util.Scanner;
public class parcial2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	int  s = 0 ;
	float m,n, u,o, y, x, z;
	Scanner entrada = new Scanner(System.in);
	System.out.println("escriba la poblacion del pais A");
	System.out.println("recuerde que la poblacion tiene que ser menor a la B");
	x = entrada.nextFloat();
	System.out.println("escriba la poblacion del pais B");
	System.out.println("recuerde que la poblacion tiene que ser menor a la B");
	y = entrada.nextFloat();
	System.out.println("el porsentaje del crecimiento de la poblacón del pais A ");
	m = entrada.nextFloat();
	System.out.println("el porsentaje del crecimiento de la poblacón del pais B ");
	n = entrada.nextFloat();
	o = n % y ;
	System.out.println(o);
	u = m % x  ;
	System.out.println(u);
	 for( z = y ; z <= x; s++) {
		y =  y + o;
		x =  y + u;		
		z = y;
	}
	System.out.println("la cantidad de años es de " +s);
	}

}
