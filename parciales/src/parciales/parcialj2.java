package parciales;
import java.util.Scanner;
public class parcialj2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
int a, b , x , y, t =0  ;
Scanner entrada = new Scanner(System.in);
System.out.print( "escriba las cordenadas de la esquina superior (a,b)");
System.out.print( "escribe a");
a = entrada.nextInt();
System.out.print( "escribe b");
b = entrada.nextInt();
System.out.print( "ecriba las codenadas del punto (x,y)");
System.out.print( "\nescribe x");
x = entrada.nextInt();
System.out.print( "escribe y");
y = entrada.nextInt(); 
if (x > 0 && x <=b/2   ) { 
t = 1; 	
System.out.println("ir hacia la izquierda");
}else { 
System.out.println("ir hacia la derecha");	
t = 2;
}

if (y > 0 && y <=a/2 && x > y ) {
t = 3;	
System.out.println("ir hacia abajo");
}else{
System.out.println("ir hacia arriba");
t = 4;
}




 }
}


