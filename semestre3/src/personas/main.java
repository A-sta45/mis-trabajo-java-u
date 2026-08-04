package personas;
import javax.swing.JOptionPane;
public class main {
  public static void main(String[] args) {
	  
	  String nombre;
	  int edad, telefono;
	  // solicitar informacion
	  nombre = JOptionPane.showInputDialog("por favor ingrese nombre");
	  edad = Integer.parseInt(JOptionPane.showInputDialog("por favor ingrese la edad de la pesersona"));
	  telefono = Integer.parseInt(JOptionPane.showInputDialog("por favor ingrese el telefono de la pesersona"));
	  // creacion del objeto
	  personas persona1 = new personas(nombre, edad, telefono);
	  
	  // mostrar informacion
	  persona1.mostrarDatos();
  }
}
