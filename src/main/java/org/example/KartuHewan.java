package org.example;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
public class KartuHewan extends JPanel {
    public KartuHewan(String namaHewan, String namaFileGambar, String suaraHewan) {
        super(new BorderLayout(5, 5));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(8, 8, 8, 8));
        JLabel labelGambar = new JLabel("", JLabel.CENTER);
        labelGambar.setPreferredSize(new Dimension(190, 190));
        labelGambar.setVerticalAlignment(JLabel.CENTER);
        URL lokasiGambar = KartuHewan.class.getResource("/" + namaFileGambar);
        if (lokasiGambar != null) {
            try {
                BufferedImage gambarAsli = ImageIO.read(lokasiGambar);
                if (gambarAsli == null) {
                    throw new IllegalArgumentException("Gambar tidak dapat dibaca");
                }
                BufferedImage kanvasGambar = new BufferedImage(190, 190, BufferedImage.TYPE_INT_RGB);
                Graphics2D graphics = kanvasGambar.createGraphics();
                graphics.setColor(Color.WHITE);
                graphics.fillRect(0, 0, 190, 190);
                double skala = Math.min(190.0 / gambarAsli.getWidth(), 190.0 / gambarAsli.getHeight());
                int lebarBaru = (int) Math.round(gambarAsli.getWidth() * skala);
                int tinggiBaru = (int) Math.round(gambarAsli.getHeight() * skala);
                int posisiX = (190 - lebarBaru) / 2;
                int posisiY = (190 - tinggiBaru) / 2;
                graphics.drawImage(gambarAsli, posisiX, posisiY, lebarBaru, tinggiBaru, null);
                graphics.dispose();
                labelGambar.setIcon(new ImageIcon(kanvasGambar));
            } catch (Exception ignored) {
                labelGambar.setText("[" + namaFileGambar + " tidak ditemukan]");
                labelGambar.setBackground(Color.LIGHT_GRAY);
                labelGambar.setOpaque(true);
            }
        } else {
            labelGambar.setText("[" + namaFileGambar + " tidak ditemukan]");
            labelGambar.setBackground(Color.LIGHT_GRAY);
            labelGambar.setOpaque(true);
        }
        JLabel labelSuaraHewan = new JLabel(suaraHewan, JLabel.CENTER);
        labelSuaraHewan.setFont(labelSuaraHewan.getFont().deriveFont(java.awt.Font.BOLD));
        add(labelGambar, BorderLayout.CENTER);
        add(labelSuaraHewan, BorderLayout.SOUTH);
        Border borderAwal = getBorder();
        Color warnaSuaraAwal = labelSuaraHewan.getForeground();
        String sapaan;
        if (namaHewan.equals("Anjing")) {
            sapaan = "Guk guk! Senang bertemu denganmu!";
        } else if (namaHewan.equals("Kucing")) {
            sapaan = "Meow! Apa kabar?";
        } else {
            sapaan = "Cit cit! Halo teman!";
        }
        MouseAdapter interaksiMouse = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.BLUE, 2),
                        new EmptyBorder(8, 8, 8, 8)));
                labelSuaraHewan.setForeground(Color.BLUE);
                labelSuaraHewan.setText(suaraHewan + "!");
            }
            @Override
            public void mouseExited(MouseEvent event) {
                Component sumberKejadian = (Component) event.getSource();
                Point posisiDalamKartu = SwingUtilities.convertPoint(
                        sumberKejadian,
                        event.getPoint(),
                        KartuHewan.this);
                if (!KartuHewan.this.contains(posisiDalamKartu)) {
                    setBorder(borderAwal);
                    labelSuaraHewan.setForeground(warnaSuaraAwal);
                    labelSuaraHewan.setText(suaraHewan);
                }
            }
            @Override
            public void mouseClicked(MouseEvent event) {
                JOptionPane.showMessageDialog(KartuHewan.this,
                        sapaan,
                        "Sapa " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        };
        addMouseListener(interaksiMouse);
        labelGambar.addMouseListener(interaksiMouse);
        labelSuaraHewan.addMouseListener(interaksiMouse);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelSuaraHewan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
