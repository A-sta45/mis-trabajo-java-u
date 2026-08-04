package parcial2;
import javax.swing.JOptionPane;

public class tareas {
	private int contadorPendientes;
	private int contadorRealizadas;
	private String tareasRealizadas = "";
		
		private nodo inicio, fin;
		//constructor
		public tareas() {
			inicio  = fin = null;
			contadorPendientes = 0;
			contadorRealizadas = 0;
		}
		// metodos de lista
		// lista vacia
		public boolean listaVacia() {
			return inicio == null;
		}
		// metodo para agregar al final
		public void agregarFinal( String tarea) {
			if (!listaVacia()) {
                contadorPendientes++;
				fin = new nodo(null, fin, tarea);
				fin.anterior.siguiente = fin;
			}else {
				inicio= fin= new nodo(tarea);
				contadorPendientes++;
				}
		}
		// metodo apra agregar al inicio
		public void agregarInicio (String tarea) {
		if (!listaVacia()) {
			
			inicio = new nodo(inicio,null, tarea);
			inicio.siguiente.anterior = inicio;
			contadorPendientes++;
		}else {
			inicio= fin= new nodo(tarea);
			contadorPendientes++;
		     }
		}
		// metodo para mostar de inicio a fin
		public void mostarInicioFin() {
			if (!listaVacia()) {
				String lista = "<==>";
				nodo auxiliar=inicio;
				while(auxiliar != null) {
					lista = lista + "[" + auxiliar.tarea + "]<==>";
					auxiliar = auxiliar.siguiente;
							
				}
		JOptionPane.showMessageDialog(null, lista, "MOSTRANDO LISTA",JOptionPane.INFORMATION_MESSAGE);
			}
		}
		//metodo para eliminar inicio
		public String eliminarInicio() {
			String elemento = inicio.tarea;
			if(inicio==fin) {
				inicio = fin= null;
			}else {
				inicio= inicio.siguiente;
				inicio.anterior = null;
				
			}
			contadorPendientes--;
			contadorRealizadas++;
			tareasRealizadas += "[" +elemento + "]";
			return elemento;
		}
		// metodo para mostrar de fin a inicio
		public void MostrarFinInicio() {
			if (!listaVacia()) {
				String lista = "<==>";
				nodo auxiliar=fin;
				while(auxiliar != null) {
					lista = lista + "[" + auxiliar.tarea + "]<==>";
					auxiliar = auxiliar.anterior;
						
			}
				JOptionPane.showMessageDialog(null, lista, "MOSTRANDO LISTA",JOptionPane.INFORMATION_MESSAGE);
			}
		}
		// metodo para eliminar al final
		public String eliminarFin() {
			String elemento = fin.tarea;
			if(inicio==fin) {
				fin = inicio= null;
			}else {
				fin= fin.anterior;
				fin.siguiente = null;
				
			}
			contadorPendientes--;
			contadorRealizadas++;
			tareasRealizadas += "[" +elemento + "]";
			return elemento;
		}
		// Método para mostrar el estado de las tareas
		public void mostrarEstadoTareas() {
			String estado = "Tareas pendientes: " + contadorPendientes + "\n" +
			                "Tareas realizadas: " + contadorRealizadas;
			JOptionPane.showMessageDialog(null, estado, "ESTADO DE TAREAS", JOptionPane.INFORMATION_MESSAGE);
		}

		// Método para mostrar las tareas realizadas
		public void mostrarTareasRealizadas() {
			if (!tareasRealizadas.isEmpty()) {
				JOptionPane.showMessageDialog(null, tareasRealizadas, "TAREAS REALIZADAS", JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(null, "No hay tareas realizadas.", "TAREAS REALIZADAS", JOptionPane.INFORMATION_MESSAGE);
			}
		}
	} 