package circular;

import javax.swing.JOptionPane;



 public class ListaCircular {
	NodoCircular ultimo;// no es un tipo objeto  es un tipo nodocircular (abtstracto)
	
	//constructor
	public ListaCircular() {
		ultimo = null;
	}
	
	//metodo lista vacia
	public boolean estaVacial() {
		return ultimo == null; // es como si estuviera valida, como si hiciera un if 
	}
	// metodo para insertar nodos
	public ListaCircular insertar(int elemento) {
		NodoCircular nuevo = new NodoCircular(elemento);
		if(ultimo != null) {
			nuevo.siguiente = ultimo.siguiente;
			ultimo.siguiente = nuevo;
		}
		ultimo = nuevo;
		return this;
	} 
	//mostar lista circular
	public void MostrarLista() {
		NodoCircular auxiliar = ultimo.siguiente;
		String cadena =" ";
		do {
			cadena = cadena+ "[" + auxiliar.dato+"]-->";
			auxiliar = auxiliar.siguiente;
		}while(auxiliar != ultimo.siguiente);
		JOptionPane.showMessageDialog(null, cadena);
	}
	// eliminar nodo
	public void EliminarNodo(int elemento) {
		if(!estaVacial()) {
			NodoCircular anterior, temporal;
			   anterior = ultimo;
			   temporal = ultimo.siguiente;
			while (temporal != ultimo && temporal.dato != elemento) {
				anterior = anterior.siguiente;
				temporal = temporal.siguiente;
			}
			if (temporal != ultimo) {
				anterior.siguiente = temporal.siguiente;	
			}else if(temporal.dato == ultimo.dato) {
				anterior = temporal.siguiente;
				ultimo = ultimo.siguiente;
			}else if(temporal == ultimo) {
				ultimo = null;
			}
		}else {
			System.out.println("no se encontro dato");
		}
			
	}

}
