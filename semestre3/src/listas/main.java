package listas;
import javax.swing.JOptionPane;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		int opcion, elemento;
		
		lista lista1 = new lista();
		do {
			opcion = Integer.parseInt(JOptionPane.showInputDialog("*** menu de opciones***\n"
					                                              +"1. agregar nodo al inicio\n" 
					                                              +"2. agregar nodo al final\n"
					                                              +"3.  elimanr incio \n "
					                                              +"4. eliminar un elemento especifico"
					                                              +"5. eliminar final \n"
					                                              +"6. mostar la lista\n" 
					                                              +"7. salir "));
			switch(opcion) {
			    case 1:
			    	elemento = Integer.parseInt(JOptionPane.showInputDialog("POR FAVOR INGRESE UN VALOR"));
			    	lista1.agregarInicio(elemento);
			    	break;
			    case 2:
			    	elemento = Integer.parseInt(JOptionPane.showInputDialog("POR FAVOR INGRESE UN VALOR"));
			    	lista1.insertarFinal(elemento);
			    	break;
			    case 3:
			    	JOptionPane.showMessageDialog(null,"EL ELEMENTO ELIMINADO ES " +lista1.EliminarInicio());
			    	break;
			    case 4:
			    	elemento = Integer.parseInt(JOptionPane.showInputDialog("POR FAVOR INGRESE UN VALOR"));
			    
			    	break;
			    case 5:
			    	JOptionPane.showMessageDialog(null,"EL ELEMENTO ELIMINADO ES " + lista1.EliminarFinal());
			    	break;
			    case 6:
			    	lista1.mostrarLista();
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
