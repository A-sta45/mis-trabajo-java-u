package listas;

public class lista {
       protected nodo inicio, fin;
       // constructor
       public lista() {
    	   inicio = null;
    		fin = null;	   
       }
       //METODO LISTA VACIA
       public boolean listaVacia() {
    	 if(inicio == null){
    		 return true; 
    	 }else {
    		 return false;
    	 }
       }
       // metodo para agregar al inicio
       public void agregarInicio(int elemento) {
    	   inicio = new nodo(elemento, inicio);
           if (fin == null) {
        	   fin = inicio;
           }
       }
       // metodo para insertar al final
       
       public void insertarFinal( int elemento) {
    	   if(!listaVacia()) {
    		   fin.siguiente = new nodo(elemento);
    		   fin = fin.siguiente;
    	   }else {
    		   inicio = fin =new nodo(elemento);
    	   } 
    	   
       }
       // eliminar al inicio
       public int EliminarInicio() {
    	   int elemento = inicio.dato;
    	   if (inicio == fin) {
    		   inicio = fin = null;
    	   }else {
    		   inicio= inicio.siguiente;
    	   }
    	   return elemento;
         }
    	// eliminar al final
    	public int EliminarFinal() {
    		int elemento = fin.dato ;
    		if (fin == inicio) {
    			fin = inicio = null;
    		}else {
    			nodo temporal = inicio;
    			while(temporal.siguiente != fin) {
    				temporal = temporal.siguiente;
    			}
    			fin = temporal;
    			fin.siguiente= null;
    		}
    		return elemento;
    	}   
       
       // mostrar la lista
       public void mostrarLista() {
    	   nodo recorrer = inicio;
    	   System.out.println("");
    	   System.out.println("la lista existente\n");
    	   while(recorrer != null) {
    		   System.out.print("["+ recorrer.dato+"]--");
    		   recorrer = recorrer.siguiente;
    	   }
       }
       
       // eliminar el elemneto especifico
       public void eliminarEspecifico(int elemento) {
    	   if (!listaVacia()) {
    		   if(inicio==fin && elemento== inicio.dato) {
    			   inicio = fin = null;
    		   }else if(elemento == inicio.dato) {
    			   inicio = inicio.siguiente;
    		   }else {
    			   nodo anterior, temporal;
    			   anterior = inicio;
    			   temporal = inicio.siguiente;
    			   while(temporal!= null && temporal.dato != elemento) {
    				   anterior = anterior.siguiente;
    				   temporal = temporal.siguiente;
    			   }
    			   
    			   if(temporal != null) {
    				   anterior.siguiente =temporal.siguiente;
    				   if(temporal == fin) {
    					   fin = anterior; 
    				   }
    			   }
    		   }
    	   }
       }

}
