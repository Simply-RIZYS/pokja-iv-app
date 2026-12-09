package com.mycompany.pokjaiv.ui;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;
import javax.swing.Timer;

public class TeksBerjalan extends JLabel {

    private static final int JARAK = 2;
    private static final int JEDA = 30;

    private final Timer timer;
    private int x;
    private boolean posisiAwal = true;

    public TeksBerjalan(String teks) {
        super(teks);
        setForeground(Color.WHITE);
        setOpaque(false);

        timer = new Timer(JEDA, evt -> {
            if (posisiAwal) {
                x = getWidth();
                posisiAwal = false;
            }
            x -= JARAK;
            if (x + lebarTeks() < 0) {
                x = getWidth();
            }
            repaint();
        });
    }

    private int lebarTeks() {
        FontMetrics fm = getFontMetrics(getFont());
        return fm.stringWidth(getText());
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(getFont());
        g2.setColor(getForeground());

        FontMetrics fm = g2.getFontMetrics();
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}
