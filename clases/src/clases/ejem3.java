package clases;
import java.util.Scanner;
public class ejem3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);
		char opcion;
		float p, q, r; 
		p=(float)Math.random()*10;
		q=(float)Math.random()*10;
		r=(float)Math.random()*10;
		System.out.println(p);
		System.out.println(q);
		System.out.println(r);
		System.out.println("menu");
		System.out.println("r. resta");
		System.out.println("s. suma");
		System.out.println("m. multiplicacion");
		System.out.println("d. divicion");
		System.out.println("opcion");
		opcion=entrada.next().charAt(0);
		System.out.println("operacion= " +opcion);
		switch(opcion){
			case 's':
		    System.out.println(p + q);
		    break;
			case 'r':
		    System.out.println(p - q);
		    break;
			case 'm' :
			System.out.println(p * q);
			break;
			case 'd':
			System.out.println(p/q);
			break;
			default:
			System.out.println("opcion incorrecta");
		}   
		
	}

}
