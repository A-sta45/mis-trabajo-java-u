package corte3;
import java.util.Scanner;
public class matrices_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int fil,col;
		
		Scanner entrada = new Scanner(System.in);
		System.out.println("NUMERO DE FILAS");
		fil =entrada.nextInt();
		System.out.println("NUMERO DE COLUPNAS");
		col =entrada.nextInt();
		int mat[][]= new int [fil][col];
		llenarmat (mat, fil,col);
		mostramat(mat);
		sumamat(mat);
		System.out.println("la suma totaL " +sumamat(mat));
		numM(mat);
		System.out.println("el mayor es" +numM(mat));
		sumarFIL(mat);
		sumarcol(mat);
		
	}

	private static void sumarcol(int[][] mat) {
		
		int sumac=0;
		for (int c=0; c< mat.length; c++) {
			for(int f=0;f< mat[0].length;f++) {
			    sumac=sumac+mat[f][c];
			}
			System.out.println("la suma de la colupna" + + sumac);
			sumac = 0;
			}
		
	}

	private static void sumarFIL(int[][] mat) {
		int sumaF=0;
		for (int f=0; f< mat.length; f++) {
			for(int c=0;c< mat[0].length;c++) {
			    sumaF=sumaF+mat[f][c];
			}
			System.out.println("la suma de la fila" + + sumaF);
			sumaF = 0;
			}
	}

	private static int numM(int[][] mat) {
		// TODO Auto-generated method stub
		int t = 0;
		for (int f=0; f< mat.length; f++) {
			for(int c=0;c< mat[0].length;c++) {
			
				if(mat[f][c] > t ) 
				t = mat[f][c];
				
			}
			}
		return t;
	}

	private static int sumamat(int[][] mat) {
		// TODO Auto-generated method stub
		int suma=0;
		for (int f=0; f< mat.length; f++) {
			for(int c=0;c< mat[0].length;c++) {
			    suma=suma+mat[f][c];
			}
			}
		return suma;
		
	}

	private static void mostramat(int[][] mat) {
		// TODO Auto-generated method stub
		for (int f=0; f< mat.length; f++) {
			for(int c=0;c< mat[0].length;c++) {
			System.out.print(mat[f][c]+ "\t");
			}
			System.out.println();
			}
	}

	private static void llenarmat(int[][] mat, int i, int j) {
		// TODO Auto-generated method stub
	for (int f=0; f<i; f++) {
		for(int c=0;c<j;c++) {
			mat[f][c]=(int)(Math.random()*10);
		}
	}	
	}

}
