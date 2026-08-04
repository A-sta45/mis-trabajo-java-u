package decorator;

public class Main {
 public static void main(String[] args) {
     Texto textoNormal = new TextoSimple();
     Texto textoNegrita = new Negrita(new TextoSimple());
     Texto textoCursiva = new Cursiva(new TextoSimple());
     Texto textoNegritaCursiva = new Cursiva(new Negrita(new TextoSimple()));

     System.out.println("Normal: " + textoNormal.mostrar());
     System.out.println("Negrita: " + textoNegrita.mostrar());
     System.out.println("Cursiva: " + textoCursiva.mostrar());
     System.out.println("Negrita y cursiva: " + textoNegritaCursiva.mostrar());
 }
}
