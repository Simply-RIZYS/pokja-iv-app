package com.mycompany.pokjaiv.ui;

import com.mycompany.pokjaiv.data.DataStore;
import com.mycompany.pokjaiv.model.Pengguna;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LoginFrame extends javax.swing.JFrame {
    /** Membuat frame baru. */
    public LoginFrame() {
        initComponents();
        getRootPane().setDefaultButton(btnLogin);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent evt) {
                konfirmasiKeluar();
            }
        });
    }

    private void konfirmasiKeluar() {
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin ingin keluar dari aplikasi?", "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pengguna dan kata sandi harus diisi.");
            return;
        }
        Pengguna pengguna = DataStore.getInstance().login(username, password);
        if (pengguna == null) {
            JOptionPane.showMessageDialog(this, "Nama pengguna atau kata sandi salah.");
            return;
        }
        new DashboardFrame(pengguna).setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLoginActionPerformed

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlJudul = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        pnlBody = new javax.swing.JPanel();
        pnlKartu = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        pnlTombol = new javax.swing.JPanel();
        btnLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login - Sistem Informasi Administrasi Pokja IV PKK");
        setPreferredSize(new java.awt.Dimension(520, 440));
        setResizable(false);

        pnlJudul.setBackground(new java.awt.Color(15, 41, 74));
        pnlJudul.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(37, 99, 235)), javax.swing.BorderFactory.createEmptyBorder(20, 24, 16, 24)));
        pnlJudul.setLayout(new java.awt.BorderLayout(0, 6));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJudul.setText("Sistem Informasi Administrasi Pokja IV PKK");
        pnlJudul.add(lblJudul, java.awt.BorderLayout.NORTH);

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSub.setForeground(new java.awt.Color(191, 219, 254));
        lblSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSub.setText("Desa Tinggar - Masuk ke aplikasi");
        pnlJudul.add(lblSub, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlJudul, java.awt.BorderLayout.NORTH);

        pnlBody.setBackground(new java.awt.Color(244, 247, 251));
        pnlBody.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 44, 22, 44));
        pnlBody.setLayout(new java.awt.BorderLayout());

        pnlKartu.setBackground(new java.awt.Color(255, 255, 255));
        pnlKartu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(14, 26, 20, 26)));
        pnlKartu.setLayout(new java.awt.BorderLayout(0, 14));

        pnlForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlForm.setLayout(new java.awt.GridLayout(0, 1, 0, 6));

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(51, 65, 85));
        lblUsername.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblUsername.setText("Nama Pengguna");
        pnlForm.add(lblUsername);

        txtUsername.setBackground(new java.awt.Color(255, 255, 255));
        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUsername.setForeground(new java.awt.Color(15, 23, 42));
        txtUsername.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtUsername.setPreferredSize(new java.awt.Dimension(340, 36));
        txtUsername.setToolTipText("Masukkan nama pengguna");
        pnlForm.add(txtUsername);

        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPassword.setForeground(new java.awt.Color(51, 65, 85));
        lblPassword.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblPassword.setText("Kata Sandi");
        pnlForm.add(lblPassword);

        txtPassword.setBackground(new java.awt.Color(255, 255, 255));
        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(15, 23, 42));
        txtPassword.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtPassword.setPreferredSize(new java.awt.Dimension(340, 36));
        txtPassword.setToolTipText("Masukkan kata sandi");
        pnlForm.add(txtPassword);

        pnlKartu.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlTombol.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombol.setLayout(new java.awt.GridLayout(1, 1));

        btnLogin.setBackground(new java.awt.Color(37, 99, 235));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.setBorder(javax.swing.BorderFactory.createEmptyBorder(9, 18, 9, 18));
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.setPreferredSize(new java.awt.Dimension(160, 40));
        btnLogin.setToolTipText("Masuk ke aplikasi");
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        pnlTombol.add(btnLogin);

        pnlKartu.add(pnlTombol, java.awt.BorderLayout.SOUTH);

        pnlBody.add(pnlKartu, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlBody, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlJudul;
    private javax.swing.JPanel pnlKartu;
    private javax.swing.JPanel pnlTombol;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}