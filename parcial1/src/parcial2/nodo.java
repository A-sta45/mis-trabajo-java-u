package parcial2;

public class nodo {
		nodo siguiente, anterior;
    	String tarea;
public nodo ( nodo siguiente, nodo anterior, String tarea) {
	this.tarea = tarea;
	this.siguiente = siguiente;
	this.anterior = anterior;
}
public nodo ( String tarea) {
	this.tarea = tarea;
	siguiente = null;
	anterior = null;
	}

}
