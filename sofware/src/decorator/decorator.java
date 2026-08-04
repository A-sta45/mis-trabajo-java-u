
package decorator;

interface Texto {
 String mostrar();
}

//Componente concreto
class TextoSimple implements Texto {
 public String mostrar() {
     return "Hola";
 }
}

//Decorador base
abstract class DecoradorTexto implements Texto {
 protected Texto texto;

 public DecoradorTexto(Texto texto) {
     this.texto = texto;
 }

 public String mostrar() {
     return texto.mostrar();
 }
}

//Decorador concreto: Negrita
class Negrita extends DecoradorTexto {
 public Negrita(Texto texto) {
     super(texto);
 }

 public String mostrar() {
     return "<b>" + texto.mostrar() + "</b>";
 }
}

//Decorador concreto: Cursiva
class Cursiva extends DecoradorTexto {
 public Cursiva(Texto texto) {
     super(texto);
 }

 public String mostrar() {
     return "<i>" + texto.mostrar() + "</i>";
 }
}
