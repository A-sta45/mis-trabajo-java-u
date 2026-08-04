package clases;

import javax.swing.JOptionPane;

public class menu2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int r;
		float n1, n2, res;
		r = JOptionPane.showConfirmDialog(null, "seguro quieres salir");
		System.out.println(r);
		
		
		
		String sMenu, sN1, sN2;
		
		sMenu = "menu\n+ suma\n- Resta\n* multiplicacion\n/ divicion\nOpcion";
		JOptionPane.showInputDialog(null, sMenu);
		sN1=JOptionPane.showInputDialog("nummero 1");
		sN2=JOptionPane.showInputDialog("nummero 2");
		n1=Float.parseFloat(sN1);
		n2=Float.parseFloat(sN2);
		switch(sMenu){
		case "+":
			JOptionPane.showMessageDialog(null, n1+ n2);
	    break;
		case "-":
			JOptionPane.showMessageDialog(null, n1- n2);
	    break;
		case "*" :
			JOptionPane.showMessageDialog(null, n1* n2);
		break;
		case "/":
			JOptionPane.showMessageDialog(null, n1/ n2);
		break;
		default:
		System.out.println("opcion incorrecta");
	}   
		
	}

}
 