package nodoDoble;
import javax.swing.JOptionPane;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int opcion, elemento;
		
		ListaDoble listaDoble1 = new ListaDoble();
		do {
			opcion = Integer.parseInt(JOptionPane.showInputDialog("*** menu de opciones***\n"
					                                              +"1. agregar nodo al inicio\n" 
					                                              +"2. agregar nodo al final\n"
					                                              +"3.  elimanr incio \n "
					                                              +"4. eliminar final\n"
					                                              +"5. mostrar de inicio a fin \n"
					                                              +"6. mostrar de fin a inicio\n" 
					                                              +"7. salir "));
			switch(opcion) {
			    case 1:
			    	elemento = Integer.parseInt(JOptionPane.showInputDialog("POR FAVOR INGRESE UN VALOR"));
			    	listaDoble1.agregarInicio(elemento);
			    	break;
			    case 2:
			    	elemento = Integer.parseInt(JOptionPane.showInputDialog("POR FAVOR INGRESE UN VALOR"));
			    	listaDoble1.agregarFinal(elemento);
			    	break;
			    case 3:
			    	if (!listaDoble1.listaVacia()) {
			    	elemento = listaDoble1.eliminarInicio();
			    	JOptionPane.showMessageDialog(null,"EL ELEMENTO ELIMINADO es  " +elemento, "estamos eliminado", JOptionPane.INFORMATION_MESSAGE );
			    	}else {
			    		JOptionPane.showMessageDialog(null,"la lista esta vacia");
			    	}
			    	break;
			    case 4:
			    	if (!listaDoble1.listaVacia()) {
			    	elemento = listaDoble1.eliminarFin();
			    	JOptionPane.showMessageDialog(null,"EL ELEMENTO ELIMINADO es  " +elemento, "estamos eliminado", JOptionPane.INFORMATION_MESSAGE );
			    	}else {
			    		JOptionPane.showMessageDialog(null,"la lista esta vacia");
			    	}
			    	break;
			    case 5:
			    	 listaDoble1.mostarInicioFin();
			    	break;
			    case 6:
			    	listaDoble1.MostrarFinInicio();
			    	break;
			    case 7:
			    	JOptionPane.showInputDialog("vuelva pronto");
			    	break;
			    default:
			    	JOptionPane.showInputDialog("**OPCION INCORRECTA**");
			    	
			}
		} while(opcion!=7);
		
	}

}