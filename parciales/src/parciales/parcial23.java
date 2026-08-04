package parciales;
import java.util.Scanner;
public class parcial23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner entrada = new Scanner(System.in);
	System.out.println("cantidad de posiciones del vector");
	int n = entrada.nextInt();
	int a[] = new int[n];
	int i = 0;
	while (i < n) {
	a[i] = (int)(Math.random()*10);
	System.out.print(a[i]+"\t");
	i++;
	}
	System.out.println("\n valor que quieres remplazar");
	int n1 = entrada.nextInt();
	System.out.println("valor por el que vas a remplzar");
    int n2 = entrada.nextInt();
    buscar(a, n1, n2, n);
	}
    private static void buscar(int a[], int n1, int n2, int n) {
    	for (int i = 0; i<= n - 1; i++  ) {
		if( a[i] == n1 ) {
			a[i] = n2;
		}
		System.out.print(a[i]+"\t");
     }
    }
	
}
