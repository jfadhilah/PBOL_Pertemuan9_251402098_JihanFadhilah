// Menentukan package tempat class utama aplikasi berada.
package org.example;

// Mengimpor BorderLayout untuk mengatur layout utama JFrame.
import java.awt.BorderLayout;
// Mengimpor JFrame sebagai class dasar jendela aplikasi.
import javax.swing.JFrame;
// Mengimpor SwingUtilities untuk menjalankan antarmuka pada Event Dispatch Thread.
import javax.swing.SwingUtilities;
// Mengimpor UIManager untuk mengatur Look and Feel aplikasi.
import javax.swing.UIManager;

// Mendefinisikan class utama yang mewarisi kemampuan sebagai jendela dari JFrame.
public class Main extends JFrame {

    // Mendefinisikan constructor untuk mengatur tampilan dan perilaku jendela utama.
    public Main() {
        // Menetapkan judul yang ditampilkan pada bilah judul jendela.
        super("Galeri Hewan");
        // Menetapkan ukuran jendela menjadi lebar 750 dan tinggi 480 piksel.
        setSize(750, 480);
        // Menempatkan jendela tepat di tengah layar.
        setLocationRelativeTo(null);
        // Mengatur layout utama dengan jarak horizontal dan vertikal antarkomponen.
        setLayout(new BorderLayout(10, 10));
        // Membiarkan jendela tetap terbuka ketika tombol tutup ditekan pada tahap ini.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menampilkan jendela utama kepada pengguna.
        setVisible(true);
    }

    // Mendefinisikan titik awal agar aplikasi dapat dijalankan.
    public static void main(String[] args) {
        // Menjalankan pembuatan JFrame pada thread khusus antarmuka Swing.
        SwingUtilities.invokeLater(() -> {
            // Mengatur Look and Feel agar mengikuti tampilan bawaan sistem operasi.
            try {
                // Mengambil dan menerapkan Look and Feel bawaan sistem operasi.
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Menangani kegagalan pengaturan Look and Feel tanpa menghentikan aplikasi.
            } catch (Exception ignored) {
                // Membiarkan Look and Feel bawaan Swing digunakan jika sistem tidak mendukungnya.
            }
            // Membuat dan menampilkan jendela utama aplikasi.
            new Main();
        });
    }
}
