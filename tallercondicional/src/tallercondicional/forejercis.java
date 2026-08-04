package tallercondicional;

public class forejercis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 1, z = 0, h = 0   ;
		for (int x=1; x <= 10; x++){
			n = (int)(Math.random()*6)+1 ;
			System.out.print(n+ "\t");
			if (n == 6 ) {
				z = z +1;
              }
			
			
		}
		System.out.print("la veces que salio 6 fueron " +z  );
		
	}
	

}
