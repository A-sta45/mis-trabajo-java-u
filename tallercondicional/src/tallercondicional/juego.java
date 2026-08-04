package tallercondicional;
import java.util.Scanner;
public class juego {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		
		System.out.println( " hola soy maria voy a adivinar uno de los siguientes animales con unas preguntas ");
		System.out.println( "puercoespin, gato, aguila, ballena, tiburon leopardo, dragon de komodo, piton, salmon, equidna ");
		
		
		
		System.out.println( " la temperatura del animal es caliente o frio ");
		String temperatura = entrada.next();
		System.out.println( "  el animal da a luz ");
		String luz = entrada.next();
		System.out.println( "  el animal es cuadrupedo");
		String cuadrupedo = entrada.next();
		System.out.println( " el animal hiberna 1 ");
		String hiberna = entrada.next();
		System.out.println( " el animal es mamiferor 1 ");
		String mamifero = entrada.next();

		
		if (temperatura.contains("caliente") && luz.contains ("si") && cuadrupedo.contains ("si") &&  hiberna.contains ("si") && mamifero.contains ("si") ) {
			System.out.println( " el animal es un puecoespin ");
	     }
		else if (temperatura.contains ("caliente") && luz.contains ("si") && cuadrupedo.contains ("si") &&  hiberna.contains("no") && mamifero.contains ("si")) {
				System.out.println( " el animal es un gato ");
		}
		else if (temperatura.contains ("caliente") && luz.contains ("no") && cuadrupedo.contains ("no") &&  hiberna.contains ("no") && mamifero.contains ("no")) {
					System.out.println( " el animal un alguila ");
				}
		else if (temperatura.contains ("caliente") && luz.contains ("si") && cuadrupedo.contains ("no") &&  hiberna.contains ("no") && mamifero.contains ("si")) {
						System.out.println( " el animal es una ballena ");
					}
	    else if(temperatura.contains ("frio") && luz.contains ("si") && cuadrupedo.contains ("no") &&  hiberna.contains ("no") && mamifero.contains ("no")) {
							System.out.println( " el animal es un tiburon leopardo ");
						}
		else if(temperatura.contains ("frio") && luz.contains ("no") && cuadrupedo.contains ("si") &&  hiberna.contains ("no") && mamifero.contains ("no")) {
								System.out.println( " el animal es un dragon de komodo ");
							}
		else if(temperatura.contains ("frio") && luz.contains ("no") && cuadrupedo.contains ("no") &&  hiberna.contains ("si") && mamifero.contains ("no")) {
									System.out.println( " el animal es una piton ");
								}
		else if(temperatura.contains ("frio") && luz.contains ("no") && cuadrupedo.contains ("no") &&  hiberna.contains ("no") && mamifero.contains ("no")) {
										System.out.println( " el animal es un salmon ");
									}
		else if(temperatura.contains("caliente") && luz.contains ("no") && cuadrupedo.contains ("si") &&  hiberna.contains ("si") && mamifero == ("si")) {
											System.out.println( " el animal es equidna ");
		}
		else {
		System.out.println( " los datos que diste no conisiden con ninguno de los animales del sistema ");
				}
			}	
		} 

