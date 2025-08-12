package feria;

import javax.swing.*;
import java.awt.*;
import java.util.stream.Collectors;

public class FeriaGUI extends JFrame {

    private final FeriaEmpresarial feria;
    private final JTextArea areaReportes;

    public FeriaGUI() {
        this.feria = new FeriaEmpresarial();
        
        setTitle("Gestión de Feria Empresarial");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnRegistrarEmpresa = new JButton("Registrar Empresa");
        JButton btnAgregarStand = new JButton("Agregar Stand");
        JButton btnRegistrarVisitante = new JButton("Registrar Visitante");
        JButton btnAsignarStand = new JButton("Asignar Stand");
        JButton btnDejarComentario = new JButton("Dejar Comentario");
        
        panelBotones.add(btnRegistrarEmpresa);
        panelBotones.add(btnAgregarStand);
        panelBotones.add(btnRegistrarVisitante);
        panelBotones.add(btnAsignarStand);
        panelBotones.add(btnDejarComentario);
        
        // Se elimina el botón "Ver Reportes", ya que ahora es automático
        add(panelBotones, BorderLayout.NORTH);

        areaReportes = new JTextArea();
        areaReportes.setEditable(false);
        areaReportes.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(areaReportes), BorderLayout.CENTER);

        // --- Action Listeners actualizados ---
        btnRegistrarEmpresa.addActionListener(e -> registrarEmpresa());
        btnAgregarStand.addActionListener(e -> agregarStand());
        btnRegistrarVisitante.addActionListener(e -> registrarVisitante());
        btnAsignarStand.addActionListener(e -> asignarStand());
        btnDejarComentario.addActionListener(e -> dejarComentario());

        // Cargar datos y mostrar el reporte inicial
        cargarDatosDeEjemplo();
        actualizarReporte(); // Mostrar el reporte desde el inicio
    }

    // --- MÉTODOS DE ACCIÓN ---

    private void registrarEmpresa() {
        JTextField nombreField = new JTextField();
        JTextField sectorField = new JTextField();
        JTextField correoField = new JTextField();
        Object[] message = { "Nombre:", nombreField, "Sector:", sectorField, "Correo:", correoField };
        int option = JOptionPane.showConfirmDialog(this, message, "Registrar Nueva Empresa", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            feria.registrarEmpresa(nombreField.getText(), sectorField.getText(), correoField.getText());
            actualizarReporte(); // Actualiza el reporte
        }
    }
    
    private void agregarStand() {
        JTextField ubicacionField = new JTextField();
        JComboBox<String> tamanoBox = new JComboBox<>(new String[]{"Pequeño", "Mediano", "Grande"});
        Object[] message = { "Ubicación:", ubicacionField, "Tamaño:", tamanoBox };
        int option = JOptionPane.showConfirmDialog(this, message, "Agregar Nuevo Stand", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String ubicacion = ubicacionField.getText();
            if (ubicacion.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La ubicación no puede estar vacía.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            feria.agregarStand(ubicacion, (String) tamanoBox.getSelectedItem());
            actualizarReporte(); // Actualiza el reporte
        }
    }

    private void registrarVisitante() {
        JTextField nombreField = new JTextField();
        JTextField idField = new JTextField();
        JTextField correoField = new JTextField();
        Object[] message = { "Nombre:", nombreField, "Identificación:", idField, "Correo:", correoField };
        int option = JOptionPane.showConfirmDialog(this, message, "Registrar Nuevo Visitante", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            feria.registrarVisitante(nombreField.getText(), idField.getText(), correoField.getText());
            actualizarReporte(); // Actualiza el reporte
        }
    }

    private void asignarStand() {
        JTextField standField = new JTextField();
        JTextField empresaField = new JTextField();
        Object[] message = { "Número del Stand:", standField, "Nombre de la Empresa:", empresaField };
        int option = JOptionPane.showConfirmDialog(this, message, "Asignar Stand a Empresa", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int numeroStand = Integer.parseInt(standField.getText());
                feria.asignarStandAEmpresa(numeroStand, empresaField.getText());
                actualizarReporte(); // Actualiza el reporte
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El número del stand debe ser un valor numérico.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dejarComentario() {
        JTextField visitanteIdField = new JTextField();
        JTextField standIdField = new JTextField();
        JComboBox<Integer> calificacionBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        Object[] message = { "ID del Visitante:", visitanteIdField, "Número del Stand:", standIdField, "Calificación (1-5 estrellas):", calificacionBox };
        int option = JOptionPane.showConfirmDialog(this, message, "Dejar un Comentario/Calificación", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int numeroStand = Integer.parseInt(standIdField.getText());
                int calificacion = (Integer) calificacionBox.getSelectedItem();
                feria.registrarComentario(visitanteIdField.getText(), numeroStand, calificacion);
                actualizarReporte(); // Actualiza el reporte
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El número del stand debe ser un valor numérico.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // --- MÉTODO CENTRAL PARA ACTUALIZAR LA PANTALLA ---
    private void actualizarReporte() {
        String reportes = feria.generarReporteEmpresasYStands() +
                          feria.generarReporteVisitantesYVisitas() +
                          feria.generarReporteCalificacionesPromedio();
        areaReportes.setText(reportes);
        areaReportes.setCaretPosition(0); // Mueve el scroll al inicio del texto
    }

    private void cargarDatosDeEjemplo() {
        feria.agregarStand("Pabellón A", "Grande");   // Stand #1
        feria.agregarStand("Pabellón A", "Mediano");  // Stand #2
        feria.agregarStand("Pabellón B", "Pequeño");  // Stand #3
        
        feria.registrarEmpresa("Google", "Tecnología", "contact@google.com");
        feria.registrarEmpresa("Pfizer", "Salud", "info@pfizer.com");
        
        // Asignar dos stands a Google
        feria.asignarStandAEmpresa(1, "Google");
        feria.asignarStandAEmpresa(3, "Google");
        
        feria.registrarVisitante("Juan Perez", "12345", "juan.p@mail.com");
        feria.registrarVisitante("Ana Gomez", "67890", "ana.g@mail.com");
        
        feria.registrarComentario("12345", 1, 5);
        feria.registrarComentario("67890", 1, 4);
        feria.registrarComentario("12345", 3, 3);
    }
}