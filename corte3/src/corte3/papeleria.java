package corte3;
import java.util.Scanner;
public class papeleria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int fil,col;
		Scanner entrada = new Scanner(System.in);
		fil =4;
		col =5;
		int mat[][]= new int [fil][col];
		llenarmat (mat, fil,col);
		mostramat(mat);
		int productos[] = {1500,2000,5500,1000};
		sumarFIL(mat, productos);
		sumarCol(mat, productos);

	}
	private static void sumarCol(int[][] mat, int productos[]) {
		int sumaF=0;
		for (int c=0; c< mat.length; c++) {
			System.out.println("la ventas del dia  " +c +" son " +(colupnas(mat,c)*productos[c]));
			}
	}
		private static int colupnas(int[][] mat, int c) {
		    int sumaF = 0;
		    for (int f = 0; f < mat.length; f++) {
		        sumaF += mat[f][c];
		    }
		    return sumaF;
		}		

	private static void sumarFIL(int[][] mat,int productos[]) {
		int sumaF=0;
		for (int f=0; f< mat.length; f++) {
			System.out.println("la venta de producto es " +f + " = " + (filas(mat,f)*productos[f]));
			}
	}
	private static int filas(int[][] mat, int f) {
	    int sumaF = 0;
	    for (int c = 0; c < mat[0].length; c++) {
	        sumaF += mat[f][c];
	    }
	    return sumaF;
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