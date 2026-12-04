// Menentukan package tempat class JFrame aplikasi berada.
package org.example;

// Mengimpor BorderLayout untuk mengatur layout utama JFrame.
import java.awt.BorderLayout;
// Mengimpor JFrame sebagai dasar class jendela aplikasi.
import javax.swing.JFrame;
// Mengimpor UIManager untuk mengatur Look and Feel sistem operasi.
import javax.swing.UIManager;

// Mendefinisikan class jendela utama aplikasi yang mewarisi JFrame.
public class GaleriHewan extends JFrame {

    // Mendefinisikan constructor untuk mengatur seluruh konfigurasi dasar JFrame.
    public GaleriHewan() {
        // Menetapkan judul yang tampil pada bilah judul jendela.
        super("Galeri Hewan");
        // Menetapkan ukuran jendela dengan lebar 750 dan tinggi 480 piksel.
        setSize(750, 480);
        // Menempatkan jendela di tengah layar pengguna.
        setLocationRelativeTo(null);
        // Menetapkan BorderLayout sebagai layout utama jendela.
        setLayout(new BorderLayout(10, 10));
        // Membiarkan jendela tetap terbuka ketika tombol tutup ditekan pada tahap ini.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menampilkan jendela utama kepada pengguna.
        setVisible(true);
    }

    // Mengatur Look and Feel agar tampilan aplikasi mengikuti sistem operasi.
    public static void aturLookAndFeelSistem() {
        // Mencoba menerapkan Look and Feel bawaan sistem operasi.
        try {
            // Mengambil nama Look and Feel sistem lalu menerapkannya ke aplikasi.
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        // Menangani kegagalan pengaturan tanpa menghentikan aplikasi.
        } catch (Exception ignored) {
            // Membiarkan Look and Feel bawaan Swing digunakan sebagai fallback.
        }
    }
}
