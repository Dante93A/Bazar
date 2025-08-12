// Archivo: Visitante.java
package feria;

public class Visitante {
    private String nombre;
    private String identificacion; // Clave única
    private String correoElectronico;

    public Visitante(String nombre, String identificacion, String correoElectronico) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    // Setters para editar
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    @Override
    public String toString() {
        return "Visitante: " + nombre + " (ID: " + identificacion + ")";
    }
}