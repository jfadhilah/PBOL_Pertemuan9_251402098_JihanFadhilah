// Menentukan package tempat class JFrame aplikasi berada.
package org.example;

// Mengimpor BorderLayout untuk mengatur layout utama JFrame.
import java.awt.BorderLayout;
// Mengimpor Color untuk menetapkan latar belakang putih panel galeri.
import java.awt.Color;
// Mengimpor Cursor untuk mengubah kursor tombol menjadi bentuk tangan.
import java.awt.Cursor;
// Mengimpor GridLayout untuk menyusun tiga kartu dalam satu baris.
import java.awt.GridLayout;
// Mengimpor WindowAdapter untuk menangani penutupan jendela.
import java.awt.event.WindowAdapter;
// Mengimpor WindowEvent untuk menerima informasi kejadian penutupan jendela.
import java.awt.event.WindowEvent;
// Mengimpor JFrame sebagai dasar class jendela aplikasi.
import javax.swing.JFrame;
// Mengimpor JButton untuk membuat tombol sapaan pada bagian bawah JFrame.
import javax.swing.JButton;
// Mengimpor JOptionPane untuk menampilkan dialog konfirmasi keluar.
import javax.swing.JOptionPane;
// Mengimpor JPanel untuk membuat panel tengah galeri.
import javax.swing.JPanel;
// Mengimpor UIManager untuk mengatur Look and Feel sistem operasi.
import javax.swing.UIManager;
// Mengimpor EmptyBorder untuk memberikan padding pada panel galeri.
import javax.swing.border.EmptyBorder;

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
        // Memasang menu galeri sebagai menu bar pada JFrame.
        setJMenuBar(new MenuGaleri(this));
        // Membuat panel tengah dengan satu baris dan tiga kolom kartu hewan.
        JPanel panelTengah = new JPanel(new GridLayout(1, 3, 10, 10));
        // Menetapkan warna putih sebagai latar belakang panel tengah.
        panelTengah.setBackground(Color.WHITE);
        // Memberikan padding pada sisi atas, kiri, bawah, dan kanan panel tengah.
        panelTengah.setBorder(new EmptyBorder(15, 15, 15, 15));
        // Membuat kartu Anjing menggunakan constructor KartuHewan.
        panelTengah.add(new KartuHewan("Anjing", "dog.jpg", "Guk Guk"));
        // Membuat kartu Kucing menggunakan constructor KartuHewan.
        panelTengah.add(new KartuHewan("Kucing", "cat.jpg", "Meow Meow"));
        // Membuat kartu Hamster menggunakan constructor KartuHewan.
        panelTengah.add(new KartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt"));
        // Menempatkan panel tengah pada area tengah JFrame.
        add(panelTengah, BorderLayout.CENTER);
        // Membuat tombol untuk menyapa pengguna dan seluruh hewan.
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Mengatur teks tombol agar tampil dengan jenis huruf tebal.
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(java.awt.Font.BOLD));
        // Menonaktifkan garis fokus bawaan agar tampilan awal tombol tetap bersih.
        tombolSapa.setFocusPainted(false);
        // Mengubah cursor tombol menjadi bentuk tangan saat diarahkan pointer.
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menambahkan aksi untuk menampilkan dialog sapaan ketika tombol diklik.
        tombolSapa.addActionListener(event ->
                // Menampilkan dialog berjudul Sapaan Terkirim dengan empat baris pesan.
                JOptionPane.showMessageDialog(this,
                        "Halo teman-teman kecil!\n"
                                + "Anjing: Guk Guk!\n"
                                + "Kucing: Meow Meow!\n"
                                + "Hamster: Ciittt Cittt!",
                        "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE));
        // Menempatkan tombol agar memenuhi area bagian bawah JFrame.
        add(tombolSapa, BorderLayout.SOUTH);
        // Menambahkan listener untuk menggunakan konfirmasi yang sama saat tombol X ditekan.
        addWindowListener(new WindowAdapter() {
            // Menangani kejadian ketika pengguna mencoba menutup jendela.
            @Override
            public void windowClosing(WindowEvent event) {
                // Memanggil konfirmasi keluar sebelum jendela ditutup.
                konfirmasiKeluar();
            }
        });
        // Membiarkan jendela tetap terbuka ketika tombol tutup ditekan pada tahap ini.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menampilkan jendela utama kepada pengguna.
        setVisible(true);
    }

    // Menampilkan konfirmasi sebelum aplikasi ditutup oleh pengguna.
    public void konfirmasiKeluar() {
        // Menyiapkan label tombol agar selalu menggunakan tulisan Ya dan Tidak.
        Object[] pilihanTombol = {"Ya", "Tidak"};
        // Menampilkan dialog konfirmasi dengan pilihan tombol kustom kepada pengguna.
        int pilihan = JOptionPane.showOptionDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihanTombol,
                pilihanTombol[1]);
        // Memeriksa apakah pengguna memilih tombol Ya dari pilihan kustom.
        if (pilihan == 0) {
            // Menutup seluruh aplikasi setelah pengguna mengonfirmasi.
            System.exit(0);
        }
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
