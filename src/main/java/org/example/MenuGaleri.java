package org.example;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
public class MenuGaleri extends JMenuBar {
    private final GaleriHewan galeriHewan;
    public MenuGaleri(GaleriHewan galeriHewan) {
        this.galeriHewan = galeriHewan;
        JMenu menuFile = new JMenu("File");
        JMenuItem itemSapaSemuaHewan = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemuaHewan.addActionListener(event ->
                JOptionPane.showMessageDialog(galeriHewan,
                        "Semua hewan senang disapa olehmu!"));
        menuFile.add(itemSapaSemuaHewan);
        menuFile.addSeparator();
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.addActionListener(event -> galeriHewan.konfirmasiKeluar());
        menuFile.add(itemKeluar);
        add(menuFile);
        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.addActionListener(event ->
                JOptionPane.showMessageDialog(galeriHewan,
                        "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                        "Petunjuk", JOptionPane.INFORMATION_MESSAGE));
        menuBantuan.add(itemCaraInteraksi);
        add(menuBantuan);
    }
}
