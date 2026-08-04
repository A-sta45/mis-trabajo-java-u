package whileee;

public class dados7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n= 0,m = 0 ,x=0;

while(n + m != 7) {
	n = (int)((Math.random()*6)+1);
	m = (int)((Math.random()*6)+1);	
	x++;
	System.out.println(n);
	System.out.println(m); 
}
System.out.println("la cantidad de intentos fueron  " +x); 
	}

}
