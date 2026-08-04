package listas;

public class nodo {
   int dato;
   public nodo siguiente;
   
   //constructor inserta al final
   public nodo (int dato) {
	   this.dato = dato;
	   this.siguiente = null;
   }
   // sobre cargs es hacer dos o mas metodos con el mismo orden
   public nodo (int dato, nodo n) {
	   this.dato = dato;
	   this.siguiente = n;
			   
   }
}
