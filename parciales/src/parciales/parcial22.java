package parciales;
import java.util.Scanner;
public class parcial22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner entrada = new Scanner(System.in);
	System.out.println("cantidad de terminos de la serie");
	int n = entrada.nextInt();
	System.out.println(" la cantidad de la serie es de " +suma(n));
	}
	
    private static int suma(int n) {
    int	j, s = 0, v = 3, z= 0, y =0, p = 0;
    for(int i = 0; i<= n; i++) {
    j = (int)(1/v);
    v = v + 2;
    z = (int)(1/ v);
    v = v + 2;
    p = (int)(1/ v);
    v = v + 2;
    s = j + z - p;
    y = y + s; 
    	
    } 
    	
    return y-1;	
    }
}
