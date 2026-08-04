package circular;
import javax.swing.JOptionPane;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		       ListaCircular lista = new ListaCircular();

		       boolean salir = false;

		       do {
		           String opcion = JOptionPane.showInputDialog(null, 
		                   "Menú\n" +
		                   "1. Insertar nodo\n" +
		                   "2. Eliminar nodo\n" +
		                   "3. Mostrar lista\n" +
		                   "4. Salir",
		                   "Lista Circular", JOptionPane.QUESTION_MESSAGE);

		           try {
		               int opcionEntera = Integer.parseInt(opcion);

		               switch (opcionEntera) {
		                   case 1:
		                       int elemento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato a insertar:"));
		                       lista.insertar(elemento);
		                       break;
		                   case 2:
		                       elemento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato a eliminar:"));
		                       lista.EliminarNodo(elemento);
		                       break;
		                   case 3:
		                       lista.MostrarLista();
		                       break;
		                   case 4:
		                       salir = true;
		                       break;
		                   default:
		                       JOptionPane.showMessageDialog(null, "Opción inválida.");
		               }
		           } catch (NumberFormatException e) {
		               JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido.");
		           }
		       } while (!salir);
		   }
		}
