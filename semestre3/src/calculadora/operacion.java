package calculadora;
import javax.swing.JOptionPane;
public class operacion {
   // atributos de la clase
	int n1, n2 , resultado;
	 public operacion(int n1, int n2) {
		 this.n1 = n1;
		 this.n2 = n2; 
	 }
	// metodo sumar
	 public void sumar() {
		 resultado = n1+ n2;
	 }
	 public void mostrarInformacion() {
		 JOptionPane.showMessageDialog(null, "EL RESULTADO ES: " +resultado );
	 }
}
