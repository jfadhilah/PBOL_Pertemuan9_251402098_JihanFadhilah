package org.example;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GaleriHewan.aturLookAndFeelSistem();
            new GaleriHewan();
        });
    }
}
