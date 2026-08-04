package trabajoscorte3;
import java.util.Scanner;
public class Tvectores4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    Scanner ent=new Scanner(System.in);
		int fil, col;
		boolean s1;
		System.out.print("Filas? ");
		fil=ent.nextInt();		
		System.out.print("Columnas? ");
		col=ent.nextInt();
		float m[][]=new float[fil][col];
		float v[]=new float[fil];
		llenar(m);
		mostrar(m);
		//Crear una funcion que diga si cada una de las filas suma 1
		s1=sumafilas1(m);
		System.out.println("Todas las filas su es 1? "+s1);
		//Crear una funcion que retorne un vector con la suma de sus columnas
		v=sumafilasv(m);
		System.out.println("Suma de cada fila:");
		mostrarvec(v);
	}
		
	
	private static void mostrarvec(float[] v) {
		for (int i=0;i<v.length;i++)
			System.out.print(v[i]+"\t");
		
	}
	private static float[] sumafilasv(float[][] m) {
		float suma;
		float v[]=new float [m.length];
		for (int f=0;f<m.length;f++) {
			suma=0;
			for (int c=0;c<m[f].length;c++) {
				suma+=m[f][c];
			}
			//System.out.println("Suma fila "+f+" = "+suma);
			v[f]=suma;
		}	
		return v;
	}
	private static boolean sumafilas1(float[][] m) {
		float suma;
		boolean suma1=true;
		for (int f=0;f<m.length;f++) {
			suma=0;
			for (int c=0;c<m[f].length;c++) {
				suma+=m[f][c];
			}
			if (suma!=1)
				return false;
		}	
		return true;
	}
	private static void mostrar(float[][] m) {
		for (int f=0;f<m.length;f++) {
			for (int c=0;c<m[f].length;c++) {
				System.out.print(m[f][c]+"\t");
			}
			System.out.println();
		}
	}
	private static void llenar(float[][] m) {
		for (int f=0;f<m.length;f++) {
			for (int c=0;c<m[f].length;c++) {
				m[f][c]=(float)Math.round(Math.random())/2;
			}
		}
	}
}