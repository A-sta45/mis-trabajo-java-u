package colas;
import javax.swing.JOptionPane;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int dato, opcion;
		cola cola1 = new cola();
		do {
			opcion = Integer.parseInt (JOptionPane.showInputDialog("*** menu de opciones***\n"
                    +"1. insertar\n" 
                    +"2. eliminar\n"
                    +"3. inicio\n "
                    +"4. tamanio\n"
                    +"5. mostrar \n"
                    +"6. salir "));
                    switch(opcion) {
                    case 1:
                    	dato = Integer.parseInt (JOptionPane.showInputDialog("ingrese el dato"));
                    	cola1.insertarNodo(dato);
                    	break;
                    case 2:
                    	JOptionPane.showMessageDialog(null,"EL ELEMENTO ELIMINADO es: " + cola1.quitarNodo() );
                    	break;
					case 3:
						JOptionPane.showMessageDialog(null,"EL ELEMENTO del inicoi de la cola: " + cola1.inicioCola() );
						break;
					case 4:
						JOptionPane.showMessageDialog(null,"Quedan:" + cola1.tamaniioCola()+ "elementos por antender en la cola"  );
						break;
					case 5:
						cola1.mostarcoala();
						break;
					case 6:
						JOptionPane.showMessageDialog(null,"Vuelva pronto", "saliendo de la cola", JOptionPane.INFORMATION_MESSAGE );
						break;
					default:
					JOptionPane.showInputDialog("**OPCION INCORRECTA**");
					
					}
					} while(opcion!=6);
		}
			
	
 }

