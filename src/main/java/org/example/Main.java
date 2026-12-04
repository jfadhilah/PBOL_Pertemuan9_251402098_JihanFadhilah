// Menentukan package tempat class launcher aplikasi berada.
package org.example;

// Mengimpor SwingUtilities untuk menjalankan aplikasi pada Event Dispatch Thread.
import javax.swing.SwingUtilities;

// Mendefinisikan class utama yang bertugas menjalankan aplikasi.
public class Main {

    // Mendefinisikan method utama sebagai titik awal eksekusi aplikasi.
    public static void main(String[] args) {
        // Menjalankan pembuatan jendela pada thread khusus antarmuka Swing.
        SwingUtilities.invokeLater(() -> {
            // Mengatur Look and Feel sistem sebelum jendela dibuat.
            GaleriHewan.aturLookAndFeelSistem();
            // Membuat dan menampilkan jendela utama aplikasi Galeri Hewan.
            new GaleriHewan();
        });
    }
}
