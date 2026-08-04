package Rokola;

import java.util.LinkedList;
import java.util.Queue;
import javax.swing.JOptionPane;

class Cancion {
    private String nombre;
    private int duracion; // en segundos

    public Cancion(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracion() {
        return duracion;
    }
}

public class rokola {
    private Queue<Cancion> colaCanciones;

    public rokola() {
        this.colaCanciones = new LinkedList<>();
    }

    public void agregarCancion(String nombre, int duracion) {
        Cancion cancion = new Cancion(nombre, duracion);
        colaCanciones.add(cancion);
        JOptionPane.showMessageDialog(null, "Canción agregada: " + nombre);
    }

    public void verCanciones() {
        if (colaCanciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La cola de canciones está vacía.");
        } else {
            StringBuilder canciones = new StringBuilder("Canciones en la cola:\n");
            for (Cancion cancion : colaCanciones) {
                canciones.append("- ").append(cancion.getNombre())
                         .append(" (").append(cancion.getDuracion()).append(" segundos)\n");
            }
            JOptionPane.showMessageDialog(null, canciones.toString());
        }
    }

    public void verTotalCanciones() {
        JOptionPane.showMessageDialog(null, "Total de canciones en la cola: " + colaCanciones.size());
    }

    public void verPrimeraYUltimaCancion() {
        if (colaCanciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La cola de canciones está vacía.");
        } else {
            Cancion primera = colaCanciones.peek();
            Cancion ultima = null;
            for (Cancion cancion : colaCanciones) {
                ultima = cancion;
            }
            JOptionPane.showMessageDialog(null, "Primera canción: " + primera.getNombre() + 
                                                "\nÚltima canción: " + (ultima != null ? ultima.getNombre() : "Ninguna"));
        }
    }

    public void reproducirCancion() {
        if (colaCanciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay canciones para reproducir.");
        } else {
            Cancion cancionActual = colaCanciones.poll();
            JOptionPane.showMessageDialog(null, "Reproduciendo canción: " + cancionActual.getNombre());
            try {
                Thread.sleep(cancionActual.getDuracion() * 1000);
            } catch (InterruptedException e) {
                JOptionPane.showMessageDialog(null, "La reproducción fue interrumpida.");
            }
            JOptionPane.showMessageDialog(null, "Reproducción terminada.\nCanciones restantes en la cola: " + colaCanciones.size());
        }
    }
}
