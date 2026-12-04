// Menentukan package tempat class kartu hewan berada.
package org.example;

// Mengimpor BorderLayout untuk menyusun komponen kartu secara rapi.
import java.awt.BorderLayout;
// Mengimpor Component untuk membaca komponen sumber kejadian mouse.
import java.awt.Component;
// Mengimpor Dimension untuk menentukan ukuran area gambar.
import java.awt.Dimension;
// Mengimpor Color untuk mengatur warna latar belakang dan batas kartu.
import java.awt.Color;
// Mengimpor Cursor untuk mengubah kursor menjadi bentuk tangan.
import java.awt.Cursor;
// Mengimpor Graphics2D untuk menggambar gambar pada kanvas dengan ukuran tertentu.
import java.awt.Graphics2D;
// Mengimpor Point untuk memeriksa posisi pointer dalam koordinat kartu.
import java.awt.Point;
// Mengimpor BufferedImage untuk membuat kanvas gambar berukuran 190 x 190 piksel.
import java.awt.image.BufferedImage;
// Mengimpor URL untuk menemukan gambar melalui classpath resources.
import java.net.URL;
// Mengimpor MouseAdapter untuk menangani interaksi mouse pada kartu.
import java.awt.event.MouseAdapter;
// Mengimpor MouseEvent untuk menerima informasi kejadian mouse.
import java.awt.event.MouseEvent;
// Mengimpor ImageIO untuk membaca gambar dari classpath resources.
import javax.imageio.ImageIO;
// Mengimpor BorderFactory untuk membuat batas dan padding kartu.
import javax.swing.BorderFactory;
// Mengimpor ImageIcon untuk menampilkan gambar hewan.
import javax.swing.ImageIcon;
// Mengimpor JLabel untuk menampilkan nama, gambar, dan suara hewan.
import javax.swing.JLabel;
// Mengimpor JPanel sebagai dasar komponen kartu hewan.
import javax.swing.JPanel;
// Mengimpor JOptionPane untuk menampilkan dialog sapaan hewan.
import javax.swing.JOptionPane;
// Mengimpor SwingUtilities untuk mengubah koordinat pointer ke koordinat kartu.
import javax.swing.SwingUtilities;
// Mengimpor Border untuk menyimpan tampilan border awal kartu.
import javax.swing.border.Border;
// Mengimpor EmptyBorder untuk memberikan padding pada isi kartu.
import javax.swing.border.EmptyBorder;

// Mendefinisikan class kartu hewan yang dapat digunakan sebagai komponen JPanel.
public class KartuHewan extends JPanel {

    // Mendefinisikan constructor untuk membuat kartu berdasarkan data hewan.
    public KartuHewan(String namaHewan, String namaFileGambar, String suaraHewan) {
        // Mengatur layout kartu menggunakan BorderLayout dengan jarak antarkomponen.
        super(new BorderLayout(5, 5));
        // Menetapkan warna putih sebagai latar belakang kartu.
        setBackground(Color.WHITE);
        // Menetapkan batas abu-abu dan padding agar tampilan kartu lebih rapi.
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                new EmptyBorder(8, 8, 8, 8)));
        // Membuat label untuk menampilkan nama hewan pada bagian atas kartu.
        JLabel labelNamaHewan = new JLabel(namaHewan, JLabel.CENTER);
        // Menambahkan label nama hewan ke bagian atas kartu.
        add(labelNamaHewan, BorderLayout.NORTH);
        // Membuat label kosong sebagai tempat menampilkan gambar hewan.
        JLabel labelGambar = new JLabel("", JLabel.CENTER);
        // Menetapkan ukuran area gambar agar setiap kartu memiliki ukuran konsisten.
        labelGambar.setPreferredSize(new Dimension(190, 190));
        // Mencari file gambar hewan melalui classpath resources.
        URL lokasiGambar = KartuHewan.class.getResource("/" + namaFileGambar);
        // Memeriksa apakah file gambar berhasil ditemukan.
        if (lokasiGambar != null) {
            // Mencoba membaca gambar asli dari lokasi classpath yang ditemukan.
            try {
                // Memuat data gambar menggunakan ImageIO agar ukurannya dapat diolah.
                BufferedImage gambarAsli = ImageIO.read(lokasiGambar);
                // Memastikan hasil pembacaan gambar tidak bernilai null.
                if (gambarAsli == null) {
                    // Menghasilkan error terkontrol agar diproses sebagai gambar tidak tersedia.
                    throw new IllegalArgumentException("Gambar tidak dapat dibaca");
                }
                // Membuat kanvas putih berukuran tepat 190 x 190 piksel.
                BufferedImage kanvasGambar = new BufferedImage(190, 190, BufferedImage.TYPE_INT_RGB);
                // Membuat objek grafis untuk menggambar pada kanvas.
                Graphics2D graphics = kanvasGambar.createGraphics();
                // Menetapkan warna putih pada area kosong di sekitar gambar.
                graphics.setColor(Color.WHITE);
                // Mengisi seluruh kanvas dengan warna putih.
                graphics.fillRect(0, 0, 190, 190);
                // Menghitung skala terkecil agar gambar tetap proporsional dan tidak terpotong.
                double skala = Math.min(190.0 / gambarAsli.getWidth(), 190.0 / gambarAsli.getHeight());
                // Menghitung lebar gambar setelah disesuaikan dengan skala proporsional.
                int lebarBaru = (int) Math.round(gambarAsli.getWidth() * skala);
                // Menghitung tinggi gambar setelah disesuaikan dengan skala proporsional.
                int tinggiBaru = (int) Math.round(gambarAsli.getHeight() * skala);
                // Menghitung posisi horizontal agar gambar berada di tengah kanvas.
                int posisiX = (190 - lebarBaru) / 2;
                // Menghitung posisi vertikal agar gambar berada di tengah kanvas.
                int posisiY = (190 - tinggiBaru) / 2;
                // Menggambar gambar asli dengan ukuran baru tanpa memotong bagian gambar.
                graphics.drawImage(gambarAsli, posisiX, posisiY, lebarBaru, tinggiBaru, null);
                // Membebaskan resource grafis setelah proses menggambar selesai.
                graphics.dispose();
                // Menampilkan kanvas hasil scaling pada label gambar.
                labelGambar.setIcon(new ImageIcon(kanvasGambar));
            // Menangani kegagalan pembacaan gambar tanpa menghentikan aplikasi.
            } catch (Exception ignored) {
                // Menampilkan nama file yang gagal dibaca pada label gambar.
                labelGambar.setText("[" + namaFileGambar + " tidak ditemukan]");
                // Menetapkan latar abu-abu untuk area gambar yang gagal dimuat.
                labelGambar.setBackground(Color.LIGHT_GRAY);
                // Mengaktifkan latar belakang label agar warna abu-abu terlihat.
                labelGambar.setOpaque(true);
            }
        // Menangani kondisi ketika file gambar tidak ditemukan.
        } else {
            // Menampilkan nama file yang tidak ditemukan agar pengguna mendapat informasi.
            labelGambar.setText("[" + namaFileGambar + " tidak ditemukan]");
            // Memberikan latar abu-abu pada area gambar yang tidak tersedia.
            labelGambar.setBackground(Color.LIGHT_GRAY);
            // Mengaktifkan latar belakang label agar warna abu-abu terlihat.
            labelGambar.setOpaque(true);
        }
        // Menambahkan label gambar ke bagian tengah kartu.
        add(labelGambar, BorderLayout.CENTER);
        // Membuat label untuk menampilkan suara hewan pada bagian bawah kartu.
        JLabel labelSuaraHewan = new JLabel(suaraHewan, JLabel.CENTER);
        // Menetapkan teks suara agar tampil dengan jenis huruf tebal.
        labelSuaraHewan.setFont(labelSuaraHewan.getFont().deriveFont(java.awt.Font.BOLD));
        // Menambahkan label suara hewan ke bagian bawah kartu.
        add(labelSuaraHewan, BorderLayout.SOUTH);
        // Menyimpan border awal kartu agar dapat dikembalikan setelah mouse keluar.
        Border borderAwal = getBorder();
        // Menyimpan warna awal teks suara agar dapat dikembalikan setelah mouse keluar.
        Color warnaSuaraAwal = labelSuaraHewan.getForeground();
        // Menentukan sapaan unik berdasarkan nama hewan pada kartu.
        String sapaan;
        // Memilih sapaan khusus untuk Anjing.
        if (namaHewan.equals("Anjing")) {
            // Menetapkan sapaan unik untuk Anjing.
            sapaan = "Guk guk! Senang bertemu denganmu!";
        // Memilih sapaan khusus untuk Kucing jika nama hewan bukan Anjing.
        } else if (namaHewan.equals("Kucing")) {
            // Menetapkan sapaan unik untuk Kucing.
            sapaan = "Meow! Apa kabar?";
        // Menggunakan sapaan Hamster untuk nama hewan lainnya.
        } else {
            // Menetapkan sapaan unik untuk Hamster.
            sapaan = "Cit cit! Halo teman!";
        }
        // Membuat listener untuk mengatur efek hover dan klik pada kartu.
        MouseAdapter interaksiMouse = new MouseAdapter() {
            // Menangani saat mouse memasuki area kartu atau komponennya.
            @Override
            public void mouseEntered(MouseEvent event) {
                // Mengubah border kartu menjadi biru sambil mempertahankan padding saat diarahkan mouse.
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.BLUE, 2),
                        new EmptyBorder(8, 8, 8, 8)));
                // Mengubah warna tulisan suara menjadi biru saat diarahkan mouse.
                labelSuaraHewan.setForeground(Color.BLUE);
                // Menambahkan tanda seru pada tulisan suara saat diarahkan mouse.
                labelSuaraHewan.setText(suaraHewan + "!");
            }

            // Menangani saat mouse meninggalkan area kartu atau komponennya.
            @Override
            public void mouseExited(MouseEvent event) {
                // Mengambil komponen yang menjadi sumber kejadian mouse.
                Component sumberKejadian = (Component) event.getSource();
                // Mengubah posisi pointer dari koordinat sumber ke koordinat kartu.
                Point posisiDalamKartu = SwingUtilities.convertPoint(
                        sumberKejadian,
                        event.getPoint(),
                        KartuHewan.this);
                // Memeriksa apakah pointer benar-benar sudah berada di luar area kartu.
                if (!KartuHewan.this.contains(posisiDalamKartu)) {
                    // Mengembalikan border kartu ke tampilan awal setelah pointer keluar kartu.
                    setBorder(borderAwal);
                    // Mengembalikan warna tulisan suara ke warna awal setelah pointer keluar kartu.
                    labelSuaraHewan.setForeground(warnaSuaraAwal);
                    // Mengembalikan tulisan suara tanpa tanda seru setelah pointer keluar kartu.
                    labelSuaraHewan.setText(suaraHewan);
                }
            }

            // Menangani saat kartu atau salah satu komponennya diklik.
            @Override
            public void mouseClicked(MouseEvent event) {
                // Menampilkan dialog dengan judul dan sapaan sesuai jenis hewan.
                JOptionPane.showMessageDialog(KartuHewan.this,
                        sapaan,
                        "Sapa " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        };
        // Menambahkan listener pada panel kartu agar area kartu dapat berinteraksi.
        addMouseListener(interaksiMouse);
        // Menambahkan listener pada label nama agar klik dan hover pada nama tetap terdeteksi.
        labelNamaHewan.addMouseListener(interaksiMouse);
        // Menambahkan listener pada label gambar agar klik dan hover pada gambar terdeteksi.
        labelGambar.addMouseListener(interaksiMouse);
        // Menambahkan listener pada label suara agar klik dan hover pada suara terdeteksi.
        labelSuaraHewan.addMouseListener(interaksiMouse);
        // Mengubah cursor panel kartu menjadi bentuk tangan.
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Mengubah cursor label nama menjadi bentuk tangan.
        labelNamaHewan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Mengubah cursor label gambar menjadi bentuk tangan.
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Mengubah cursor label suara menjadi bentuk tangan.
        labelSuaraHewan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
