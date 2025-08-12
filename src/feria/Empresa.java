// Archivo: Empresa.java
package feria;

public class Empresa {
    private String nombre;
    private String sector;
    private String correoElectronico;

    public Empresa(String nombre, String sector, String correoElectronico) {
        this.nombre = nombre;
        this.sector = sector;
        this.correoElectronico = correoElectronico;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getSector() {
        return sector;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    // Setters para poder editar la información
    public void setSector(String sector) {
        this.sector = sector;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    @Override
    public String toString() {
        return "Empresa: " + nombre + " (Sector: " + sector + ", Contacto: " + correoElectronico + ")";
    }
}