package nodoDoble;

public class NodoDoble {
        	NodoDoble siguiente, anterior;
        	int dato;
	public NodoDoble (int dato, NodoDoble siguiente, NodoDoble anterior) {
	this.dato = dato;
	this.siguiente = siguiente;
	this.anterior = anterior;
	}
	public NodoDoble (int dato) {
		this.dato = dato;
		siguiente = null;
		anterior = null;
	}
}
