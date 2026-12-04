// Menentukan package tempat class menu galeri berada.
package org.example;

// Mengimpor JMenu untuk membuat menu File dan Bantuan.
import javax.swing.JMenu;
// Mengimpor JMenuBar sebagai wadah menu aplikasi.
import javax.swing.JMenuBar;
// Mengimpor JMenuItem untuk membuat item pada setiap menu.
import javax.swing.JMenuItem;
// Mengimpor JOptionPane untuk menampilkan dialog kepada pengguna.
import javax.swing.JOptionPane;

// Mendefinisikan class yang bertugas membuat menu aplikasi Galeri Hewan.
public class MenuGaleri extends JMenuBar {

    // Menyimpan referensi JFrame agar menu Keluar dapat memanggil method konfirmasiKeluar().
    private final GaleriHewan galeriHewan;

    // Mendefinisikan constructor yang menerima objek GaleriHewan sebagai pemilik menu.
    public MenuGaleri(GaleriHewan galeriHewan) {
        // Menyimpan objek GaleriHewan yang diterima dari pemanggil constructor.
        this.galeriHewan = galeriHewan;
        // Membuat menu File untuk menampung aksi utama aplikasi.
        JMenu menuFile = new JMenu("File");
        // Membuat item menu untuk menyapa semua hewan.
        JMenuItem itemSapaSemuaHewan = new JMenuItem("Sapa Semua Hewan");
        // Menampilkan dialog sapaan ketika item Sapa Semua Hewan dipilih.
        itemSapaSemuaHewan.addActionListener(event ->
                // Menampilkan pesan sapaan kepada pengguna.
                JOptionPane.showMessageDialog(this,
                        "Semua hewan senang disapa olehmu!"));
        // Menambahkan item Sapa Semua Hewan ke menu File.
        menuFile.add(itemSapaSemuaHewan);
        // Menambahkan separator setelah item sapaan.
        menuFile.addSeparator();
        // Membuat item menu untuk keluar dari aplikasi.
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Memanggil method konfirmasiKeluar() pada objek GaleriHewan saat dipilih.
        itemKeluar.addActionListener(event -> galeriHewan.konfirmasiKeluar());
        // Menambahkan item Keluar ke menu File.
        menuFile.add(itemKeluar);
        // Menambahkan menu File ke menu bar.
        add(menuFile);
        // Membuat menu Bantuan untuk menampung petunjuk aplikasi.
        JMenu menuBantuan = new JMenu("Bantuan");
        // Membuat item menu untuk menampilkan cara interaksi.
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Menampilkan dialog petunjuk ketika item Cara Interaksi dipilih.
        itemCaraInteraksi.addActionListener(event ->
                // Menampilkan tiga petunjuk penggunaan dengan judul Petunjuk.
                JOptionPane.showMessageDialog(this,
                        "1. Arahkan mouse ke kartu hewan untuk melihat efek interaksi.\n"
                                + "2. Klik kartu hewan untuk menyapa hewan tersebut.\n"
                                + "3. Gunakan tombol atau menu untuk menjalankan fitur aplikasi.",
                        "Petunjuk", JOptionPane.INFORMATION_MESSAGE));
        // Menambahkan item Cara Interaksi ke menu Bantuan.
        menuBantuan.add(itemCaraInteraksi);
        // Menambahkan menu Bantuan ke menu bar.
        add(menuBantuan);
    }
}
