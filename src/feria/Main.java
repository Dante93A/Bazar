// Archivo: Main.java
package feria;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Asegura que la GUI se ejecute en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            new FeriaGUI().setVisible(true);
        });
    }
}