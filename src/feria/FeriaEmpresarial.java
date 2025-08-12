package feria;

import javax.swing.JOptionPane;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Clase principal que gestiona toda la lógica de la feria empresarial.
 */
public class FeriaEmpresarial {
    private final Map<String, Empresa> empresas;
    private final Map<Integer, Stand> stands;
    private final Map<String, Visitante> visitantes;

    private static final int MAX_STANDS = 15;
    private int proximoNumeroStand = 1;

    public FeriaEmpresarial() {
        this.empresas = new HashMap<>();
        this.stands = new HashMap<>();
        this.visitantes = new HashMap<>();
    }

    // --- MÉTODOS DE GESTIÓN ---

    public void agregarStand(String ubicacion, String tamano) {
        if (stands.size() >= MAX_STANDS) {
            String mensaje = "No se pueden agregar más stands. Límite de " + MAX_STANDS + " alcanzado.";
            System.out.println("❌ Error: " + mensaje);
            JOptionPane.showMessageDialog(null, mensaje, "Límite Alcanzado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int numeroNuevo = proximoNumeroStand;
        stands.put(numeroNuevo, new Stand(numeroNuevo, ubicacion, tamano));
        System.out.println("✅ Stand #" + numeroNuevo + " agregado con éxito.");
        proximoNumeroStand++;
    }

    // --- INICIO DEL CAMBIO IMPORTANTE ---
    /**
     * Genera un reporte de todas las empresas y la lista completa de sus stands asignados.
     * @return Un String con el reporte formateado.
     */
    public String generarReporteEmpresasYStands() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- REPORTE: EMPRESAS Y STANDS ASIGNADOS ---\n");
        if (empresas.isEmpty()) {
            sb.append("No hay empresas registradas.\n");
            return sb.toString();
        }
        empresas.values().forEach(empresa -> {
            // Se usa .collect() para obtener TODOS los stands, no solo el primero.
            String standsAsignados = stands.values().stream()
                .filter(stand -> stand.isOcupado() && stand.getEmpresaAsignada().equals(empresa))
                .map(stand -> "#" + stand.getNumeroUnico())
                .collect(Collectors.joining(", ")); // Une los números con ", "

            if (standsAsignados.isEmpty()) {
                standsAsignados = "Sin stands asignados";
            }
            sb.append("- ").append(empresa.getNombre()).append(" (").append(empresa.getSector()).append(") -> Stands: ").append(standsAsignados).append("\n");
        });
        return sb.toString();
    }
    // --- FIN DEL CAMBIO IMPORTANTE ---

    // El resto de los métodos de la clase permanecen igual.
    // (Se incluyen aquí para que tengas el archivo completo)
    public void registrarEmpresa(String nombre, String sector, String correo) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("❌ Error: El nombre de la empresa no puede estar vacío.");
            return;
        }
        if (!empresas.containsKey(nombre)) {
            empresas.put(nombre, new Empresa(nombre, sector, correo));
            System.out.println("✅ Empresa '" + nombre + "' registrada con éxito.");
        } else {
            System.out.println("❌ Error: Ya existe una empresa con el nombre '" + nombre + "'.");
        }
    }
    
    public void asignarStandAEmpresa(int numeroStand, String nombreEmpresa) {
        Stand stand = stands.get(numeroStand);
        Empresa empresa = empresas.get(nombreEmpresa);

        if (stand == null) {
            System.out.println("❌ Error: El stand #" + numeroStand + " no existe.");
            return;
        }
        if (empresa == null) {
            System.out.println("❌ Error: La empresa '" + nombreEmpresa + "' no existe.");
            return;
        }
        if (stand.isOcupado()) {
            System.out.println("❌ Error: El stand ya está ocupado por '" + stand.getEmpresaAsignada().getNombre() + "'.");
            return;
        }
        stand.asignarEmpresa(empresa);
        System.out.println("✅ Stand #" + numeroStand + " asignado a la empresa '" + nombreEmpresa + "'.");
    }

    public void registrarVisitante(String nombre, String id, String correo) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("❌ Error: La identificación del visitante no puede estar vacía.");
            return;
        }
        if (!visitantes.containsKey(id)) {
            visitantes.put(id, new Visitante(nombre, id, correo));
            System.out.println("✅ Visitante '" + nombre + "' registrado.");
        } else {
            System.out.println("❌ Error: Ya existe un visitante con la identificación '" + id + "'.");
        }
    }

    public void registrarComentario(String idVisitante, int numeroStand, int calificacion) {
        Visitante visitante = visitantes.get(idVisitante);
        Stand stand = stands.get(numeroStand);

        if (visitante == null) {
            System.out.println("❌ Error: El visitante con ID '" + idVisitante + "' no existe.");
            return;
        }
        if (stand == null) {
            System.out.println("❌ Error: El stand #" + numeroStand + " no existe.");
            return;
        }
        if (!stand.isOcupado()){
            System.out.println("❌ Error: No se puede comentar en un stand que está vacío.");
            return;
        }
        Comentario comentario = new Comentario(visitante, calificacion);
        stand.agregarComentario(comentario);
        System.out.println("✅ Comentario de '" + visitante.getNombre() + "' registrado en el stand #" + numeroStand);
    }
    
    public String generarReporteVisitantesYVisitas() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- REPORTE: VISITANTES Y STANDS VISITADOS ---\n");
        if (visitantes.isEmpty()) {
            sb.append("No hay visitantes registrados.\n");
            return sb.toString();
        }
        visitantes.values().forEach(visitante -> {
            String standsVisitados = stands.values().stream()
                .filter(stand -> stand.getComentarios().stream().anyMatch(c -> c.getVisitante().equals(visitante)))
                .map(stand -> "#" + stand.getNumeroUnico())
                .collect(Collectors.joining(", "));
            
            if (standsVisitados.isEmpty()) {
                standsVisitados = "No ha dejado comentarios.";
            }
            sb.append("- ").append(visitante.getNombre()).append(" (ID: ").append(visitante.getIdentificacion()).append(") | Stands comentados: ").append(standsVisitados).append("\n");
        });
        return sb.toString();
    }

    public String generarReporteCalificacionesPromedio() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- REPORTE: CALIFICACIÓN PROMEDIO POR STAND ---\n");
        
        long standsOcupados = stands.values().stream().filter(Stand::isOcupado).count();
        if (standsOcupados == 0) {
            sb.append("No hay stands ocupados para calificar.\n");
            return sb.toString();
        }
        stands.values().stream()
            .filter(Stand::isOcupado)
            .forEach(stand -> {
                sb.append(String.format("- Stand #%d (%s): Calificación Promedio: %.2f estrellas\n",
                    stand.getNumeroUnico(),
                    stand.getEmpresaAsignada().getNombre(),
                    stand.getCalificacionPromedio()));
            });
        return sb.toString();
    }
}