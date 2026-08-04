package linkedlist;
import java.util.LinkedList;
public class MyLikekList {
	
	public class Main {
	    public static void main(String[] args) {
	        // Crear una LinkedList
	        LinkedList lista1 = new LinkedList();
	        int tamanio = 1, i = 0;

	        // 1. Agregar elementos
	        lista1.add("Elemento 1");         // Agrega al final
	        lista1.add(1, "Elemento 2");      // Agrega en la posición 1
	        lista1.addFirst("Elemento 0");    // Agrega al principio
	        lista1.addLast("Elemento 3");     // Agrega al final

	        System.out.println("Lista después de agregar elementos: " + lista1);

	        // 2. Obtener elementos
	        System.out.println("Primer elemento: " + lista1.getFirst());
	        System.out.println("Último elemento: " + lista1.getLast());
	        System.out.println("Elemento en la posición 1: " + lista1.get(1));

	        // 3. Modificar elementos
	        lista1.set(1, "Elemento Modificado");
	        System.out.println("Lista después de modificar el segundo elemento: " + lista1);

	        // 4. Eliminar elementos
	        lista1.remove();                // Elimina el primer elemento
	        lista1.remove(1);               // Elimina el elemento en la posición 1
	        lista1.removeFirst();           // Elimina el primer elemento (lo mismo que remove())
	        lista1.removeLast();            // Elimina el último elemento

	        System.out.println("Lista después de eliminar elementos: " + lista1);

	        // 5. Comprobar si contiene un elemento
	        lista1.add("Elemento 4");
	        lista1.add("Elemento 5");
	        System.out.println("¿Contiene 'Elemento 4'? " + lista1.contains("Elemento 4"));

	        // 6. Tamaño de la lista
	        System.out.println("Tamaño de la lista: " + lista1.size());

	        // 7. Convertir a un array
	        Object[] array = lista1.toArray();
	        System.out.println("Lista convertida en un array:");
	        for (Object element : array) {
	            System.out.println(element);
	        }

	        // 8. Limpiar la lista
	        lista1.clear();
	        System.out.println("Lista después de limpiarla: " + lista1);

	        // 9. Verificar si está vacía
	        System.out.println("¿Está vacía la lista? " + lista1.isEmpty());

	        // 10. Usar un iterador para recorrer la lista
	        lista1.add("Elemento 6");
	        lista1.add("Elemento 7");
	        System.out.println("Recorriendo la lista con un iterador:");
	        for (Object elemento : lista1) {
	            System.out.println(elemento);
	        }
	    }
	}
}