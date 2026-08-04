package parciales;
import java.util.Scanner;
public class parcial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int h1, m1, s1, m2, h2, s2;	
	Scanner entrada = new Scanner(System.in);
	System.out.print( "escribe las fechas en hora militar de forma hh:mm:ss");
	System.out.print( "\nescribe las horas ");
	h1 = entrada.nextInt();
	System.out.print( "escribe los minutos ");
	m1 = entrada.nextInt();
	System.out.print( "escribe los segundos ");
	s1 =entrada.nextInt(); 
	System.out.print( "escribe la segunda fechas en hora militar de forma hh:mm:ss");
	System.out.print( "\nescribe las horas ");
	h2 = entrada.nextInt();
	System.out.print( "escribe los minutos ");
	m2 = entrada.nextInt();
	System.out.print( "escribe los segundos ");
	s2 =entrada.nextInt();
	if (h1 > h2) {
	System.out.print("la hora menor es "+ h2+ ":" +m2+ ":" +s2);
	}else if (h1 == h2 && m1 > m2) {
	System.out.print("la hora menor es "+  h2+ ":" +m2+ ":" +s2);
	}else if (h1 == h2 && m1 == m2 && s1 > s2) {
	System.out.print("la hora menor es "+  h2+ ":" +m2+ ":" +s2);	
	}else {
	System.out.print("la hora menor es "+  h1+ ":" +m1+ ":" +s1);		
	}
	

	
	}

}
