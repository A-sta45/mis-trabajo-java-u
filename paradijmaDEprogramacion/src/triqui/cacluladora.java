package triqui;

public class cacluladora {

		private static int ans;
		
		public cacluladora() {
			ans = 0;
		}
		
		//Método que permite calcular la suma de dos números enteros pasados por parámetro
		public int suma(int a, int b) {
			ans = a+b;
			return ans;
		}
		
		public int resta(int a, int b) {
			ans = a-b;
			return ans;
		} 	
		
		public void ac() {
			ans = 0;
		}
		
		public double multiplicacion(int a, int b) {
			ans = a*b;  
			return ans;
		}
	}
