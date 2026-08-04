package clases;
import java.util.Scanner; 
public class arrelgos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner entrada = new Scanner(System.in);
	int s;
	float r = 0;
	System.out.println("cuantas notas? ");
	s = entrada.nextInt();
    float a[]= new float[s];
    for (int n = 0; n <s; n++   ) {
	System.out.println("digite la nota " +(n+1));
	a[n] = entrada.nextFloat();
	while(a[n] > 5 || a[n] <0) {
		System.out.println("digitaste una nota mayor a 5 o menor a 0");
		a[n] = entrada.nextFloat();
}
	r = r + a[n];	
    }
System.out.println("el promedio es de " + r/s );

	}

}
