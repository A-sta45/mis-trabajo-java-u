package circular;

public class NodoCircular {

	NodoCircular siguiente;
	int dato;
	
	public NodoCircular(int _dato ) {
		dato = _dato;
		siguiente = this;
	}

}
