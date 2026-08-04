package linkedlist;
import javax.swing.*;
import java.util.ArrayList;
public class SuperMercado {
	    public static void main(String[] args) {
	        GestionInventario gestion = new GestionInventario();
	        int opcion;

	        do {
	            String menu = """
	                    Sistema de Gestión de Inventario
	                    1. Agregar producto
	                    2. Eliminar producto
	                    3. Mostrar lista de productos
	                    4. Salir
	                    Seleccione una opción:
	                    """;

	            // Mostrar el menú y solicitar una opción al usuario
	            String input = JOptionPane.showInputDialog(menu);
	            if (input == null) { // Si se cancela la operación
	                break;
	            }
	            opcion = Integer.parseInt(input);

	            switch (opcion) {
	                case 1 -> {
	                    // Solicitar datos del producto al usuario
	                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
	                    if (nombre == null || nombre.isEmpty()) {
	                        break;
	                    }
	                    String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad del producto:");
	                    int cantidad = Integer.parseInt(cantidadStr);

	                    String precioStr = JOptionPane.showInputDialog("Ingrese el precio del producto:");
	                    double precio = Double.parseDouble(precioStr);

	                    gestion.agregarProducto(nombre, cantidad, precio);
	                }
	                case 2 -> {
	                    // Solicitar el nombre del producto a eliminar
	                    String nombreEliminar = JOptionPane.showInputDialog("Ingrese el nombre del producto a eliminar:");
	                    if (nombreEliminar == null || nombreEliminar.isEmpty()) {
	                        break;
	                    }
	                    gestion.eliminarProducto(nombreEliminar);
	                }
	                case 3 -> gestion.mostrarProductos(); // Mostrar la lista de productos
	                case 4 -> JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
	                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
	            }
	        } while (opcion != 4);
	    }
	}

	// Clase para gestionar el inventario de productos
	class GestionInventario {
	    private ArrayList<Producto> productos;

	    public GestionInventario() {
	        productos = new ArrayList<>();
	    }

	    // Método para agregar un producto al inventario
	    public void agregarProducto(String nombre, int cantidad, double precio) {
	        Producto nuevoProducto = new Producto(nombre, cantidad, precio);
	        productos.add(nuevoProducto);
	        JOptionPane.showMessageDialog(null, "Producto agregado: " + nuevoProducto);
	    }

	    // Método para eliminar un producto del inventario
	    public void eliminarProducto(String nombre) {
	        boolean encontrado = false;
	        for (Producto producto : productos) {
	            if (producto.getNombre().equalsIgnoreCase(nombre)) {
	                productos.remove(producto);
	                JOptionPane.showMessageDialog(null, "Producto eliminado: " + producto);
	                encontrado = true;
	                break;
	            }
	        }
	        if (!encontrado) {
	            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
	        }
	    }

	    // Método para mostrar la lista de productos en el inventario
	    public void mostrarProductos() {
	        if (productos.isEmpty()) {
	            JOptionPane.showMessageDialog(null, "No hay productos en el inventario.");
	        } else {
	            StringBuilder lista = new StringBuilder("Lista de productos en el inventario:\n");
	            for (Producto producto : productos) {
	                lista.append(producto).append("\n");
	            }
	            JOptionPane.showMessageDialog(null, lista.toString());
	        }
	    }
	}

	// Clase para representar un producto
	class Producto {
	    private final String nombre;
	    private final int cantidad;
	    private final double precio;

	    public Producto(String nombre, int cantidad, double precio) {
	        this.nombre = nombre;
	        this.cantidad = cantidad;
	        this.precio = precio;
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    @Override
	    public String toString() {
	        return "Nombre: " + nombre + ", Cantidad: " + cantidad + ", Precio: $" + precio;
	    }
	}