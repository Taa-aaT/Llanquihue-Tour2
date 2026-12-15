package ui;

import javax.swing.SwingUtilities;

public class MainVentana {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Ventana ventana = new Ventana();
            ventana.iniciar();
        });
    }
}