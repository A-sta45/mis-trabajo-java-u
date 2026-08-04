package trabajoscorte3;
import java.util.Scanner;
public class matricesT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int fil,col;
		Scanner entrada = new Scanner(System.in);
		fil =5;
		col =5;
		int mat[][]= new int [fil][col];
		llenarmat (mat, fil,col);
		mostramat(mat);
		 // la diagonal principal
        int[] diagonalPrincipal = obtenerDiagonalPrincipal(mat);
        System.out.println("Diagonal Principal:");
        mostrarVector(diagonalPrincipal);

        // la diagonal secundaria 
        int[] diagonalSecundaria = obtenerDiagonalSecundaria(mat);
        System.out.println("Diagonal Secundaria:");
        mostrarVector(diagonalSecundaria);

        // la suma de cada una de las filas
        int[] sumaFilas = obtenerSumaFilas(mat);
        System.out.println("Suma de cada fila:");
        mostrarVector(sumaFilas);

        // la suma de cada una de sus columnas 
        int[] sumaColumnas = obtenerSumaColumnas(mat);
        System.out.println("Suma de cada columna:");
        mostrarVector(sumaColumnas);

        // la diagonal principal es solo 1
        boolean diagonalPrincipalTodosUno = verificarDiagonalPrincipalUno(mat);
        System.out.println("¿Diagonal Principal tiene todos unos? " + diagonalPrincipalTodosUno);

        // matriz de identidad
        boolean esIdentidad = verificarMatrizIdentidad(mat);
        System.out.println("¿Es una matriz identidad? " + esIdentidad);

}
	private static void mostrarVector(int[] vector) {
        for (int valor : vector) {
            System.out.print(valor + " ");
        }
        System.out.println();
    }
	private static int[] obtenerDiagonalPrincipal(int[][] mat) {
        int n = Math.min(mat.length, mat[0].length);
        int[] diagonal = new int[n];
        for (int i = 0; i < n; i++) {
            diagonal[i] = mat[i][i];
        }
        return diagonal;
    }
	private static int[] obtenerDiagonalSecundaria(int[][] mat) {
        int n = Math.min(mat.length, mat[0].length);
        int[] diagonal = new int[n];
        for (int i = 0; i < n; i++) {
            diagonal[i] = mat[i][n - 1 - i];
        }
        return diagonal;
    }
	private static int[] obtenerSumaFilas(int[][] mat) {
        int[] sumaFilas = new int[mat.length];
        for (int f = 0; f < mat.length; f++) {
            int suma = 0;
            for (int c = 0; c < mat[0].length; c++) {
                suma += mat[f][c];
            }
            sumaFilas[f] = suma;
        }
        return sumaFilas;
    }
    private static int[] obtenerSumaColumnas(int[][] mat) {
        int[] sumaColumnas = new int[mat[0].length];
        for (int c = 0; c < mat[0].length; c++) {
            int suma = 0;
            for (int f = 0; f < mat.length; f++) {
                suma += mat[f][c];
            }
            sumaColumnas[c] = suma;
        }
        return sumaColumnas;
    }

    private static boolean verificarDiagonalPrincipalUno(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            if (mat[i][i] != 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean verificarMatrizIdentidad(int[][] mat) {
        if (mat.length != mat[0].length) {
            return false;
        }
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if ((i == j && mat[i][j] != 1) || (i != j && mat[i][j] != 0)) {
                    return false;
                }
            }
        }
        return true;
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
			mat[f][c]=(int)(Math.random()*2);
		}
	}	
	

}
}