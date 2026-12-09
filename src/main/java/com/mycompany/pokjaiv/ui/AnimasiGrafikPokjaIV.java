package com.mycompany.pokjaiv.ui;

import javax.swing.*;
import java.awt.*;

public class AnimasiGrafikPokjaIV extends JPanel {

    private final String[] nama = {"Akseptor", "BKB", "Bayi",
            "Lansia", "Inovasi"};
    private final int[] jumlah = {3, 2, 2, 2, 2};
    private final Color[] warna = {Color.BLUE, Color.GREEN, Color.ORANGE,
            Color.MAGENTA, Color.CYAN};

    private final int[] tinggiSekarang = new int[jumlah.length];
    private int xTeks = 640;
    private final Timer timer;

    public AnimasiGrafikPokjaIV() {
        setPreferredSize(new Dimension(640, 450));
        setBackground(Color.WHITE);

        timer = new Timer(30, e -> {
            for (int i = 0; i < jumlah.length; i++) {
                int target = jumlah[i] * 50;
                if (tinggiSekarang[i] < target) {
                    tinggiSekarang[i] = Math.min(target, tinggiSekarang[i] + 4);
                }
            }
            xTeks -= 3;
            if (xTeks < -480) {
                xTeks = 640;
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int dasarY = 340;

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Grafik Jumlah Data Pokja IV PKK", 160, 30);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("(data contoh per buku - batang tumbuh dari bawah)", 170, 52);

        g2.setColor(Color.BLACK);
        g2.drawLine(60, 60, 60, dasarY);
        g2.drawLine(60, dasarY, 600, dasarY);

        g2.setFont(new Font("Arial", Font.BOLD, 12));
        for (int i = 0; i < jumlah.length; i++) {
            int x = 100 + i * 95;
            g2.setColor(warna[i]);
            g2.fillRect(x, dasarY - tinggiSekarang[i], 55, tinggiSekarang[i]);
            g2.setColor(Color.BLACK);
            if (tinggiSekarang[i] >= jumlah[i] * 50) {
                g2.drawString(jumlah[i] + " data", x, dasarY - tinggiSekarang[i] - 8);
            }
            g2.drawString(nama[i], x + 5, dasarY + 20);
        }

        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("Pokja IV PKK Desa Tinggar - Sehat, Mandiri, Sejahtera!",
                xTeks, 400);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Animasi Grafik Pokja IV PKK");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new AnimasiGrafikPokjaIV());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
