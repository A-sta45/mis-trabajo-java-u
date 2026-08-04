package corte3;

public class recursividad {

	public static void main(String[] args) {
	
		// TODO Auto-generated method stub
		int i=1;
saludo(i);
	}

	private static void saludo(int i) {
		// TODO Auto-generated method stub
		System.out.println("bienevenido recursividad");
		if(i<9) {
			i++;
			saludo(i);
		}
	}

}
