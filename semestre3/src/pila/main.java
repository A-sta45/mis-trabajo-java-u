package pila;
import javax.swing.JOptionPane;
import java.util.Stack;
public class main {

	public static void main(String[] args) {
		//creacion de objeto
		Stack pila1 = new Stack();
		
		//insertar elemento de la pila
		pila1.push(4);
		pila1.push(22);
		pila1.push(666);
		pila1.push(5);
		
		//mostar tamanio
		JOptionPane.showMessageDialog(null," tamano de la pila es " +pila1.size());
		JOptionPane.showMessageDialog(null," el primer elemento de la pila: " +pila1.firstElement());
		JOptionPane.showMessageDialog(null," el ultimo elemnto ingresado en la pila " +pila1.lastElement());
		JOptionPane.showMessageDialog(null," el elemento eliminado de la pila es " +pila1.remove(0));
	}

}
