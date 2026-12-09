package com.mycompany.pokjaiv;

import com.mycompany.pokjaiv.data.DataStore;
import com.mycompany.pokjaiv.ui.LoginFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Titik masuk aplikasi. Membuka form login.
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("Button.select", new java.awt.Color(29, 78, 216));
            UIManager.put("ComboBox.background", java.awt.Color.WHITE);
            UIManager.put("TableHeader.font", new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
            UIManager.put("TableHeader.foreground", new java.awt.Color(15, 41, 74));
            UIManager.put("TableHeader.background", new java.awt.Color(239, 246, 255));
            UIManager.put("TabbedPane.selected", java.awt.Color.WHITE);
            UIManager.put("TabbedPane.contentAreaColor", new java.awt.Color(244, 247, 251));
            UIManager.put("TabbedPane.focus", new java.awt.Color(37, 99, 235));
            UIManager.put("TabbedPane.contentBorderInsets", new java.awt.Insets(0, 0, 0, 0));
            UIManager.put("TabbedPane.tabInsets", new java.awt.Insets(8, 16, 8, 16));
        } catch (Exception e) {
            // pakai tampilan bawaan kalau Look and Feel tidak tersedia
        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    DataStore.getInstance();
                    new LoginFrame().setVisible(true);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(null,
                            e.getMessage() + "\nPeriksa status MySQL pada XAMPP.",
                            "Koneksi Database Gagal", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
