package arboles1;
import javax.swing.JOptionPane;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int dato, opcion;
			String nombre;
			ArbolBinario arbolNavideno = new ArbolBinario();
			do {
				opcion = Integer.parseInt (JOptionPane.showInputDialog("*** menu de opciones***\n"
	                    +"1. insertar\n" 
	                    +"2. inOrden\n"
	                    +"3. preOrden\n "
	                    +"4. tamanio\n"
	                    +"6. salir "));
	                    switch(opcion) {
	                    case 1:
	                    	dato = Integer.parseInt(JOptionPane.showInputDialog("ingrese el dato a guardar en el arbol"));
	                    	nombre = JOptionPane.showInputDialog("ingrese el dato a guardar en el arbol");
	                    	arbolNavideno.agregarNodo(dato, nombre);
	                    	break;
	                    case 2:
	                    	if(!arbolNavideno.estaVacio()) {
	                    		arbolNavideno.inOrden(arbolNavideno.raiz);
	                    	}else {
	                    		JOptionPane.showMessageDialog(null," no se puede mostrar albol por qu esta vacio");
	                    	}
	                    	
	                    	break;
						case 3:
							if(!arbolNavideno.estaVacio()) {
	                    		arbolNavideno.preOrden(arbolNavideno.raiz);
	                    	}else {
	                    		JOptionPane.showMessageDialog(null," no se puede mostrar albol por qu esta vacio");
	                    	}
							break;
						case 4:
							
							break;
						case 5:
							JOptionPane.showMessageDialog(null,"***VUELVA PRONTO***");
							break;
						default:
						 JOptionPane.showInputDialog("**OPCION INCORRECTA**");
						
						}
						} while(opcion!=5);
			}
				
		
	 }




