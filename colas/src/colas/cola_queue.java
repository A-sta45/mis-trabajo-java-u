package colas;
import javax.swing.JOptionPane;
import java.util.Queue;
import java.util.LinkedList;
public class cola_queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> cola1 = new LinkedList<Integer>();
		
		cola1.add(10);
		cola1.add(20);
		cola1.add(30);
		cola1.add(40);
		
		JOptionPane.showMessageDialog(null," tamano de la pila es " +cola1.size());
		JOptionPane.showMessageDialog(null," el elemento eliminado es " +cola1.remove());
		JOptionPane.showMessageDialog(null," esta vacia " +cola1.isEmpty());
		
		JOptionPane.showMessageDialog(null,"pola o miedo?" );
	}

}
