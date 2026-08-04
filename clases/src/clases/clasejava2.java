package clases;
import java.util.Scanner;
public class clasejava2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int	 h , t   ;
		Scanner entrada = new Scanner(System.in);
		System.out.print( "escribe la cantidad de lansamientos");
		t = entrada.nextInt();
		h = caras(t);
		
		System.out.println("cantidad de caras es = "  +h+ " la scantidad de sellos es = " +(t - h) );
	 
	}
		private static int caras(int t){
        int n ;  
		int z = 0;	
		for (int x=1; x <= t; x++){
			n = (int)(Math.random()*2) ;
			if(n == 0 ) 
				z++ ;	
			}
		return z;	
		 }
	
		
	}

