package arboles1;

public class NodoArbol {
	
		// definicion de atributos 
		int dato;
			NodoArbol hijoIzquierdo, hijoDerecho;
			String nombre;
		//metodo constructor 
			public NodoArbol(int dato, String nombre){
				this.dato = dato;
				this.nombre = null;
				this.hijoIzquierdo = null;
		}
		//metodo de informacion
			public String toString () {
				return nombre + " su dato es: "+ dato;
		}
		
}
