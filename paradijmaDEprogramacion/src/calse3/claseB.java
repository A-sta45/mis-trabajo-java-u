package calse3;

public class claseB extends claseA{
	private String cargo;
	
	public claseB(String nombre, String cargo) {
			super(nombre);
			this.cargo = cargo;
		// TODO Auto-generated constructor stub
	}




	
	public void mostrarCargo() {
	super.mostrarNombre();
	super.mostrarNombre();
	System.out.println("mi cargo es " + this.cargo);
	}
}
