package personas;
import javax.swing.JOptionPane;
public class personas {
  String nombre;
  int edad, telefono;
  // constructor
  public personas(String nombre, int edad, int telefono) {
    this.nombre = nombre;
    this.edad = edad;
    this.telefono = telefono;
    		
  }
  public void mostrarDatos() {
	  
	  JOptionPane.showMessageDialog(null, "EL NOMBRE DE LA PERSONA ES: " +nombre );
	  JOptionPane.showMessageDialog(null, "la edad DE LA PERSONA ES: " + edad );
	  JOptionPane.showMessageDialog(null, "EL telefono DE LA PERSONA ES: " +telefono );
  }
  
}
