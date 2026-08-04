package parcial2;

import javax.swing.JOptionPane;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int opcion;
		
		tareas tareas1 = new tareas();
		do {
			opcion = Integer.parseInt(JOptionPane.showInputDialog("*** menu de opciones***\n"
					                                              +"1. Agregar tarea de mayor prioridad\n" 
					                                              +"2. Agregar tarea de menor prioridad\n"
					                                              +"3. Eliminar tarea mayor prioritaria \n "
					                                              +"4. Eliminar tarea menor prioritaria \n"
					                                              +"5. Mostrar en orden ascendente y descendente \n"
					                                              +"6. Cantidad de tareas realizadas y pendientes\n" 
					                                              +"7. Tareas realizadas\n"
					                                              +"8. Salir "));
			switch(opcion) {
			    case 1:
			    	String tareai = JOptionPane.showInputDialog("Agregue tarea de mayor prioridad:");
			    	tareas1.agregarInicio(tareai);
			    	break;
			    case 2:
			    	String tareaf = JOptionPane.showInputDialog("Agregue tarea de menor prioridad:");
			    	tareas1.agregarFinal(tareaf);
			    	break;
			    case 3:
			    	if (!tareas1.listaVacia()) {
                    String tarea = tareas1.eliminarInicio();
			    	JOptionPane.showMessageDialog(null,"La tarea eliminada" +tarea, "estamos eliminado tarea", JOptionPane.INFORMATION_MESSAGE );
			    	}else {
			    		JOptionPane.showMessageDialog(null,"la lista esta vacia");
			    	}
			    	break;
			    case 4:
			    	if (!tareas1.listaVacia()) {
			    	String tarea = tareas1.eliminarFin();
			    	JOptionPane.showMessageDialog(null,"La tera eliminada es" +tarea, " estamos eliminado", JOptionPane.INFORMATION_MESSAGE );
			    	}else {
			    		JOptionPane.showMessageDialog(null,"La lista esta vacia");
			    	}
			    	break;
			    case 5:
			    	 tareas1.mostarInicioFin();
			    	 tareas1.MostrarFinInicio();
			    	break;
			    case 6:
			    	tareas1.mostrarEstadoTareas();
			    	break;
			    case 7:
			    	tareas1.mostrarTareasRealizadas();
			    	break;
			    case 8:
			    	JOptionPane.showInputDialog("vuelva pronto");
			    	break;
			    default:
			    	JOptionPane.showInputDialog("**OPCION INCORRECTA**");
			    	
			}
		} while(opcion!=8);
		
	}

}