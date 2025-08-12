// Archivo: Stand.java
package feria;

import java.util.ArrayList;
import java.util.List;

public class Stand {
    private int numeroUnico;
    private String ubicacion;
    private String tamano;
    private Empresa empresaAsignada;
    private List<Comentario> comentarios;

    public Stand(int numeroUnico, String ubicacion, String tamano) {
        this.numeroUnico = numeroUnico;
        this.ubicacion = ubicacion;
        this.tamano = tamano;
        this.empresaAsignada = null; // Inicialmente no está asignado
        this.comentarios = new ArrayList<>();
    }

    // Getters
    public int getNumeroUnico() {
        return numeroUnico;
    }
    
    public Empresa getEmpresaAsignada() {
        return empresaAsignada;
    }
    
    public List<Comentario> getComentarios() {
        return comentarios;
    }

    // Setters y lógica
    public void asignarEmpresa(Empresa empresa) {
        this.empresaAsignada = empresa;
    }
    
    public void liberarStand() {
        this.empresaAsignada = null;
    }

    public boolean isOcupado() {
        return this.empresaAsignada != null;
    }

    public void agregarComentario(Comentario comentario) {
        this.comentarios.add(comentario);
    }
    
    public double getCalificacionPromedio() {
        if (comentarios.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Comentario c : comentarios) {
            suma += c.getCalificacion();
        }
        return suma / comentarios.size();
    }

    @Override
    public String toString() {
        String estado = isOcupado() ? "Ocupado por: " + empresaAsignada.getNombre() : "Disponible";
        return "Stand #" + numeroUnico + " | Ubicación: " + ubicacion + " | Tamaño: " + tamano + " | Estado: " + estado;
    }
}