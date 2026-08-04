package nodoDoble;
import javax.swing.JOptionPane;
public class ListaDoble {
	
	//definicion de variables
	private NodoDoble inicio, fin;
	//constructor
	public ListaDoble() {
		inicio  = fin = null;
	}
	// metodos de lista
	// lista vacia
	public boolean listaVacia() {
		return inicio == null;
	}
	// metodo para agregar al final
	public void agregarFinal(int dato) {
		if (!listaVacia()) {
			fin = new NodoDoble(dato,null, fin);
			fin.anterior.siguiente = fin;
		}else {
			inicio= fin= new NodoDoble(dato);
			}
	}
	// metodo apra agregar al inicio
	public void agregarInicio (int dato) {
	if (!listaVacia()) {
		inicio = new NodoDoble(dato,inicio,null);
		inicio.siguiente.anterior = inicio;
	}else {
		inicio= fin= new NodoDoble(dato);
	     }
	}
	// metodo para mostar de inicio a fin
	public void mostarInicioFin() {
		if (!listaVacia()) {
			String lista = "<==>";
			NodoDoble auxiliar=inicio;
			while(auxiliar != null) {
				lista = lista + "[" + auxiliar.dato + "]<==>";
				auxiliar = auxiliar.siguiente;
						
			}
	JOptionPane.showMessageDialog(null, lista, "MOSTRANDO LISTA",JOptionPane.INFORMATION_MESSAGE);
		}
	}
	//metodo para eliminar inicio
	public int eliminarInicio() {
		int elemento = inicio.dato;
		if(inicio==fin) {
			inicio = fin= null;
		}else {
			inicio= inicio.siguiente;
			inicio.anterior = null;
			
		}
		return elemento;
	}
	// metodo para mostrar de fin a inicio
	public void MostrarFinInicio() {
		if (!listaVacia()) {
			String lista = "<==>";
			NodoDoble auxiliar=fin;
			while(auxiliar != null) {
				lista = lista + "[" + auxiliar.dato + "]<==>";
				auxiliar = auxiliar.anterior;
					
		}
			JOptionPane.showMessageDialog(null, lista, "MOSTRANDO LISTA",JOptionPane.INFORMATION_MESSAGE);
		}
	}
	// metodo para eliminar al final
	public int eliminarFin() {
		int elemento = fin.dato;
		if(inicio==fin) {
			fin = inicio= null;
		}else {
			fin= fin.anterior;
			fin.siguiente = null;
			
		}
		return elemento;
	}
}