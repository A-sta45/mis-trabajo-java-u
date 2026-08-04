package linkedlist;
import javax.swing.JOptionPane;
import java.util.LinkedList;
public class hospital {

	    // Clase interna para representar a un Paciente
	    static class Paciente {
	        String nombre;
	        String prioridad; // Alta, Media, Baja

	        Paciente(String nombre, String prioridad) {
	            this.nombre = nombre;
	            this.prioridad = prioridad;
	        }

	        
	        public String toString() {
	            return "Nombre: " + nombre + " | Prioridad: " + prioridad;
	        }
	    }

	    public static void main(String[] args) {
	        int opcion;
	        LinkedList<Paciente> lista1 = new LinkedList<>();
	        
	        do {
	            opcion = Integer.parseInt(JOptionPane.showInputDialog("*** Menú de opciones ***\n"
	                    + "1. Agregar paciente\n" 
	                    + "2. Eliminar paciente atendido\n"
	                    + "3. Mostrar lista de pacientes\n" 
	                    + "4. Salir"));

	            switch (opcion) {
	                case 1:
	                    // Agregar paciente
	                    String nombre = JOptionPane.showInputDialog("Ingresa el nombre del paciente:");
	                    String prioridad = JOptionPane.showInputDialog("Ingresa la prioridad del paciente (alta, media, baja):").toLowerCase();
	                    
	                    // Validar la prioridad
	                    if (prioridad.equals("alta") || prioridad.equals("media") || prioridad.equals("baja")) {
	                        Paciente nuevoPaciente = new Paciente(nombre, prioridad);
	                        lista1.add(nuevoPaciente);
	                        JOptionPane.showMessageDialog(null, "Paciente agregado con éxito.");
	                    } else {
	                        JOptionPane.showMessageDialog(null, "Prioridad incorrecta. Intenta nuevamente.");
	                    }
	                    break;

	                case 2:
	                    // Eliminar paciente
	                    if (!lista1.isEmpty()) {
	                        String pacienteEliminar = JOptionPane.showInputDialog("Ingresa el nombre del paciente a eliminar:");
	                        boolean eliminado = false;

	                        for (int i = 0; i < lista1.size(); i++) {
	                            if (lista1.get(i).nombre.equalsIgnoreCase(pacienteEliminar)) {
	                                lista1.remove(i);
	                                eliminado = true;
	                                JOptionPane.showMessageDialog(null, "Paciente eliminado con éxito.");
	                                break;
	                            }
	                        }

	                        if (!eliminado) {
	                            JOptionPane.showMessageDialog(null, "Paciente no encontrado.");
	                        }
	                    } 
	                    break;

	                case 3:
	                    // Mostrar lista de pacientes
	                    if (!lista1.isEmpty()) {
	                        StringBuilder pacientes = new StringBuilder("Lista de pacientes:\n");
	                        for (Paciente paciente : lista1) {
	                            pacientes.append(paciente).append("\n");
	                        }
	                        JOptionPane.showMessageDialog(null, pacientes.toString());
	                    } else {
	                        JOptionPane.showMessageDialog(null, "No hay pacientes en la lista.");
	                    }
	                    break;

	                case 4:
	                    JOptionPane.showMessageDialog(null, "Vuelva pronto.");
	                    break;

	                default:
	                    JOptionPane.showMessageDialog(null, "Opción incorrecta.");
	            }
	        } while (opcion != 4);
	    }
	}
