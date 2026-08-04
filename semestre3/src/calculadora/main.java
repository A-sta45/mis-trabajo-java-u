package calculadora;
import javax.swing.JOptionPane;

import personas.personas;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int n1, n2;
		  n1 =  Integer.parseInt(JOptionPane.showInputDialog("ingresa el primer numero"));
		  n2 =  Integer.parseInt(JOptionPane.showInputDialog(" ingresa el segundo numero"));
		  
	
	 operacion operacion1 = new operacion(n1, n2);
     operacion1.sumar();
     operacion1.mostrarInformacion();
 }
}