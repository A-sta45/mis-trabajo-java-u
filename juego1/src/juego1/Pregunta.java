package juego1;

public class Pregunta {
	
    private String enunciado;
    private String[] opciones;
    private int respuestaCorrecta;
    private String rutaImagen; // Para preguntas con imagen

    // Constructor para preguntas sin imagen
    public Pregunta(String enunciado, String[] opciones, int respuestaCorrecta) {
        this(enunciado, opciones, respuestaCorrecta, null);
    }

    // Constructor para preguntas con imagen
    public Pregunta(String enunciado, String[] opciones, int respuestaCorrecta, String rutaImagen) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
        this.rutaImagen = rutaImagen;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public boolean tieneImagen() {
        return rutaImagen != null;
    }
}