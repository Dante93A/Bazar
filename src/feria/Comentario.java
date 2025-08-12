// Archivo: Comentario.java
package feria;

import java.time.LocalDate;

public class Comentario {
    // Almacenamos el visitante completo para poder generar reportes más fácil
    private Visitante visitante; 
    private LocalDate fecha;
    private int calificacion; // de 1 a 5

    public Comentario(Visitante visitante, int calificacion) {
        this.visitante = visitante;
        this.fecha = LocalDate.now();
        // Aseguramos que la calificación esté en el rango correcto
        this.calificacion = Math.max(1, Math.min(5, calificacion));
    }

    // Getters
    public Visitante getVisitante() {
        return visitante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getCalificacion() {
        return calificacion;
    }

    @Override
    public String toString() {
        return "  - Comentario de: " + visitante.getNombre() + " | Calificación: " + calificacion + " estrellas | Fecha: " + fecha;
    }
}