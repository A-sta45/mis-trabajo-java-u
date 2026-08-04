package arboles1;

public class ArbolBinario {
	
	NodoArbol raiz;
	//definicion de atributos 
		public ArbolBinario() {
		raiz = null;
		}
		//metodo para insertar nodos en el arbol
			public void agregarNodo(int dato, String nombre) {
				NodoArbol navidenio = new NodoArbol (dato, nombre);
				if (raiz == null) {
					raiz = navidenio;
				}else{
					NodoArbol auxiliar = raiz;
					NodoArbol padre;//es padre si tiene hijos
					while(true) {
						padre = auxiliar;
						if(dato < auxiliar.dato) {
							auxiliar = auxiliar.hijoIzquierdo;
							if(auxiliar == null){
								padre.hijoIzquierdo = navidenio;
								return; //permite terminar un metodo de tipo vacio 
							}
						}else{
							auxiliar = auxiliar.hijoDerecho;
							if(auxiliar == null) {
								padre.hijoDerecho = navidenio;
								return;
							}
						}
					}
				}
			}
			// metodo arbol vacio
			public boolean estaVacio() {
				return raiz== null;
			}
			// metodo par arecorrer inOrden
			public void inOrden (NodoArbol raiz) {
				if(raiz != null) {
					inOrden(raiz.hijoIzquierdo);
					System.out.println(raiz.dato + ",");
					inOrden(raiz.hijoDerecho);
				}
			}
			// metodo para recorrer dato en pre orden
			public void preOrden (NodoArbol raiz) {
				if(raiz != null) {
					System.out.println(raiz.dato + ",");
					inOrden(raiz.hijoIzquierdo);
					inOrden(raiz.hijoDerecho);
				}
			}
		}