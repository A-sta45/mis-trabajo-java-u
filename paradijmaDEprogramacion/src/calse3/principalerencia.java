package calse3;

public class principalerencia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		claseA objteoA = new claseA("jorge");
		claseB objetoB = new claseB("alberto", "contador");
		
		objteoA.mostrarNombre();	
		objetoB.mostrarCargo();
	}

}
