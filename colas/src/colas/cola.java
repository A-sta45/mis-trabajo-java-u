package colas;

import javax.swing.JOptionPane;

public class cola {
	NodoCola inicio, fin;
	int tamanio;
	public cola() {
		inicio = fin =null;
		tamanio = 0;	
	}
	
	public boolean estaVacia() {
		return inicio== null; 
	}
	
	public void insertarNodo(int dato) {
		NodoCola nuevo = new NodoCola(dato);
		if(estaVacia()) {
			inicio = nuevo;
		}else {
			fin.siguiente = nuevo;
		}
		fin = nuevo;
		tamanio++;
	}
	
	public int quitarNodo() {
		int auxiliar = inicio.dato;
		inicio = inicio.siguiente;
		tamanio--;
		return auxiliar;
	}
	public int inicioCola() {
		return inicio.dato;
	}
	public int tamaniioCola(){
		return tamanio;
	}
	// mostar cola
	public void mostarcoala() {
		if (!estaVacia()) {
			String Cola = "<==>";
			NodoCola auxiliar=inicio;
			while(auxiliar != null) {
				Cola = Cola + "[" + auxiliar.dato + "]<==>";
				auxiliar = auxiliar.siguiente;
						
			}
	JOptionPane.showMessageDialog(null, Cola, "MOSTRANDO LISTA",JOptionPane.INFORMATION_MESSAGE);
		}
	}
 	   
      
	}

