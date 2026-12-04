package org.example;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
public class GaleriHewan extends JFrame {
    public GaleriHewan() {
        super("Galeri Hewan");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setJMenuBar(new MenuGaleri(this));
        JPanel panelTengah = new JPanel(new GridLayout(1, 3, 10, 10));
        panelTengah.setBackground(Color.WHITE);
        panelTengah.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelTengah.add(new KartuHewan("Anjing", "dog.jpg", "Guk Guk"));
        panelTengah.add(new KartuHewan("Kucing", "cat.jpg", "Meow Meow"));
        panelTengah.add(new KartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt"));
        add(panelTengah, BorderLayout.CENTER);
        JButton tombolSapa = new JButton("Sapa Mereka!");
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(java.awt.Font.BOLD));
        tombolSapa.setFocusPainted(false);
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolSapa.addActionListener(event ->
                JOptionPane.showMessageDialog(this,
                        "Halo teman-teman kecil!\n"
                                + "Anjing: Guk Guk!\n"
                                + "Kucing: Meow Meow!\n"
                                + "Hamster: Ciittt Cittt!",
                        "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE));
        add(tombolSapa, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                konfirmasiKeluar();
            }
        });
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setVisible(true);
    }
    public void konfirmasiKeluar() {
        Object[] pilihanTombol = {"Ya", "Tidak"};
        int pilihan = JOptionPane.showOptionDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihanTombol,
                pilihanTombol[1]);
        if (pilihan == 0) {
            System.exit(0);
        }
    }
    public static void aturLookAndFeelSistem() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }
}
