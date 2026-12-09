package com.mycompany.pokjaiv.ui;

import com.mycompany.pokjaiv.data.DataStore;
import javax.swing.JTable;
import com.mycompany.pokjaiv.model.AkseptorKB;
import com.mycompany.pokjaiv.model.BayiBalita;
import com.mycompany.pokjaiv.model.Inovasi;
import com.mycompany.pokjaiv.model.Lansia;
import com.mycompany.pokjaiv.model.Pengguna;
import com.mycompany.pokjaiv.model.SasaranBKB;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DashboardFrame extends javax.swing.JFrame {
    private final DataStore store = DataStore.getInstance();
    private Pengguna penggunaLogin;
    private int editAkseptor = -1;
    private int editBkb = -1;
    private int editBayi = -1;
    private int editLansia = -1;
    private int editInovasi = -1;
    private int editPengguna = -1;
    private String cariAkseptor = "";
    private String cariBkb = "";
    private String cariBayi = "";
    private String cariLansia = "";
    private String cariInovasi = "";
    private String cariPengguna = "";
    private TeksBerjalan teksBerjalan;

    /** Membuat frame baru. */
    public DashboardFrame(Pengguna penggunaLogin) {
        this.penggunaLogin = penggunaLogin;
        initComponents();
        aturLebarKolom();
        aturHakAkses();
        muatSemuaTabel();
        refreshBeranda();
        pasangKlikBaris(tblAkseptor, () -> btnUbahAkseptorActionPerformed(null));
        pasangKlikBaris(tblBkb, () -> btnUbahBkbActionPerformed(null));
        pasangKlikBaris(tblBayi, () -> btnUbahBayiActionPerformed(null));
        pasangKlikBaris(tblLansia, () -> btnUbahLansiaActionPerformed(null));
        pasangKlikBaris(tblInovasi, () -> btnUbahInovasiActionPerformed(null));
        pasangKlikBaris(tblPengguna, () -> btnUbahPenggunaActionPerformed(null));
        pasangTeksBerjalan();
    }

    private void pasangTeksBerjalan() {
        teksBerjalan = new TeksBerjalan(
                "Sistem Informasi Administrasi Pokja IV PKK Desa Tinggar");
        teksBerjalan.setFont(lblSubJudul.getFont());
        teksBerjalan.setForeground(lblSubJudul.getForeground());
        pnlJudulTeks.remove(lblSubJudul);
        pnlJudulTeks.add(teksBerjalan);
        pnlJudulTeks.revalidate();
        pnlJudulTeks.repaint();
    }

    private void pasangKlikBaris(final JTable tabel, final Runnable aksi) {
        tabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (tabel.rowAtPoint(evt.getPoint()) != -1) {
                    aksi.run();
                }
            }
        });
    }

    private void aturHakAkses() {
        lblJudul.setText("Dashboard Pokja IV PKK \u2014 " + penggunaLogin.getPeran() + " (" + penggunaLogin.getUsername() + ")");
        if (!penggunaLogin.isKetua()) {
            tabbedPane.remove(pnlPengguna);
            btnHapusAkseptor.setVisible(false);
            btnFinalisasiAkseptor.setVisible(false);
            btnHapusBkb.setVisible(false);
            btnFinalisasiBkb.setVisible(false);
            btnHapusBayi.setVisible(false);
            btnFinalisasiBayi.setVisible(false);
            btnHapusLansia.setVisible(false);
            btnFinalisasiLansia.setVisible(false);
            btnHapusInovasi.setVisible(false);
            btnFinalisasiInovasi.setVisible(false);
        }
    }

    private void kunciFormAkseptor(boolean terkunci) {
        txtNamaAkseptor.setEditable(!terkunci);
        cmbJenisKelaminAkseptor.setEnabled(!terkunci);
        txtTahunLahirAkseptor.setEditable(!terkunci);
        cmbJenisKbAkseptor.setEnabled(!terkunci);
        cmbBpjsAkseptor.setEnabled(!terkunci);
        btnSimpanAkseptor.setEnabled(!terkunci);
        btnUbahAkseptor.setEnabled(!terkunci);
        btnFinalisasiAkseptor.setEnabled(false);
    }

    private void kunciFormBkb(boolean terkunci) {
        txtNamaBkb.setEditable(!terkunci);
        cmbJenisKelaminBkb.setEnabled(!terkunci);
        txtTanggalLahirBkb.setEditable(!terkunci);
        txtAlamatBkb.setEditable(!terkunci);
        txtKeteranganBkb.setEditable(!terkunci);
        txtNamaAyahBkb.setEditable(!terkunci);
        txtNamaIbuBkb.setEditable(!terkunci);
        btnSimpanBkb.setEnabled(!terkunci);
        btnUbahBkb.setEnabled(!terkunci);
        btnFinalisasiBkb.setEnabled(false);
    }

    private void kunciFormBayi(boolean terkunci) {
        txtNikBayi.setEditable(!terkunci);
        txtNamaBayi.setEditable(!terkunci);
        cmbJenisKelaminBayi.setEnabled(!terkunci);
        txtTanggalLahirBayi.setEditable(!terkunci);
        txtNamaOrangTuaBayi.setEditable(!terkunci);
        txtAlamatBayi.setEditable(!terkunci);
        btnSimpanBayi.setEnabled(!terkunci);
        btnUbahBayi.setEnabled(!terkunci);
        btnFinalisasiBayi.setEnabled(false);
    }

    private void kunciFormLansia(boolean terkunci) {
        txtNikLansia.setEditable(!terkunci);
        txtNamaLansia.setEditable(!terkunci);
        cmbJenisKelaminLansia.setEnabled(!terkunci);
        txtTempatLahirLansia.setEditable(!terkunci);
        txtTanggalLahirLansia.setEditable(!terkunci);
        txtAlamatLansia.setEditable(!terkunci);
        btnSimpanLansia.setEnabled(!terkunci);
        btnUbahLansia.setEnabled(!terkunci);
        btnFinalisasiLansia.setEnabled(false);
    }

    private void kunciFormInovasi(boolean terkunci) {
        txtInovasiInovasi.setEditable(!terkunci);
        txtLatarBelakangInovasi.setEditable(!terkunci);
        txtTujuanInovasi.setEditable(!terkunci);
        txtKegiatanInovasi.setEditable(!terkunci);
        txtKeteranganInovasi.setEditable(!terkunci);
        btnSimpanInovasi.setEnabled(!terkunci);
        btnUbahInovasi.setEnabled(!terkunci);
        btnFinalisasiInovasi.setEnabled(false);
    }

    private void muatSemuaTabel() {
        muatTabelAkseptor();
        muatTabelBkb();
        muatTabelBayi();
        muatTabelLansia();
        muatTabelInovasi();
        muatTabelPengguna();
        bersihFormAkseptor();
        bersihFormBkb();
        bersihFormBayi();
        bersihFormLansia();
        bersihFormInovasi();
        bersihFormPengguna();
    }

    private void refreshBeranda() {
        lblJmlAkseptor.setText("Akseptor KB: " + store.semuaAkseptor().size() + " data");
        lblJmlBkb.setText("Sasaran BKB: " + store.semuaBkb().size() + " data");
        lblJmlBayi.setText("Bayi Balita Posyandu: " + store.semuaBayi().size() + " data");
        lblJmlLansia.setText("Data Lansia: " + store.semuaLansia().size() + " data");
        lblJmlInovasi.setText("Data Inovasi: " + store.semuaInovasi().size() + " data");
        lblMenunggu.setText("Menunggu finalisasi Ketua: " + store.jumlahSementara() + " data berstatus Sementara.");
    }

    private void aturLebarKolom() {
        aturKolom(tblAkseptor, 0, 40);
        aturKolom(tblAkseptor, 6, 90);
        aturKolom(tblAkseptor, 7, 90);
        aturKolom(tblBkb, 0, 40);
        aturKolom(tblBkb, 8, 90);
        aturKolom(tblBkb, 9, 90);
        aturKolom(tblBayi, 0, 40);
        aturKolom(tblBayi, 8, 90);
        aturKolom(tblBayi, 9, 90);
        aturKolom(tblLansia, 0, 40);
        aturKolom(tblLansia, 8, 90);
        aturKolom(tblLansia, 9, 90);
        aturKolom(tblInovasi, 0, 40);
        aturKolom(tblInovasi, 6, 90);
        aturKolom(tblInovasi, 7, 90);
        aturKolom(tblPengguna, 0, 40);
    }
    private void aturKolom(JTable tabel, int kolom, int lebar) {
        tabel.getColumnModel().getColumn(kolom).setPreferredWidth(lebar);
    }

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void muatTabelAkseptor() {
        DefaultTableModel model = (DefaultTableModel) tblAkseptor.getModel();
        model.setRowCount(0);
        String kunci = cariAkseptor.toLowerCase();
        for (AkseptorKB r : store.semuaAkseptor()) {
            if (!kunci.isEmpty() && !(r.getNama().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getId(), r.getNama(), r.getJenisKelamin(), r.getTahunLahir(), r.getJenisKb(), r.getBpjs(), store.namaPengguna(r.getDibuatOleh()), r.getStatusData()});
        }
    }

    private void btnSimpanAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanAkseptorActionPerformed
        if (DataStore.FINAL.equals(txtStatusAkseptor.getText())) {
            JOptionPane.showMessageDialog(this, "Data berstatus Final terkunci dan tidak dapat diubah.");
            return;
        }
        String nama = txtNamaAkseptor.getText().trim();
        String jenisKelamin = (String) cmbJenisKelaminAkseptor.getSelectedItem();
        String tahunLahir = txtTahunLahirAkseptor.getText().trim();
        String jenisKb = (String) cmbJenisKbAkseptor.getSelectedItem();
        String bpjs = (String) cmbBpjsAkseptor.getSelectedItem();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi.");
            return;
        }
        if (!DataStore.tahunValid(tahunLahir)) {
            JOptionPane.showMessageDialog(this, "Tahun lahir harus 4 digit angka.");
            return;
        }
        if (editAkseptor == -1) {
            store.tambahAkseptor(nama, jenisKelamin, Integer.parseInt(tahunLahir), jenisKb, bpjs, penggunaLogin.getIdPengguna());
            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");
        } else {
            store.ubahAkseptor(editAkseptor, nama, jenisKelamin, Integer.parseInt(tahunLahir), jenisKb, bpjs);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        }
        bersihFormAkseptor();
        muatTabelAkseptor();
        refreshBeranda();
    }//GEN-LAST:event_btnSimpanAkseptorActionPerformed

    private void btnUbahAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahAkseptorActionPerformed
        int baris = tblAkseptor.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblAkseptor.getValueAt(baris, 0);
        AkseptorKB r = store.cariAkseptor(id);
        if (r == null) {
            return;
        }
        editAkseptor = id;
        txtNamaAkseptor.setText(r.getNama());
        cmbJenisKelaminAkseptor.setSelectedItem(r.getJenisKelamin());
        txtTahunLahirAkseptor.setText(String.valueOf(r.getTahunLahir()));
        cmbJenisKbAkseptor.setSelectedItem(r.getJenisKb());
        cmbBpjsAkseptor.setSelectedItem(r.getBpjs());
        txtDiisiOlehAkseptor.setText(store.namaPengguna(r.getDibuatOleh()));
        txtStatusAkseptor.setText(r.getStatusData());
        kunciFormAkseptor(DataStore.FINAL.equals(r.getStatusData()));
        btnFinalisasiAkseptor.setEnabled(penggunaLogin.isKetua()
                && DataStore.SEMENTARA.equals(r.getStatusData()));
    }//GEN-LAST:event_btnUbahAkseptorActionPerformed

    private void btnHapusAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusAkseptorActionPerformed
        int baris = tblAkseptor.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblAkseptor.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusAkseptor(id);
            muatTabelAkseptor();
            refreshBeranda();
        }
    }//GEN-LAST:event_btnHapusAkseptorActionPerformed

    private void btnFinalisasiAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalisasiAkseptorActionPerformed
        if (!penggunaLogin.isKetua()) {
            JOptionPane.showMessageDialog(this, "Hanya Ketua yang dapat memfinalisasi data.");
            return;
        }
        int baris = tblAkseptor.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblAkseptor.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this,
                "Finalisasi data ini? Setelah Final, data akan terkunci.",
                "Konfirmasi Finalisasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        if (!store.finalisasiAkseptor(id)) {
            JOptionPane.showMessageDialog(this,
                    "Data sudah Final atau tidak ditemukan.", "Finalisasi",
                    JOptionPane.INFORMATION_MESSAGE);
            muatTabelAkseptor();
            return;
        }
        txtStatusAkseptor.setText(DataStore.FINAL);
        kunciFormAkseptor(true);
        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");
        muatTabelAkseptor();
        refreshBeranda();
    }//GEN-LAST:event_btnFinalisasiAkseptorActionPerformed

    private void bersihFormAkseptor() {
        editAkseptor = -1;
        kunciFormAkseptor(false);
        txtNamaAkseptor.setText("");
        cmbJenisKelaminAkseptor.setSelectedIndex(0);
        txtTahunLahirAkseptor.setText("");
        cmbJenisKbAkseptor.setSelectedIndex(0);
        cmbBpjsAkseptor.setSelectedIndex(0);
        txtDiisiOlehAkseptor.setText(penggunaLogin.getUsername());
        txtStatusAkseptor.setText("Sementara");
    }

    private void btnBersihAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihAkseptorActionPerformed
        bersihFormAkseptor();
    }//GEN-LAST:event_btnBersihAkseptorActionPerformed

    private void btnCariAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariAkseptorActionPerformed
        cariAkseptor = txtCariAkseptor.getText().trim();
        muatTabelAkseptor();
    }//GEN-LAST:event_btnCariAkseptorActionPerformed

    private void btnSemuaAkseptorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaAkseptorActionPerformed
        cariAkseptor = "";
        txtCariAkseptor.setText("");
        muatTabelAkseptor();
    }//GEN-LAST:event_btnSemuaAkseptorActionPerformed

    private void muatTabelBkb() {
        DefaultTableModel model = (DefaultTableModel) tblBkb.getModel();
        model.setRowCount(0);
        String kunci = cariBkb.toLowerCase();
        for (SasaranBKB r : store.semuaBkb()) {
            if (!kunci.isEmpty() && !(r.getNama().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getId(), r.getNama(), r.getJenisKelamin(), r.getTanggalLahir(), r.getAlamat(), r.getKeterangan(), r.getNamaAyah(), r.getNamaIbu(), store.namaPengguna(r.getDibuatOleh()), r.getStatusData()});
        }
    }

    private void btnSimpanBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanBkbActionPerformed
        if (DataStore.FINAL.equals(txtStatusBkb.getText())) {
            JOptionPane.showMessageDialog(this, "Data berstatus Final terkunci dan tidak dapat diubah.");
            return;
        }
        String nama = txtNamaBkb.getText().trim();
        String jenisKelamin = (String) cmbJenisKelaminBkb.getSelectedItem();
        String tanggalLahir = txtTanggalLahirBkb.getText().trim();
        String alamat = txtAlamatBkb.getText().trim();
        String keterangan = txtKeteranganBkb.getText().trim();
        String namaAyah = txtNamaAyahBkb.getText().trim();
        String namaIbu = txtNamaIbuBkb.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi.");
            return;
        }
        if (tanggalLahir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Lahir harus diisi.");
            return;
        }
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat harus diisi.");
            return;
        }
        if (!DataStore.tanggalValid(tanggalLahir)) {
            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 2023-05-12.");
            return;
        }
        if (editBkb == -1) {
            store.tambahBkb(nama, jenisKelamin, tanggalLahir, alamat, keterangan, namaAyah, namaIbu, penggunaLogin.getIdPengguna());
            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");
        } else {
            store.ubahBkb(editBkb, nama, jenisKelamin, tanggalLahir, alamat, keterangan, namaAyah, namaIbu);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        }
        bersihFormBkb();
        muatTabelBkb();
        refreshBeranda();
    }//GEN-LAST:event_btnSimpanBkbActionPerformed

    private void btnUbahBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahBkbActionPerformed
        int baris = tblBkb.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBkb.getValueAt(baris, 0);
        SasaranBKB r = store.cariBkb(id);
        if (r == null) {
            return;
        }
        editBkb = id;
        txtNamaBkb.setText(r.getNama());
        cmbJenisKelaminBkb.setSelectedItem(r.getJenisKelamin());
        txtTanggalLahirBkb.setText(r.getTanggalLahir());
        txtAlamatBkb.setText(r.getAlamat());
        txtKeteranganBkb.setText(r.getKeterangan());
        txtNamaAyahBkb.setText(r.getNamaAyah());
        txtNamaIbuBkb.setText(r.getNamaIbu());
        txtDiisiOlehBkb.setText(store.namaPengguna(r.getDibuatOleh()));
        txtStatusBkb.setText(r.getStatusData());
        kunciFormBkb(DataStore.FINAL.equals(r.getStatusData()));
        btnFinalisasiBkb.setEnabled(penggunaLogin.isKetua()
                && DataStore.SEMENTARA.equals(r.getStatusData()));
    }//GEN-LAST:event_btnUbahBkbActionPerformed

    private void btnHapusBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusBkbActionPerformed
        int baris = tblBkb.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBkb.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusBkb(id);
            muatTabelBkb();
            refreshBeranda();
        }
    }//GEN-LAST:event_btnHapusBkbActionPerformed

    private void btnFinalisasiBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalisasiBkbActionPerformed
        if (!penggunaLogin.isKetua()) {
            JOptionPane.showMessageDialog(this, "Hanya Ketua yang dapat memfinalisasi data.");
            return;
        }
        int baris = tblBkb.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBkb.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this,
                "Finalisasi data ini? Setelah Final, data akan terkunci.",
                "Konfirmasi Finalisasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        if (!store.finalisasiBkb(id)) {
            JOptionPane.showMessageDialog(this,
                    "Data sudah Final atau tidak ditemukan.", "Finalisasi",
                    JOptionPane.INFORMATION_MESSAGE);
            muatTabelBkb();
            return;
        }
        txtStatusBkb.setText(DataStore.FINAL);
        kunciFormBkb(true);
        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");
        muatTabelBkb();
        refreshBeranda();
    }//GEN-LAST:event_btnFinalisasiBkbActionPerformed

    private void bersihFormBkb() {
        editBkb = -1;
        kunciFormBkb(false);
        txtNamaBkb.setText("");
        cmbJenisKelaminBkb.setSelectedIndex(0);
        txtTanggalLahirBkb.setText("");
        txtAlamatBkb.setText("");
        txtKeteranganBkb.setText("");
        txtNamaAyahBkb.setText("");
        txtNamaIbuBkb.setText("");
        txtDiisiOlehBkb.setText(penggunaLogin.getUsername());
        txtStatusBkb.setText("Sementara");
    }

    private void btnBersihBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihBkbActionPerformed
        bersihFormBkb();
    }//GEN-LAST:event_btnBersihBkbActionPerformed

    private void btnCariBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariBkbActionPerformed
        cariBkb = txtCariBkb.getText().trim();
        muatTabelBkb();
    }//GEN-LAST:event_btnCariBkbActionPerformed

    private void btnSemuaBkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaBkbActionPerformed
        cariBkb = "";
        txtCariBkb.setText("");
        muatTabelBkb();
    }//GEN-LAST:event_btnSemuaBkbActionPerformed

    private void muatTabelBayi() {
        DefaultTableModel model = (DefaultTableModel) tblBayi.getModel();
        model.setRowCount(0);
        String kunci = cariBayi.toLowerCase();
        for (BayiBalita r : store.semuaBayi()) {
            if (!kunci.isEmpty() && !(r.getNama().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getId(), r.getNik(), r.getNama(), r.getJenisKelamin(), r.getTanggalLahir(), DataStore.hitungUsia(r.getTanggalLahir()), r.getNamaOrangTua(), r.getAlamat(), store.namaPengguna(r.getDibuatOleh()), r.getStatusData()});
        }
    }

    private void btnSimpanBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanBayiActionPerformed
        if (DataStore.FINAL.equals(txtStatusBayi.getText())) {
            JOptionPane.showMessageDialog(this, "Data berstatus Final terkunci dan tidak dapat diubah.");
            return;
        }
        String nik = txtNikBayi.getText().trim();
        String nama = txtNamaBayi.getText().trim();
        String jenisKelamin = (String) cmbJenisKelaminBayi.getSelectedItem();
        String tanggalLahir = txtTanggalLahirBayi.getText().trim();
        String namaOrangTua = txtNamaOrangTuaBayi.getText().trim();
        String alamat = txtAlamatBayi.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi.");
            return;
        }
        if (tanggalLahir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Lahir harus diisi.");
            return;
        }
        if (namaOrangTua.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Orang Tua harus diisi.");
            return;
        }
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat harus diisi.");
            return;
        }
        if (!DataStore.nikValid(nik)) {
            JOptionPane.showMessageDialog(this, "NIK harus tepat 16 digit angka, atau dikosongkan.");
            return;
        }
        if (!DataStore.tanggalValid(tanggalLahir)) {
            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 2024-01-15.");
            return;
        }
        if (editBayi == -1) {
            store.tambahBayi(nik, nama, jenisKelamin, tanggalLahir, namaOrangTua, alamat, penggunaLogin.getIdPengguna());
            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");
        } else {
            store.ubahBayi(editBayi, nik, nama, jenisKelamin, tanggalLahir, namaOrangTua, alamat);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        }
        bersihFormBayi();
        muatTabelBayi();
        refreshBeranda();
    }//GEN-LAST:event_btnSimpanBayiActionPerformed

    private void btnUbahBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahBayiActionPerformed
        int baris = tblBayi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBayi.getValueAt(baris, 0);
        BayiBalita r = store.cariBayi(id);
        if (r == null) {
            return;
        }
        editBayi = id;
        txtNikBayi.setText(r.getNik());
        txtNamaBayi.setText(r.getNama());
        cmbJenisKelaminBayi.setSelectedItem(r.getJenisKelamin());
        txtTanggalLahirBayi.setText(r.getTanggalLahir());
        txtNamaOrangTuaBayi.setText(r.getNamaOrangTua());
        txtAlamatBayi.setText(r.getAlamat());
        txtDiisiOlehBayi.setText(store.namaPengguna(r.getDibuatOleh()));
        txtStatusBayi.setText(r.getStatusData());
        kunciFormBayi(DataStore.FINAL.equals(r.getStatusData()));
        btnFinalisasiBayi.setEnabled(penggunaLogin.isKetua()
                && DataStore.SEMENTARA.equals(r.getStatusData()));
    }//GEN-LAST:event_btnUbahBayiActionPerformed

    private void btnHapusBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusBayiActionPerformed
        int baris = tblBayi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBayi.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusBayi(id);
            muatTabelBayi();
            refreshBeranda();
        }
    }//GEN-LAST:event_btnHapusBayiActionPerformed

    private void btnFinalisasiBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalisasiBayiActionPerformed
        if (!penggunaLogin.isKetua()) {
            JOptionPane.showMessageDialog(this, "Hanya Ketua yang dapat memfinalisasi data.");
            return;
        }
        int baris = tblBayi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblBayi.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this,
                "Finalisasi data ini? Setelah Final, data akan terkunci.",
                "Konfirmasi Finalisasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        if (!store.finalisasiBayi(id)) {
            JOptionPane.showMessageDialog(this,
                    "Data sudah Final atau tidak ditemukan.", "Finalisasi",
                    JOptionPane.INFORMATION_MESSAGE);
            muatTabelBayi();
            return;
        }
        txtStatusBayi.setText(DataStore.FINAL);
        kunciFormBayi(true);
        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");
        muatTabelBayi();
        refreshBeranda();
    }//GEN-LAST:event_btnFinalisasiBayiActionPerformed

    private void bersihFormBayi() {
        editBayi = -1;
        kunciFormBayi(false);
        txtNikBayi.setText("");
        txtNamaBayi.setText("");
        cmbJenisKelaminBayi.setSelectedIndex(0);
        txtTanggalLahirBayi.setText("");
        txtNamaOrangTuaBayi.setText("");
        txtAlamatBayi.setText("");
        txtDiisiOlehBayi.setText(penggunaLogin.getUsername());
        txtStatusBayi.setText("Sementara");
    }

    private void btnBersihBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihBayiActionPerformed
        bersihFormBayi();
    }//GEN-LAST:event_btnBersihBayiActionPerformed

    private void btnCariBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariBayiActionPerformed
        cariBayi = txtCariBayi.getText().trim();
        muatTabelBayi();
    }//GEN-LAST:event_btnCariBayiActionPerformed

    private void btnSemuaBayiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaBayiActionPerformed
        cariBayi = "";
        txtCariBayi.setText("");
        muatTabelBayi();
    }//GEN-LAST:event_btnSemuaBayiActionPerformed

    private void muatTabelLansia() {
        DefaultTableModel model = (DefaultTableModel) tblLansia.getModel();
        model.setRowCount(0);
        String kunci = cariLansia.toLowerCase();
        for (Lansia r : store.semuaLansia()) {
            if (!kunci.isEmpty() && !(r.getNama().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getId(), r.getNik(), r.getNama(), r.getJenisKelamin(), r.getTempatLahir(), r.getTanggalLahir(), DataStore.hitungUsia(r.getTanggalLahir()), r.getAlamat(), store.namaPengguna(r.getDibuatOleh()), r.getStatusData()});
        }
    }

    private void btnSimpanLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanLansiaActionPerformed
        if (DataStore.FINAL.equals(txtStatusLansia.getText())) {
            JOptionPane.showMessageDialog(this, "Data berstatus Final terkunci dan tidak dapat diubah.");
            return;
        }
        String nik = txtNikLansia.getText().trim();
        String nama = txtNamaLansia.getText().trim();
        String jenisKelamin = (String) cmbJenisKelaminLansia.getSelectedItem();
        String tempatLahir = txtTempatLahirLansia.getText().trim();
        String tanggalLahir = txtTanggalLahirLansia.getText().trim();
        String alamat = txtAlamatLansia.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi.");
            return;
        }
        if (tanggalLahir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Lahir harus diisi.");
            return;
        }
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat harus diisi.");
            return;
        }
        if (!DataStore.nikValid(nik)) {
            JOptionPane.showMessageDialog(this, "NIK harus tepat 16 digit angka, atau dikosongkan.");
            return;
        }
        if (!DataStore.tanggalValid(tanggalLahir)) {
            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 1960-01-15.");
            return;
        }
        if (editLansia == -1) {
            store.tambahLansia(nik, nama, jenisKelamin, tempatLahir, tanggalLahir, alamat, penggunaLogin.getIdPengguna());
            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");
        } else {
            store.ubahLansia(editLansia, nik, nama, jenisKelamin, tempatLahir, tanggalLahir, alamat);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        }
        bersihFormLansia();
        muatTabelLansia();
        refreshBeranda();
    }//GEN-LAST:event_btnSimpanLansiaActionPerformed

    private void btnUbahLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahLansiaActionPerformed
        int baris = tblLansia.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblLansia.getValueAt(baris, 0);
        Lansia r = store.cariLansia(id);
        if (r == null) {
            return;
        }
        editLansia = id;
        txtNikLansia.setText(r.getNik());
        txtNamaLansia.setText(r.getNama());
        cmbJenisKelaminLansia.setSelectedItem(r.getJenisKelamin());
        txtTempatLahirLansia.setText(r.getTempatLahir());
        txtTanggalLahirLansia.setText(r.getTanggalLahir());
        txtAlamatLansia.setText(r.getAlamat());
        txtDiisiOlehLansia.setText(store.namaPengguna(r.getDibuatOleh()));
        txtStatusLansia.setText(r.getStatusData());
        kunciFormLansia(DataStore.FINAL.equals(r.getStatusData()));
        btnFinalisasiLansia.setEnabled(penggunaLogin.isKetua()
                && DataStore.SEMENTARA.equals(r.getStatusData()));
    }//GEN-LAST:event_btnUbahLansiaActionPerformed

    private void btnHapusLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusLansiaActionPerformed
        int baris = tblLansia.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblLansia.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusLansia(id);
            muatTabelLansia();
            refreshBeranda();
        }
    }//GEN-LAST:event_btnHapusLansiaActionPerformed

    private void btnFinalisasiLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalisasiLansiaActionPerformed
        if (!penggunaLogin.isKetua()) {
            JOptionPane.showMessageDialog(this, "Hanya Ketua yang dapat memfinalisasi data.");
            return;
        }
        int baris = tblLansia.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblLansia.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this,
                "Finalisasi data ini? Setelah Final, data akan terkunci.",
                "Konfirmasi Finalisasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        if (!store.finalisasiLansia(id)) {
            JOptionPane.showMessageDialog(this,
                    "Data sudah Final atau tidak ditemukan.", "Finalisasi",
                    JOptionPane.INFORMATION_MESSAGE);
            muatTabelLansia();
            return;
        }
        txtStatusLansia.setText(DataStore.FINAL);
        kunciFormLansia(true);
        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");
        muatTabelLansia();
        refreshBeranda();
    }//GEN-LAST:event_btnFinalisasiLansiaActionPerformed

    private void bersihFormLansia() {
        editLansia = -1;
        kunciFormLansia(false);
        txtNikLansia.setText("");
        txtNamaLansia.setText("");
        cmbJenisKelaminLansia.setSelectedIndex(0);
        txtTempatLahirLansia.setText("");
        txtTanggalLahirLansia.setText("");
        txtAlamatLansia.setText("");
        txtDiisiOlehLansia.setText(penggunaLogin.getUsername());
        txtStatusLansia.setText("Sementara");
    }

    private void btnBersihLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihLansiaActionPerformed
        bersihFormLansia();
    }//GEN-LAST:event_btnBersihLansiaActionPerformed

    private void btnCariLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariLansiaActionPerformed
        cariLansia = txtCariLansia.getText().trim();
        muatTabelLansia();
    }//GEN-LAST:event_btnCariLansiaActionPerformed

    private void btnSemuaLansiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaLansiaActionPerformed
        cariLansia = "";
        txtCariLansia.setText("");
        muatTabelLansia();
    }//GEN-LAST:event_btnSemuaLansiaActionPerformed

    private void muatTabelInovasi() {
        DefaultTableModel model = (DefaultTableModel) tblInovasi.getModel();
        model.setRowCount(0);
        String kunci = cariInovasi.toLowerCase();
        for (Inovasi r : store.semuaInovasi()) {
            if (!kunci.isEmpty() && !(r.getInovasi().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getId(), r.getInovasi(), r.getLatarBelakang(), r.getTujuan(), r.getKegiatan(), r.getKeterangan(), store.namaPengguna(r.getDibuatOleh()), r.getStatusData()});
        }
    }

    private void btnSimpanInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanInovasiActionPerformed
        if (DataStore.FINAL.equals(txtStatusInovasi.getText())) {
            JOptionPane.showMessageDialog(this, "Data berstatus Final terkunci dan tidak dapat diubah.");
            return;
        }
        String inovasi = txtInovasiInovasi.getText().trim();
        String latarBelakang = txtLatarBelakangInovasi.getText().trim();
        String tujuan = txtTujuanInovasi.getText().trim();
        String kegiatan = txtKegiatanInovasi.getText().trim();
        String keterangan = txtKeteranganInovasi.getText().trim();
        if (inovasi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Inovasi harus diisi.");
            return;
        }
        if (editInovasi == -1) {
            store.tambahInovasi(inovasi, latarBelakang, tujuan, kegiatan, keterangan, penggunaLogin.getIdPengguna());
            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");
        } else {
            store.ubahInovasi(editInovasi, inovasi, latarBelakang, tujuan, kegiatan, keterangan);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        }
        bersihFormInovasi();
        muatTabelInovasi();
        refreshBeranda();
    }//GEN-LAST:event_btnSimpanInovasiActionPerformed

    private void btnUbahInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahInovasiActionPerformed
        int baris = tblInovasi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblInovasi.getValueAt(baris, 0);
        Inovasi r = store.cariInovasi(id);
        if (r == null) {
            return;
        }
        editInovasi = id;
        txtInovasiInovasi.setText(r.getInovasi());
        txtLatarBelakangInovasi.setText(r.getLatarBelakang());
        txtTujuanInovasi.setText(r.getTujuan());
        txtKegiatanInovasi.setText(r.getKegiatan());
        txtKeteranganInovasi.setText(r.getKeterangan());
        txtDiisiOlehInovasi.setText(store.namaPengguna(r.getDibuatOleh()));
        txtStatusInovasi.setText(r.getStatusData());
        kunciFormInovasi(DataStore.FINAL.equals(r.getStatusData()));
        btnFinalisasiInovasi.setEnabled(penggunaLogin.isKetua()
                && DataStore.SEMENTARA.equals(r.getStatusData()));
    }//GEN-LAST:event_btnUbahInovasiActionPerformed

    private void btnHapusInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusInovasiActionPerformed
        int baris = tblInovasi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblInovasi.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusInovasi(id);
            muatTabelInovasi();
            refreshBeranda();
        }
    }//GEN-LAST:event_btnHapusInovasiActionPerformed

    private void btnFinalisasiInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalisasiInovasiActionPerformed
        if (!penggunaLogin.isKetua()) {
            JOptionPane.showMessageDialog(this, "Hanya Ketua yang dapat memfinalisasi data.");
            return;
        }
        int baris = tblInovasi.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblInovasi.getValueAt(baris, 0);
        int jawab = JOptionPane.showConfirmDialog(this,
                "Finalisasi data ini? Setelah Final, data akan terkunci.",
                "Konfirmasi Finalisasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        if (!store.finalisasiInovasi(id)) {
            JOptionPane.showMessageDialog(this,
                    "Data sudah Final atau tidak ditemukan.", "Finalisasi",
                    JOptionPane.INFORMATION_MESSAGE);
            muatTabelInovasi();
            return;
        }
        txtStatusInovasi.setText(DataStore.FINAL);
        kunciFormInovasi(true);
        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");
        muatTabelInovasi();
        refreshBeranda();
    }//GEN-LAST:event_btnFinalisasiInovasiActionPerformed

    private void bersihFormInovasi() {
        editInovasi = -1;
        kunciFormInovasi(false);
        txtInovasiInovasi.setText("");
        txtLatarBelakangInovasi.setText("");
        txtTujuanInovasi.setText("");
        txtKegiatanInovasi.setText("");
        txtKeteranganInovasi.setText("");
        txtDiisiOlehInovasi.setText(penggunaLogin.getUsername());
        txtStatusInovasi.setText("Sementara");
    }

    private void btnBersihInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihInovasiActionPerformed
        bersihFormInovasi();
    }//GEN-LAST:event_btnBersihInovasiActionPerformed

    private void btnCariInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariInovasiActionPerformed
        cariInovasi = txtCariInovasi.getText().trim();
        muatTabelInovasi();
    }//GEN-LAST:event_btnCariInovasiActionPerformed

    private void btnSemuaInovasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaInovasiActionPerformed
        cariInovasi = "";
        txtCariInovasi.setText("");
        muatTabelInovasi();
    }//GEN-LAST:event_btnSemuaInovasiActionPerformed

    private void muatTabelPengguna() {
        DefaultTableModel model = (DefaultTableModel) tblPengguna.getModel();
        model.setRowCount(0);
        String kunci = cariPengguna.toLowerCase();
        for (Pengguna r : store.semuaPengguna()) {
            if (!kunci.isEmpty() && !(r.getUsername().toLowerCase().contains(kunci) || r.getNama().toLowerCase().contains(kunci))) {
                continue;
            }
            model.addRow(new Object[]{r.getIdPengguna(), r.getUsername(), r.getNama(), r.getPeran()});
        }
    }

    private void btnSimpanPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanPenggunaActionPerformed
        String nama = txtNamaPengguna.getText().trim();
        String username = txtUsernamePengguna.getText().trim();
        String password = new String(txtKataSandiPengguna.getPassword());
        String peran = (String) cmbPeranPengguna.getSelectedItem();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi.");
            return;
        }
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username harus diisi.");
            return;
        }
        if (editPengguna == -1) {
            if (password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kata sandi harus diisi.");
                return;
            }
            if (!store.tambahPengguna(username, password, nama, peran)) {
                JOptionPane.showMessageDialog(this, "Username sudah dipakai.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Akun berhasil ditambah.");
        } else {
            if (!store.ubahPengguna(editPengguna, username, password, nama, peran)) {
                JOptionPane.showMessageDialog(this, "Username sudah dipakai.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Akun berhasil diubah.");
        }
        bersihFormPengguna();
        muatTabelPengguna();
    }//GEN-LAST:event_btnSimpanPenggunaActionPerformed

    private void btnUbahPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahPenggunaActionPerformed
        int baris = tblPengguna.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblPengguna.getValueAt(baris, 0);
        Pengguna r = store.cariPengguna(id);
        if (r == null) {
            return;
        }
        editPengguna = id;
        txtNamaPengguna.setText(r.getNama());
        txtUsernamePengguna.setText(r.getUsername());
        txtKataSandiPengguna.setText("");
        cmbPeranPengguna.setSelectedItem(r.getPeran());
    }//GEN-LAST:event_btnUbahPenggunaActionPerformed

    private void btnHapusPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusPenggunaActionPerformed
        int baris = tblPengguna.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");
            return;
        }
        int id = (int) tblPengguna.getValueAt(baris, 0);
        if (id == penggunaLogin.getIdPengguna()) {
            JOptionPane.showMessageDialog(this, "Akun sendiri tidak boleh dihapus.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus akun ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            store.hapusPengguna(id);
            muatTabelPengguna();
        }
    }//GEN-LAST:event_btnHapusPenggunaActionPerformed

    private void bersihFormPengguna() {
        editPengguna = -1;
        txtNamaPengguna.setText("");
        txtUsernamePengguna.setText("");
        txtKataSandiPengguna.setText("");
        cmbPeranPengguna.setSelectedIndex(0);
    }

    private void btnBersihPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihPenggunaActionPerformed
        bersihFormPengguna();
    }//GEN-LAST:event_btnBersihPenggunaActionPerformed

    private void btnCariPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariPenggunaActionPerformed
        cariPengguna = txtCariPengguna.getText().trim();
        muatTabelPengguna();
    }//GEN-LAST:event_btnCariPenggunaActionPerformed

    private void btnSemuaPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaPenggunaActionPerformed
        cariPengguna = "";
        txtCariPengguna.setText("");
        muatTabelPengguna();
    }//GEN-LAST:event_btnSemuaPenggunaActionPerformed

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        pnlJudulTeks = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSubJudul = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        tabbedPane = new javax.swing.JTabbedPane();
        pnlBeranda = new javax.swing.JPanel();
        lblRingkasanJudul = new javax.swing.JLabel();
        pnlRingkasan = new javax.swing.JPanel();
        lblJmlAkseptor = new javax.swing.JLabel();
        lblJmlBkb = new javax.swing.JLabel();
        lblJmlBayi = new javax.swing.JLabel();
        lblJmlLansia = new javax.swing.JLabel();
        lblJmlInovasi = new javax.swing.JLabel();
        lblMenunggu = new javax.swing.JLabel();
        pnlAkseptor = new javax.swing.JPanel();
        pnlCariAkseptor = new javax.swing.JPanel();
        lblCariAkseptor = new javax.swing.JLabel();
        txtCariAkseptor = new javax.swing.JTextField();
        btnCariAkseptor = new javax.swing.JButton();
        btnSemuaAkseptor = new javax.swing.JButton();
        scrollAkseptor = new javax.swing.JScrollPane();
        tblAkseptor = new javax.swing.JTable();
        pnlBawahAkseptor = new javax.swing.JPanel();
        pnlFormAkseptor = new javax.swing.JPanel();
        lblNamaAkseptor = new javax.swing.JLabel();
        txtNamaAkseptor = new javax.swing.JTextField();
        lblJenisKelaminAkseptor = new javax.swing.JLabel();
        cmbJenisKelaminAkseptor = new javax.swing.JComboBox();
        lblTahunLahirAkseptor = new javax.swing.JLabel();
        txtTahunLahirAkseptor = new javax.swing.JTextField();
        lblJenisKbAkseptor = new javax.swing.JLabel();
        cmbJenisKbAkseptor = new javax.swing.JComboBox();
        lblBpjsAkseptor = new javax.swing.JLabel();
        cmbBpjsAkseptor = new javax.swing.JComboBox();
        lblDiisiOlehAkseptor = new javax.swing.JLabel();
        txtDiisiOlehAkseptor = new javax.swing.JTextField();
        lblStatusAkseptor = new javax.swing.JLabel();
        txtStatusAkseptor = new javax.swing.JTextField();
        pnlTombolAkseptor = new javax.swing.JPanel();
        btnSimpanAkseptor = new javax.swing.JButton();
        btnUbahAkseptor = new javax.swing.JButton();
        btnHapusAkseptor = new javax.swing.JButton();
        btnFinalisasiAkseptor = new javax.swing.JButton();
        btnBersihAkseptor = new javax.swing.JButton();
        pnlBkb = new javax.swing.JPanel();
        pnlCariBkb = new javax.swing.JPanel();
        lblCariBkb = new javax.swing.JLabel();
        txtCariBkb = new javax.swing.JTextField();
        btnCariBkb = new javax.swing.JButton();
        btnSemuaBkb = new javax.swing.JButton();
        scrollBkb = new javax.swing.JScrollPane();
        tblBkb = new javax.swing.JTable();
        pnlBawahBkb = new javax.swing.JPanel();
        pnlFormBkb = new javax.swing.JPanel();
        lblNamaBkb = new javax.swing.JLabel();
        txtNamaBkb = new javax.swing.JTextField();
        lblJenisKelaminBkb = new javax.swing.JLabel();
        cmbJenisKelaminBkb = new javax.swing.JComboBox();
        lblTanggalLahirBkb = new javax.swing.JLabel();
        txtTanggalLahirBkb = new javax.swing.JTextField();
        lblAlamatBkb = new javax.swing.JLabel();
        txtAlamatBkb = new javax.swing.JTextField();
        lblKeteranganBkb = new javax.swing.JLabel();
        txtKeteranganBkb = new javax.swing.JTextField();
        lblNamaAyahBkb = new javax.swing.JLabel();
        txtNamaAyahBkb = new javax.swing.JTextField();
        lblNamaIbuBkb = new javax.swing.JLabel();
        txtNamaIbuBkb = new javax.swing.JTextField();
        lblDiisiOlehBkb = new javax.swing.JLabel();
        txtDiisiOlehBkb = new javax.swing.JTextField();
        lblStatusBkb = new javax.swing.JLabel();
        txtStatusBkb = new javax.swing.JTextField();
        pnlTombolBkb = new javax.swing.JPanel();
        btnSimpanBkb = new javax.swing.JButton();
        btnUbahBkb = new javax.swing.JButton();
        btnHapusBkb = new javax.swing.JButton();
        btnFinalisasiBkb = new javax.swing.JButton();
        btnBersihBkb = new javax.swing.JButton();
        pnlBayi = new javax.swing.JPanel();
        pnlCariBayi = new javax.swing.JPanel();
        lblCariBayi = new javax.swing.JLabel();
        txtCariBayi = new javax.swing.JTextField();
        btnCariBayi = new javax.swing.JButton();
        btnSemuaBayi = new javax.swing.JButton();
        scrollBayi = new javax.swing.JScrollPane();
        tblBayi = new javax.swing.JTable();
        pnlBawahBayi = new javax.swing.JPanel();
        pnlFormBayi = new javax.swing.JPanel();
        lblNikBayi = new javax.swing.JLabel();
        txtNikBayi = new javax.swing.JTextField();
        lblNamaBayi = new javax.swing.JLabel();
        txtNamaBayi = new javax.swing.JTextField();
        lblJenisKelaminBayi = new javax.swing.JLabel();
        cmbJenisKelaminBayi = new javax.swing.JComboBox();
        lblTanggalLahirBayi = new javax.swing.JLabel();
        txtTanggalLahirBayi = new javax.swing.JTextField();
        lblNamaOrangTuaBayi = new javax.swing.JLabel();
        txtNamaOrangTuaBayi = new javax.swing.JTextField();
        lblAlamatBayi = new javax.swing.JLabel();
        txtAlamatBayi = new javax.swing.JTextField();
        lblDiisiOlehBayi = new javax.swing.JLabel();
        txtDiisiOlehBayi = new javax.swing.JTextField();
        lblStatusBayi = new javax.swing.JLabel();
        txtStatusBayi = new javax.swing.JTextField();
        pnlTombolBayi = new javax.swing.JPanel();
        btnSimpanBayi = new javax.swing.JButton();
        btnUbahBayi = new javax.swing.JButton();
        btnHapusBayi = new javax.swing.JButton();
        btnFinalisasiBayi = new javax.swing.JButton();
        btnBersihBayi = new javax.swing.JButton();
        pnlLansia = new javax.swing.JPanel();
        pnlCariLansia = new javax.swing.JPanel();
        lblCariLansia = new javax.swing.JLabel();
        txtCariLansia = new javax.swing.JTextField();
        btnCariLansia = new javax.swing.JButton();
        btnSemuaLansia = new javax.swing.JButton();
        scrollLansia = new javax.swing.JScrollPane();
        tblLansia = new javax.swing.JTable();
        pnlBawahLansia = new javax.swing.JPanel();
        pnlFormLansia = new javax.swing.JPanel();
        lblNikLansia = new javax.swing.JLabel();
        txtNikLansia = new javax.swing.JTextField();
        lblNamaLansia = new javax.swing.JLabel();
        txtNamaLansia = new javax.swing.JTextField();
        lblJenisKelaminLansia = new javax.swing.JLabel();
        cmbJenisKelaminLansia = new javax.swing.JComboBox();
        lblTempatLahirLansia = new javax.swing.JLabel();
        txtTempatLahirLansia = new javax.swing.JTextField();
        lblTanggalLahirLansia = new javax.swing.JLabel();
        txtTanggalLahirLansia = new javax.swing.JTextField();
        lblAlamatLansia = new javax.swing.JLabel();
        txtAlamatLansia = new javax.swing.JTextField();
        lblDiisiOlehLansia = new javax.swing.JLabel();
        txtDiisiOlehLansia = new javax.swing.JTextField();
        lblStatusLansia = new javax.swing.JLabel();
        txtStatusLansia = new javax.swing.JTextField();
        pnlTombolLansia = new javax.swing.JPanel();
        btnSimpanLansia = new javax.swing.JButton();
        btnUbahLansia = new javax.swing.JButton();
        btnHapusLansia = new javax.swing.JButton();
        btnFinalisasiLansia = new javax.swing.JButton();
        btnBersihLansia = new javax.swing.JButton();
        pnlInovasi = new javax.swing.JPanel();
        pnlCariInovasi = new javax.swing.JPanel();
        lblCariInovasi = new javax.swing.JLabel();
        txtCariInovasi = new javax.swing.JTextField();
        btnCariInovasi = new javax.swing.JButton();
        btnSemuaInovasi = new javax.swing.JButton();
        scrollInovasi = new javax.swing.JScrollPane();
        tblInovasi = new javax.swing.JTable();
        pnlBawahInovasi = new javax.swing.JPanel();
        pnlFormInovasi = new javax.swing.JPanel();
        lblInovasiInovasi = new javax.swing.JLabel();
        txtInovasiInovasi = new javax.swing.JTextField();
        lblLatarBelakangInovasi = new javax.swing.JLabel();
        txtLatarBelakangInovasi = new javax.swing.JTextField();
        lblTujuanInovasi = new javax.swing.JLabel();
        txtTujuanInovasi = new javax.swing.JTextField();
        lblKegiatanInovasi = new javax.swing.JLabel();
        txtKegiatanInovasi = new javax.swing.JTextField();
        lblKeteranganInovasi = new javax.swing.JLabel();
        txtKeteranganInovasi = new javax.swing.JTextField();
        lblDiisiOlehInovasi = new javax.swing.JLabel();
        txtDiisiOlehInovasi = new javax.swing.JTextField();
        lblStatusInovasi = new javax.swing.JLabel();
        txtStatusInovasi = new javax.swing.JTextField();
        pnlTombolInovasi = new javax.swing.JPanel();
        btnSimpanInovasi = new javax.swing.JButton();
        btnUbahInovasi = new javax.swing.JButton();
        btnHapusInovasi = new javax.swing.JButton();
        btnFinalisasiInovasi = new javax.swing.JButton();
        btnBersihInovasi = new javax.swing.JButton();
        pnlPengguna = new javax.swing.JPanel();
        pnlCariPengguna = new javax.swing.JPanel();
        lblCariPengguna = new javax.swing.JLabel();
        txtCariPengguna = new javax.swing.JTextField();
        btnCariPengguna = new javax.swing.JButton();
        btnSemuaPengguna = new javax.swing.JButton();
        scrollPengguna = new javax.swing.JScrollPane();
        tblPengguna = new javax.swing.JTable();
        pnlBawahPengguna = new javax.swing.JPanel();
        pnlFormPengguna = new javax.swing.JPanel();
        lblNamaPengguna = new javax.swing.JLabel();
        txtNamaPengguna = new javax.swing.JTextField();
        lblUsernamePengguna = new javax.swing.JLabel();
        txtUsernamePengguna = new javax.swing.JTextField();
        lblKataSandiPengguna = new javax.swing.JLabel();
        txtKataSandiPengguna = new javax.swing.JPasswordField();
        lblPeranPengguna = new javax.swing.JLabel();
        cmbPeranPengguna = new javax.swing.JComboBox();
        pnlTombolPengguna = new javax.swing.JPanel();
        btnSimpanPengguna = new javax.swing.JButton();
        btnUbahPengguna = new javax.swing.JButton();
        btnHapusPengguna = new javax.swing.JButton();
        btnBersihPengguna = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard Pokja IV PKK");
        setPreferredSize(new java.awt.Dimension(1100, 650));

        pnlHeader.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(37, 99, 235)), javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        pnlHeader.setBackground(new java.awt.Color(15, 41, 74));
        pnlHeader.setLayout(new java.awt.BorderLayout(20, 0));

        pnlJudulTeks.setBackground(new java.awt.Color(15, 41, 74));
        pnlJudulTeks.setLayout(new java.awt.BorderLayout(0, 4));

        lblJudul.setText("Dashboard Pokja IV PKK");
        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        pnlJudulTeks.add(lblJudul, java.awt.BorderLayout.NORTH);

        lblSubJudul.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubJudul.setText("Sistem Informasi Administrasi Pokja IV PKK Desa Tinggar");
        lblSubJudul.setForeground(new java.awt.Color(191, 219, 254));
        pnlJudulTeks.add(lblSubJudul, java.awt.BorderLayout.SOUTH);

        pnlHeader.add(pnlJudulTeks, java.awt.BorderLayout.CENTER);

        btnLogout.setOpaque(true);
        btnLogout.setBorderPainted(true);
        btnLogout.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(6, 15, 6, 15)));
        btnLogout.setPreferredSize(new java.awt.Dimension(100, 32));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLogout.setFocusPainted(false);
        btnLogout.setToolTipText("Keluar dari akun saat ini");
        btnLogout.setText("Logout");
        btnLogout.setBackground(new java.awt.Color(255, 255, 255));
        btnLogout.setForeground(new java.awt.Color(15, 41, 74));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        pnlHeader.add(btnLogout, java.awt.BorderLayout.EAST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlBeranda.setBackground(new java.awt.Color(244, 247, 251));
        pnlBeranda.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 28, 40, 28));
        pnlBeranda.setLayout(new java.awt.BorderLayout(0, 22));

        lblRingkasanJudul.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(219, 234, 254)), javax.swing.BorderFactory.createEmptyBorder(0, 0, 12, 0)));
        lblRingkasanJudul.setForeground(new java.awt.Color(15, 41, 74));
        lblRingkasanJudul.setText("Ringkasan Data");
        lblRingkasanJudul.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        pnlBeranda.add(lblRingkasanJudul, java.awt.BorderLayout.NORTH);

        pnlRingkasan.setBackground(new java.awt.Color(244, 247, 251));
        pnlRingkasan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        pnlRingkasan.setLayout(new java.awt.GridLayout(2, 3, 20, 20));

        lblJmlAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        lblJmlAkseptor.setOpaque(true);
        lblJmlAkseptor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(37, 99, 235)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblJmlAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblJmlAkseptor.setForeground(new java.awt.Color(15, 41, 74));
        lblJmlAkseptor.setText("Akseptor KB: - data");
        pnlRingkasan.add(lblJmlAkseptor);

        lblJmlBkb.setBackground(new java.awt.Color(255, 255, 255));
        lblJmlBkb.setOpaque(true);
        lblJmlBkb.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(2, 132, 199)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblJmlBkb.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblJmlBkb.setForeground(new java.awt.Color(15, 41, 74));
        lblJmlBkb.setText("Sasaran BKB: - data");
        pnlRingkasan.add(lblJmlBkb);

        lblJmlBayi.setBackground(new java.awt.Color(255, 255, 255));
        lblJmlBayi.setOpaque(true);
        lblJmlBayi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(30, 64, 175)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblJmlBayi.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblJmlBayi.setForeground(new java.awt.Color(15, 41, 74));
        lblJmlBayi.setText("Bayi Balita Posyandu: - data");
        pnlRingkasan.add(lblJmlBayi);

        lblJmlLansia.setBackground(new java.awt.Color(255, 255, 255));
        lblJmlLansia.setOpaque(true);
        lblJmlLansia.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(37, 99, 235)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblJmlLansia.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblJmlLansia.setForeground(new java.awt.Color(15, 41, 74));
        lblJmlLansia.setText("Data Lansia: - data");
        pnlRingkasan.add(lblJmlLansia);

        lblJmlInovasi.setBackground(new java.awt.Color(255, 255, 255));
        lblJmlInovasi.setOpaque(true);
        lblJmlInovasi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(2, 132, 199)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblJmlInovasi.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblJmlInovasi.setForeground(new java.awt.Color(15, 41, 74));
        lblJmlInovasi.setText("Data Inovasi: - data");
        pnlRingkasan.add(lblJmlInovasi);

        lblMenunggu.setBackground(new java.awt.Color(30, 64, 175));
        lblMenunggu.setOpaque(true);
        lblMenunggu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMenunggu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(4, 0, 0, 0, new java.awt.Color(96, 165, 250)), javax.swing.BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        lblMenunggu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblMenunggu.setForeground(new java.awt.Color(255, 255, 255));
        lblMenunggu.setText("Menunggu finalisasi Ketua: - data berstatus Sementara.");
        pnlRingkasan.add(lblMenunggu);

        pnlBeranda.add(pnlRingkasan, java.awt.BorderLayout.CENTER);

        tabbedPane.setTabPlacement(javax.swing.JTabbedPane.TOP);
        tabbedPane.setBackground(new java.awt.Color(244, 247, 251));
        tabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        tabbedPane.setForeground(new java.awt.Color(15, 41, 74));
        tabbedPane.addTab("Beranda", null, pnlBeranda, "");

        pnlAkseptor.setBackground(new java.awt.Color(244, 247, 251));
        pnlAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlAkseptor.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariAkseptor.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblCariAkseptor.setText("Cari nama:");
        pnlCariAkseptor.add(lblCariAkseptor);
        txtCariAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        txtCariAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        txtCariAkseptor.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariAkseptor.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariAkseptor.setColumns(24);
        pnlCariAkseptor.add(txtCariAkseptor);

        btnCariAkseptor.setOpaque(true);
        btnCariAkseptor.setBorderPainted(false);
        btnCariAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariAkseptor.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariAkseptor.setBackground(new java.awt.Color(37, 99, 235));
        btnCariAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariAkseptor.setForeground(new java.awt.Color(255, 255, 255));
        btnCariAkseptor.setFocusPainted(false);
        btnCariAkseptor.setToolTipText("Cari data sesuai kata kunci");
        btnCariAkseptor.setText("Cari");
        btnCariAkseptor.addActionListener(this::btnCariAkseptorActionPerformed);
        pnlCariAkseptor.add(btnCariAkseptor);

        btnSemuaAkseptor.setOpaque(true);
        btnSemuaAkseptor.setBorderPainted(true);
        btnSemuaAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaAkseptor.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaAkseptor.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaAkseptor.setFocusPainted(false);
        btnSemuaAkseptor.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaAkseptor.setText("Tampilkan Semua");
        btnSemuaAkseptor.addActionListener(this::btnSemuaAkseptorActionPerformed);
        pnlCariAkseptor.add(btnSemuaAkseptor);

        pnlAkseptor.add(pnlCariAkseptor, java.awt.BorderLayout.NORTH);

        tblAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        tblAkseptor.setFillsViewportHeight(true);
        tblAkseptor.setShowVerticalLines(false);
        tblAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblAkseptor.setGridColor(new java.awt.Color(237, 242, 247));
        tblAkseptor.setRowHeight(28);
        tblAkseptor.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblAkseptor.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblAkseptor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama", "Jenis Kelamin", "Tahun Lahir", "Jenis KB", "BPJS", "Diisi Oleh", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollAkseptor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollAkseptor.setViewportView(tblAkseptor);

        pnlAkseptor.add(scrollAkseptor, java.awt.BorderLayout.CENTER);

        pnlBawahAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahAkseptor.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormAkseptor.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblNamaAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaAkseptor.setText("Nama");
        pnlFormAkseptor.add(lblNamaAkseptor);
        txtNamaAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormAkseptor.add(txtNamaAkseptor);

        lblJenisKelaminAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJenisKelaminAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblJenisKelaminAkseptor.setText("Jenis Kelamin");
        pnlFormAkseptor.add(lblJenisKelaminAkseptor);

        cmbJenisKelaminAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        cmbJenisKelaminAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbJenisKelaminAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbJenisKelaminAkseptor.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "L", "P" }));
        pnlFormAkseptor.add(cmbJenisKelaminAkseptor);

        lblTahunLahirAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTahunLahirAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblTahunLahirAkseptor.setText("Tahun Lahir (4 digit)");
        pnlFormAkseptor.add(lblTahunLahirAkseptor);
        txtTahunLahirAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        txtTahunLahirAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTahunLahirAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        txtTahunLahirAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTahunLahirAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormAkseptor.add(txtTahunLahirAkseptor);

        lblJenisKbAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJenisKbAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblJenisKbAkseptor.setText("Jenis KB");
        pnlFormAkseptor.add(lblJenisKbAkseptor);

        cmbJenisKbAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        cmbJenisKbAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbJenisKbAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbJenisKbAkseptor.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pil", "Suntik", "IUD", "Implan", "Kondom" }));
        pnlFormAkseptor.add(cmbJenisKbAkseptor);

        lblBpjsAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBpjsAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblBpjsAkseptor.setText("BPJS");
        pnlFormAkseptor.add(lblBpjsAkseptor);

        cmbBpjsAkseptor.setForeground(new java.awt.Color(15, 23, 42));
        cmbBpjsAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbBpjsAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbBpjsAkseptor.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        pnlFormAkseptor.add(cmbBpjsAkseptor);

        lblDiisiOlehAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDiisiOlehAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblDiisiOlehAkseptor.setText("Diisi Oleh");
        pnlFormAkseptor.add(lblDiisiOlehAkseptor);

        txtDiisiOlehAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtDiisiOlehAkseptor.setBackground(new java.awt.Color(241, 245, 249));
        txtDiisiOlehAkseptor.setForeground(new java.awt.Color(100, 116, 139));
        txtDiisiOlehAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        txtDiisiOlehAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiisiOlehAkseptor.setEditable(false);
        pnlFormAkseptor.add(txtDiisiOlehAkseptor);

        lblStatusAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStatusAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        lblStatusAkseptor.setText("Status Data");
        pnlFormAkseptor.add(lblStatusAkseptor);

        txtStatusAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtStatusAkseptor.setBackground(new java.awt.Color(241, 245, 249));
        txtStatusAkseptor.setForeground(new java.awt.Color(100, 116, 139));
        txtStatusAkseptor.setPreferredSize(new java.awt.Dimension(180, 28));
        txtStatusAkseptor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatusAkseptor.setEditable(false);
        pnlFormAkseptor.add(txtStatusAkseptor);

        pnlBawahAkseptor.add(pnlFormAkseptor, java.awt.BorderLayout.CENTER);

        btnSimpanAkseptor.setOpaque(true);
        btnSimpanAkseptor.setBorderPainted(false);
        btnSimpanAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanAkseptor.setFocusPainted(false);
        btnSimpanAkseptor.setToolTipText("Simpan data ke database");
        btnSimpanAkseptor.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanAkseptor.setText("Simpan");
        btnSimpanAkseptor.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanAkseptor.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanAkseptor.addActionListener(this::btnSimpanAkseptorActionPerformed);
        pnlTombolAkseptor.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolAkseptor.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolAkseptor.add(btnSimpanAkseptor);

        btnUbahAkseptor.setOpaque(true);
        btnUbahAkseptor.setBorderPainted(false);
        btnUbahAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahAkseptor.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahAkseptor.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahAkseptor.setFocusPainted(false);
        btnUbahAkseptor.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahAkseptor.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahAkseptor.setText("Ubah");
        btnUbahAkseptor.addActionListener(this::btnUbahAkseptorActionPerformed);
        pnlTombolAkseptor.add(btnUbahAkseptor);

        btnHapusAkseptor.setOpaque(true);
        btnHapusAkseptor.setBorderPainted(false);
        btnHapusAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusAkseptor.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusAkseptor.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusAkseptor.setFocusPainted(false);
        btnHapusAkseptor.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusAkseptor.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusAkseptor.setText("Hapus");
        btnHapusAkseptor.addActionListener(this::btnHapusAkseptorActionPerformed);
        pnlTombolAkseptor.add(btnHapusAkseptor);

        btnFinalisasiAkseptor.setOpaque(true);
        btnFinalisasiAkseptor.setBorderPainted(false);
        btnFinalisasiAkseptor.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnFinalisasiAkseptor.setBackground(new java.awt.Color(30, 64, 175));
        btnFinalisasiAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFinalisasiAkseptor.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalisasiAkseptor.setFocusPainted(false);
        btnFinalisasiAkseptor.setToolTipText("Finalisasi data menjadi permanen (khusus Ketua)");
        btnFinalisasiAkseptor.setPreferredSize(new java.awt.Dimension(114, 32));
        btnFinalisasiAkseptor.setText("Finalisasi");
        btnFinalisasiAkseptor.addActionListener(this::btnFinalisasiAkseptorActionPerformed);
        pnlTombolAkseptor.add(btnFinalisasiAkseptor);

        btnBersihAkseptor.setOpaque(true);
        btnBersihAkseptor.setBorderPainted(true);
        btnBersihAkseptor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihAkseptor.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihAkseptor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihAkseptor.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihAkseptor.setFocusPainted(false);
        btnBersihAkseptor.setToolTipText("Kosongkan semua isian form");
        btnBersihAkseptor.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihAkseptor.setText("Bersih");
        btnBersihAkseptor.addActionListener(this::btnBersihAkseptorActionPerformed);
        pnlTombolAkseptor.add(btnBersihAkseptor);

        pnlBawahAkseptor.add(pnlTombolAkseptor, java.awt.BorderLayout.SOUTH);

        pnlAkseptor.add(pnlBawahAkseptor, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Akseptor KB", null, pnlAkseptor, "");

        pnlBkb.setBackground(new java.awt.Color(244, 247, 251));
        pnlBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlBkb.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariBkb.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariBkb.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblCariBkb.setText("Cari nama:");
        pnlCariBkb.add(lblCariBkb);
        txtCariBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtCariBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtCariBkb.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariBkb.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariBkb.setColumns(24);
        pnlCariBkb.add(txtCariBkb);

        btnCariBkb.setOpaque(true);
        btnCariBkb.setBorderPainted(false);
        btnCariBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariBkb.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariBkb.setBackground(new java.awt.Color(37, 99, 235));
        btnCariBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariBkb.setForeground(new java.awt.Color(255, 255, 255));
        btnCariBkb.setFocusPainted(false);
        btnCariBkb.setToolTipText("Cari data sesuai kata kunci");
        btnCariBkb.setText("Cari");
        btnCariBkb.addActionListener(this::btnCariBkbActionPerformed);
        pnlCariBkb.add(btnCariBkb);

        btnSemuaBkb.setOpaque(true);
        btnSemuaBkb.setBorderPainted(true);
        btnSemuaBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaBkb.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaBkb.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaBkb.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaBkb.setFocusPainted(false);
        btnSemuaBkb.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaBkb.setText("Tampilkan Semua");
        btnSemuaBkb.addActionListener(this::btnSemuaBkbActionPerformed);
        pnlCariBkb.add(btnSemuaBkb);

        pnlBkb.add(pnlCariBkb, java.awt.BorderLayout.NORTH);

        tblBkb.setForeground(new java.awt.Color(15, 23, 42));
        tblBkb.setFillsViewportHeight(true);
        tblBkb.setShowVerticalLines(false);
        tblBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBkb.setGridColor(new java.awt.Color(237, 242, 247));
        tblBkb.setRowHeight(28);
        tblBkb.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblBkb.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblBkb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama", "Jenis Kelamin", "Tanggal Lahir", "Alamat", "Keterangan", "Nama Ayah", "Nama Ibu", "Diisi Oleh", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollBkb.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollBkb.setViewportView(tblBkb);

        pnlBkb.add(scrollBkb, java.awt.BorderLayout.CENTER);

        pnlBawahBkb.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahBkb.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormBkb.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormBkb.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblNamaBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaBkb.setText("Nama");
        pnlFormBkb.add(lblNamaBkb);
        txtNamaBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtNamaBkb);

        lblJenisKelaminBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJenisKelaminBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblJenisKelaminBkb.setText("Jenis Kelamin");
        pnlFormBkb.add(lblJenisKelaminBkb);

        cmbJenisKelaminBkb.setForeground(new java.awt.Color(15, 23, 42));
        cmbJenisKelaminBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbJenisKelaminBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbJenisKelaminBkb.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "L", "P" }));
        pnlFormBkb.add(cmbJenisKelaminBkb);

        lblTanggalLahirBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTanggalLahirBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblTanggalLahirBkb.setText("Tanggal Lahir (yyyy-MM-dd)");
        pnlFormBkb.add(lblTanggalLahirBkb);
        txtTanggalLahirBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtTanggalLahirBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTanggalLahirBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtTanggalLahirBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTanggalLahirBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtTanggalLahirBkb);

        lblAlamatBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblAlamatBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblAlamatBkb.setText("Alamat");
        pnlFormBkb.add(lblAlamatBkb);
        txtAlamatBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtAlamatBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtAlamatBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtAlamatBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtAlamatBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtAlamatBkb);

        lblKeteranganBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblKeteranganBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblKeteranganBkb.setText("Keterangan");
        pnlFormBkb.add(lblKeteranganBkb);
        txtKeteranganBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtKeteranganBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtKeteranganBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtKeteranganBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtKeteranganBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtKeteranganBkb);

        lblNamaAyahBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaAyahBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaAyahBkb.setText("Nama Ayah");
        pnlFormBkb.add(lblNamaAyahBkb);
        txtNamaAyahBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaAyahBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaAyahBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaAyahBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaAyahBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtNamaAyahBkb);

        lblNamaIbuBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaIbuBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaIbuBkb.setText("Nama Ibu");
        pnlFormBkb.add(lblNamaIbuBkb);
        txtNamaIbuBkb.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaIbuBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaIbuBkb.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaIbuBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaIbuBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBkb.add(txtNamaIbuBkb);

        lblDiisiOlehBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDiisiOlehBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblDiisiOlehBkb.setText("Diisi Oleh");
        pnlFormBkb.add(lblDiisiOlehBkb);

        txtDiisiOlehBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtDiisiOlehBkb.setBackground(new java.awt.Color(241, 245, 249));
        txtDiisiOlehBkb.setForeground(new java.awt.Color(100, 116, 139));
        txtDiisiOlehBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtDiisiOlehBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiisiOlehBkb.setEditable(false);
        pnlFormBkb.add(txtDiisiOlehBkb);

        lblStatusBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStatusBkb.setForeground(new java.awt.Color(51, 65, 85));
        lblStatusBkb.setText("Status Data");
        pnlFormBkb.add(lblStatusBkb);

        txtStatusBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtStatusBkb.setBackground(new java.awt.Color(241, 245, 249));
        txtStatusBkb.setForeground(new java.awt.Color(100, 116, 139));
        txtStatusBkb.setPreferredSize(new java.awt.Dimension(180, 28));
        txtStatusBkb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatusBkb.setEditable(false);
        pnlFormBkb.add(txtStatusBkb);

        pnlBawahBkb.add(pnlFormBkb, java.awt.BorderLayout.CENTER);

        btnSimpanBkb.setOpaque(true);
        btnSimpanBkb.setBorderPainted(false);
        btnSimpanBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanBkb.setFocusPainted(false);
        btnSimpanBkb.setToolTipText("Simpan data ke database");
        btnSimpanBkb.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanBkb.setText("Simpan");
        btnSimpanBkb.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanBkb.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanBkb.addActionListener(this::btnSimpanBkbActionPerformed);
        pnlTombolBkb.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolBkb.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolBkb.add(btnSimpanBkb);

        btnUbahBkb.setOpaque(true);
        btnUbahBkb.setBorderPainted(false);
        btnUbahBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahBkb.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahBkb.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahBkb.setFocusPainted(false);
        btnUbahBkb.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahBkb.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahBkb.setText("Ubah");
        btnUbahBkb.addActionListener(this::btnUbahBkbActionPerformed);
        pnlTombolBkb.add(btnUbahBkb);

        btnHapusBkb.setOpaque(true);
        btnHapusBkb.setBorderPainted(false);
        btnHapusBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusBkb.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusBkb.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusBkb.setFocusPainted(false);
        btnHapusBkb.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusBkb.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusBkb.setText("Hapus");
        btnHapusBkb.addActionListener(this::btnHapusBkbActionPerformed);
        pnlTombolBkb.add(btnHapusBkb);

        btnFinalisasiBkb.setOpaque(true);
        btnFinalisasiBkb.setBorderPainted(false);
        btnFinalisasiBkb.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnFinalisasiBkb.setBackground(new java.awt.Color(30, 64, 175));
        btnFinalisasiBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFinalisasiBkb.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalisasiBkb.setFocusPainted(false);
        btnFinalisasiBkb.setToolTipText("Finalisasi data menjadi permanen (khusus Ketua)");
        btnFinalisasiBkb.setPreferredSize(new java.awt.Dimension(114, 32));
        btnFinalisasiBkb.setText("Finalisasi");
        btnFinalisasiBkb.addActionListener(this::btnFinalisasiBkbActionPerformed);
        pnlTombolBkb.add(btnFinalisasiBkb);

        btnBersihBkb.setOpaque(true);
        btnBersihBkb.setBorderPainted(true);
        btnBersihBkb.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihBkb.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihBkb.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihBkb.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihBkb.setFocusPainted(false);
        btnBersihBkb.setToolTipText("Kosongkan semua isian form");
        btnBersihBkb.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihBkb.setText("Bersih");
        btnBersihBkb.addActionListener(this::btnBersihBkbActionPerformed);
        pnlTombolBkb.add(btnBersihBkb);

        pnlBawahBkb.add(pnlTombolBkb, java.awt.BorderLayout.SOUTH);

        pnlBkb.add(pnlBawahBkb, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Sasaran BKB", null, pnlBkb, "");

        pnlBayi.setBackground(new java.awt.Color(244, 247, 251));
        pnlBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlBayi.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariBayi.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariBayi.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblCariBayi.setText("Cari nama:");
        pnlCariBayi.add(lblCariBayi);
        txtCariBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtCariBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtCariBayi.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariBayi.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariBayi.setColumns(24);
        pnlCariBayi.add(txtCariBayi);

        btnCariBayi.setOpaque(true);
        btnCariBayi.setBorderPainted(false);
        btnCariBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariBayi.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariBayi.setBackground(new java.awt.Color(37, 99, 235));
        btnCariBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariBayi.setForeground(new java.awt.Color(255, 255, 255));
        btnCariBayi.setFocusPainted(false);
        btnCariBayi.setToolTipText("Cari data sesuai kata kunci");
        btnCariBayi.setText("Cari");
        btnCariBayi.addActionListener(this::btnCariBayiActionPerformed);
        pnlCariBayi.add(btnCariBayi);

        btnSemuaBayi.setOpaque(true);
        btnSemuaBayi.setBorderPainted(true);
        btnSemuaBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaBayi.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaBayi.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaBayi.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaBayi.setFocusPainted(false);
        btnSemuaBayi.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaBayi.setText("Tampilkan Semua");
        btnSemuaBayi.addActionListener(this::btnSemuaBayiActionPerformed);
        pnlCariBayi.add(btnSemuaBayi);

        pnlBayi.add(pnlCariBayi, java.awt.BorderLayout.NORTH);

        tblBayi.setForeground(new java.awt.Color(15, 23, 42));
        tblBayi.setFillsViewportHeight(true);
        tblBayi.setShowVerticalLines(false);
        tblBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBayi.setGridColor(new java.awt.Color(237, 242, 247));
        tblBayi.setRowHeight(28);
        tblBayi.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblBayi.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblBayi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NIK", "Nama", "Jenis Kelamin", "Tanggal Lahir", "Usia", "Nama Orang Tua", "Alamat", "Diisi Oleh", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollBayi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollBayi.setViewportView(tblBayi);

        pnlBayi.add(scrollBayi, java.awt.BorderLayout.CENTER);

        pnlBawahBayi.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahBayi.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormBayi.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormBayi.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblNikBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNikBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblNikBayi.setText("NIK (16 digit, boleh kosong)");
        pnlFormBayi.add(lblNikBayi);
        txtNikBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtNikBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNikBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtNikBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNikBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBayi.add(txtNikBayi);

        lblNamaBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaBayi.setText("Nama");
        pnlFormBayi.add(lblNamaBayi);
        txtNamaBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBayi.add(txtNamaBayi);

        lblJenisKelaminBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJenisKelaminBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblJenisKelaminBayi.setText("Jenis Kelamin");
        pnlFormBayi.add(lblJenisKelaminBayi);

        cmbJenisKelaminBayi.setForeground(new java.awt.Color(15, 23, 42));
        cmbJenisKelaminBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbJenisKelaminBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbJenisKelaminBayi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "L", "P" }));
        pnlFormBayi.add(cmbJenisKelaminBayi);

        lblTanggalLahirBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTanggalLahirBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblTanggalLahirBayi.setText("Tanggal Lahir (yyyy-MM-dd)");
        pnlFormBayi.add(lblTanggalLahirBayi);
        txtTanggalLahirBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtTanggalLahirBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTanggalLahirBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtTanggalLahirBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTanggalLahirBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBayi.add(txtTanggalLahirBayi);

        lblNamaOrangTuaBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaOrangTuaBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaOrangTuaBayi.setText("Nama Orang Tua");
        pnlFormBayi.add(lblNamaOrangTuaBayi);
        txtNamaOrangTuaBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaOrangTuaBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaOrangTuaBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaOrangTuaBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaOrangTuaBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBayi.add(txtNamaOrangTuaBayi);

        lblAlamatBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblAlamatBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblAlamatBayi.setText("Alamat");
        pnlFormBayi.add(lblAlamatBayi);
        txtAlamatBayi.setBackground(new java.awt.Color(255, 255, 255));
        txtAlamatBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtAlamatBayi.setForeground(new java.awt.Color(15, 23, 42));
        txtAlamatBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtAlamatBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormBayi.add(txtAlamatBayi);

        lblDiisiOlehBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDiisiOlehBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblDiisiOlehBayi.setText("Diisi Oleh");
        pnlFormBayi.add(lblDiisiOlehBayi);

        txtDiisiOlehBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtDiisiOlehBayi.setBackground(new java.awt.Color(241, 245, 249));
        txtDiisiOlehBayi.setForeground(new java.awt.Color(100, 116, 139));
        txtDiisiOlehBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtDiisiOlehBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiisiOlehBayi.setEditable(false);
        pnlFormBayi.add(txtDiisiOlehBayi);

        lblStatusBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStatusBayi.setForeground(new java.awt.Color(51, 65, 85));
        lblStatusBayi.setText("Status Data");
        pnlFormBayi.add(lblStatusBayi);

        txtStatusBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtStatusBayi.setBackground(new java.awt.Color(241, 245, 249));
        txtStatusBayi.setForeground(new java.awt.Color(100, 116, 139));
        txtStatusBayi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtStatusBayi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatusBayi.setEditable(false);
        pnlFormBayi.add(txtStatusBayi);

        pnlBawahBayi.add(pnlFormBayi, java.awt.BorderLayout.CENTER);

        btnSimpanBayi.setOpaque(true);
        btnSimpanBayi.setBorderPainted(false);
        btnSimpanBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanBayi.setFocusPainted(false);
        btnSimpanBayi.setToolTipText("Simpan data ke database");
        btnSimpanBayi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanBayi.setText("Simpan");
        btnSimpanBayi.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanBayi.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanBayi.addActionListener(this::btnSimpanBayiActionPerformed);
        pnlTombolBayi.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolBayi.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolBayi.add(btnSimpanBayi);

        btnUbahBayi.setOpaque(true);
        btnUbahBayi.setBorderPainted(false);
        btnUbahBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahBayi.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahBayi.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahBayi.setFocusPainted(false);
        btnUbahBayi.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahBayi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahBayi.setText("Ubah");
        btnUbahBayi.addActionListener(this::btnUbahBayiActionPerformed);
        pnlTombolBayi.add(btnUbahBayi);

        btnHapusBayi.setOpaque(true);
        btnHapusBayi.setBorderPainted(false);
        btnHapusBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusBayi.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusBayi.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusBayi.setFocusPainted(false);
        btnHapusBayi.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusBayi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusBayi.setText("Hapus");
        btnHapusBayi.addActionListener(this::btnHapusBayiActionPerformed);
        pnlTombolBayi.add(btnHapusBayi);

        btnFinalisasiBayi.setOpaque(true);
        btnFinalisasiBayi.setBorderPainted(false);
        btnFinalisasiBayi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnFinalisasiBayi.setBackground(new java.awt.Color(30, 64, 175));
        btnFinalisasiBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFinalisasiBayi.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalisasiBayi.setFocusPainted(false);
        btnFinalisasiBayi.setToolTipText("Finalisasi data menjadi permanen (khusus Ketua)");
        btnFinalisasiBayi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnFinalisasiBayi.setText("Finalisasi");
        btnFinalisasiBayi.addActionListener(this::btnFinalisasiBayiActionPerformed);
        pnlTombolBayi.add(btnFinalisasiBayi);

        btnBersihBayi.setOpaque(true);
        btnBersihBayi.setBorderPainted(true);
        btnBersihBayi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihBayi.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihBayi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihBayi.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihBayi.setFocusPainted(false);
        btnBersihBayi.setToolTipText("Kosongkan semua isian form");
        btnBersihBayi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihBayi.setText("Bersih");
        btnBersihBayi.addActionListener(this::btnBersihBayiActionPerformed);
        pnlTombolBayi.add(btnBersihBayi);

        pnlBawahBayi.add(pnlTombolBayi, java.awt.BorderLayout.SOUTH);

        pnlBayi.add(pnlBawahBayi, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Bayi Balita", null, pnlBayi, "");

        pnlLansia.setBackground(new java.awt.Color(244, 247, 251));
        pnlLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlLansia.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariLansia.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariLansia.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblCariLansia.setText("Cari nama:");
        pnlCariLansia.add(lblCariLansia);
        txtCariLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtCariLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtCariLansia.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariLansia.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariLansia.setColumns(24);
        pnlCariLansia.add(txtCariLansia);

        btnCariLansia.setOpaque(true);
        btnCariLansia.setBorderPainted(false);
        btnCariLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariLansia.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariLansia.setBackground(new java.awt.Color(37, 99, 235));
        btnCariLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariLansia.setForeground(new java.awt.Color(255, 255, 255));
        btnCariLansia.setFocusPainted(false);
        btnCariLansia.setToolTipText("Cari data sesuai kata kunci");
        btnCariLansia.setText("Cari");
        btnCariLansia.addActionListener(this::btnCariLansiaActionPerformed);
        pnlCariLansia.add(btnCariLansia);

        btnSemuaLansia.setOpaque(true);
        btnSemuaLansia.setBorderPainted(true);
        btnSemuaLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaLansia.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaLansia.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaLansia.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaLansia.setFocusPainted(false);
        btnSemuaLansia.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaLansia.setText("Tampilkan Semua");
        btnSemuaLansia.addActionListener(this::btnSemuaLansiaActionPerformed);
        pnlCariLansia.add(btnSemuaLansia);

        pnlLansia.add(pnlCariLansia, java.awt.BorderLayout.NORTH);

        tblLansia.setForeground(new java.awt.Color(15, 23, 42));
        tblLansia.setFillsViewportHeight(true);
        tblLansia.setShowVerticalLines(false);
        tblLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblLansia.setGridColor(new java.awt.Color(237, 242, 247));
        tblLansia.setRowHeight(28);
        tblLansia.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblLansia.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblLansia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NIK", "Nama", "Jenis Kelamin", "Tempat Lahir", "Tanggal Lahir", "Usia", "Alamat", "Diisi Oleh", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollLansia.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollLansia.setViewportView(tblLansia);

        pnlLansia.add(scrollLansia, java.awt.BorderLayout.CENTER);

        pnlBawahLansia.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahLansia.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormLansia.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormLansia.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblNikLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNikLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblNikLansia.setText("NIK (16 digit, boleh kosong)");
        pnlFormLansia.add(lblNikLansia);
        txtNikLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtNikLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNikLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtNikLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNikLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormLansia.add(txtNikLansia);

        lblNamaLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaLansia.setText("Nama");
        pnlFormLansia.add(lblNamaLansia);
        txtNamaLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormLansia.add(txtNamaLansia);

        lblJenisKelaminLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJenisKelaminLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblJenisKelaminLansia.setText("Jenis Kelamin");
        pnlFormLansia.add(lblJenisKelaminLansia);

        cmbJenisKelaminLansia.setForeground(new java.awt.Color(15, 23, 42));
        cmbJenisKelaminLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbJenisKelaminLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbJenisKelaminLansia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "L", "P" }));
        pnlFormLansia.add(cmbJenisKelaminLansia);

        lblTempatLahirLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTempatLahirLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblTempatLahirLansia.setText("Tempat Lahir");
        pnlFormLansia.add(lblTempatLahirLansia);
        txtTempatLahirLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtTempatLahirLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTempatLahirLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtTempatLahirLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTempatLahirLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormLansia.add(txtTempatLahirLansia);

        lblTanggalLahirLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTanggalLahirLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblTanggalLahirLansia.setText("Tanggal Lahir (yyyy-MM-dd)");
        pnlFormLansia.add(lblTanggalLahirLansia);
        txtTanggalLahirLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtTanggalLahirLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTanggalLahirLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtTanggalLahirLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTanggalLahirLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormLansia.add(txtTanggalLahirLansia);

        lblAlamatLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblAlamatLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblAlamatLansia.setText("Alamat");
        pnlFormLansia.add(lblAlamatLansia);
        txtAlamatLansia.setBackground(new java.awt.Color(255, 255, 255));
        txtAlamatLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtAlamatLansia.setForeground(new java.awt.Color(15, 23, 42));
        txtAlamatLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtAlamatLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormLansia.add(txtAlamatLansia);

        lblDiisiOlehLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDiisiOlehLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblDiisiOlehLansia.setText("Diisi Oleh");
        pnlFormLansia.add(lblDiisiOlehLansia);

        txtDiisiOlehLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtDiisiOlehLansia.setBackground(new java.awt.Color(241, 245, 249));
        txtDiisiOlehLansia.setForeground(new java.awt.Color(100, 116, 139));
        txtDiisiOlehLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtDiisiOlehLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiisiOlehLansia.setEditable(false);
        pnlFormLansia.add(txtDiisiOlehLansia);

        lblStatusLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStatusLansia.setForeground(new java.awt.Color(51, 65, 85));
        lblStatusLansia.setText("Status Data");
        pnlFormLansia.add(lblStatusLansia);

        txtStatusLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtStatusLansia.setBackground(new java.awt.Color(241, 245, 249));
        txtStatusLansia.setForeground(new java.awt.Color(100, 116, 139));
        txtStatusLansia.setPreferredSize(new java.awt.Dimension(180, 28));
        txtStatusLansia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatusLansia.setEditable(false);
        pnlFormLansia.add(txtStatusLansia);

        pnlBawahLansia.add(pnlFormLansia, java.awt.BorderLayout.CENTER);

        btnSimpanLansia.setOpaque(true);
        btnSimpanLansia.setBorderPainted(false);
        btnSimpanLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanLansia.setFocusPainted(false);
        btnSimpanLansia.setToolTipText("Simpan data ke database");
        btnSimpanLansia.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanLansia.setText("Simpan");
        btnSimpanLansia.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanLansia.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanLansia.addActionListener(this::btnSimpanLansiaActionPerformed);
        pnlTombolLansia.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolLansia.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolLansia.add(btnSimpanLansia);

        btnUbahLansia.setOpaque(true);
        btnUbahLansia.setBorderPainted(false);
        btnUbahLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahLansia.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahLansia.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahLansia.setFocusPainted(false);
        btnUbahLansia.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahLansia.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahLansia.setText("Ubah");
        btnUbahLansia.addActionListener(this::btnUbahLansiaActionPerformed);
        pnlTombolLansia.add(btnUbahLansia);

        btnHapusLansia.setOpaque(true);
        btnHapusLansia.setBorderPainted(false);
        btnHapusLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusLansia.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusLansia.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusLansia.setFocusPainted(false);
        btnHapusLansia.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusLansia.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusLansia.setText("Hapus");
        btnHapusLansia.addActionListener(this::btnHapusLansiaActionPerformed);
        pnlTombolLansia.add(btnHapusLansia);

        btnFinalisasiLansia.setOpaque(true);
        btnFinalisasiLansia.setBorderPainted(false);
        btnFinalisasiLansia.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnFinalisasiLansia.setBackground(new java.awt.Color(30, 64, 175));
        btnFinalisasiLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFinalisasiLansia.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalisasiLansia.setFocusPainted(false);
        btnFinalisasiLansia.setToolTipText("Finalisasi data menjadi permanen (khusus Ketua)");
        btnFinalisasiLansia.setPreferredSize(new java.awt.Dimension(114, 32));
        btnFinalisasiLansia.setText("Finalisasi");
        btnFinalisasiLansia.addActionListener(this::btnFinalisasiLansiaActionPerformed);
        pnlTombolLansia.add(btnFinalisasiLansia);

        btnBersihLansia.setOpaque(true);
        btnBersihLansia.setBorderPainted(true);
        btnBersihLansia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihLansia.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihLansia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihLansia.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihLansia.setFocusPainted(false);
        btnBersihLansia.setToolTipText("Kosongkan semua isian form");
        btnBersihLansia.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihLansia.setText("Bersih");
        btnBersihLansia.addActionListener(this::btnBersihLansiaActionPerformed);
        pnlTombolLansia.add(btnBersihLansia);

        pnlBawahLansia.add(pnlTombolLansia, java.awt.BorderLayout.SOUTH);

        pnlLansia.add(pnlBawahLansia, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Data Lansia", null, pnlLansia, "");

        pnlInovasi.setBackground(new java.awt.Color(244, 247, 251));
        pnlInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlInovasi.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariInovasi.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariInovasi.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblCariInovasi.setText("Cari inovasi:");
        pnlCariInovasi.add(lblCariInovasi);
        txtCariInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtCariInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtCariInovasi.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariInovasi.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariInovasi.setColumns(24);
        pnlCariInovasi.add(txtCariInovasi);

        btnCariInovasi.setOpaque(true);
        btnCariInovasi.setBorderPainted(false);
        btnCariInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariInovasi.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariInovasi.setBackground(new java.awt.Color(37, 99, 235));
        btnCariInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariInovasi.setForeground(new java.awt.Color(255, 255, 255));
        btnCariInovasi.setFocusPainted(false);
        btnCariInovasi.setToolTipText("Cari data sesuai kata kunci");
        btnCariInovasi.setText("Cari");
        btnCariInovasi.addActionListener(this::btnCariInovasiActionPerformed);
        pnlCariInovasi.add(btnCariInovasi);

        btnSemuaInovasi.setOpaque(true);
        btnSemuaInovasi.setBorderPainted(true);
        btnSemuaInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaInovasi.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaInovasi.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaInovasi.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaInovasi.setFocusPainted(false);
        btnSemuaInovasi.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaInovasi.setText("Tampilkan Semua");
        btnSemuaInovasi.addActionListener(this::btnSemuaInovasiActionPerformed);
        pnlCariInovasi.add(btnSemuaInovasi);

        pnlInovasi.add(pnlCariInovasi, java.awt.BorderLayout.NORTH);

        tblInovasi.setForeground(new java.awt.Color(15, 23, 42));
        tblInovasi.setFillsViewportHeight(true);
        tblInovasi.setShowVerticalLines(false);
        tblInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblInovasi.setGridColor(new java.awt.Color(237, 242, 247));
        tblInovasi.setRowHeight(28);
        tblInovasi.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblInovasi.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblInovasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Inovasi", "Latar Belakang", "Tujuan", "Kegiatan", "Keterangan", "Diisi Oleh", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollInovasi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollInovasi.setViewportView(tblInovasi);

        pnlInovasi.add(scrollInovasi, java.awt.BorderLayout.CENTER);

        pnlBawahInovasi.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahInovasi.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormInovasi.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormInovasi.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblInovasiInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblInovasiInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblInovasiInovasi.setText("Inovasi");
        pnlFormInovasi.add(lblInovasiInovasi);
        txtInovasiInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtInovasiInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtInovasiInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtInovasiInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtInovasiInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormInovasi.add(txtInovasiInovasi);

        lblLatarBelakangInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblLatarBelakangInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblLatarBelakangInovasi.setText("Latar Belakang");
        pnlFormInovasi.add(lblLatarBelakangInovasi);
        txtLatarBelakangInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtLatarBelakangInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtLatarBelakangInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtLatarBelakangInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtLatarBelakangInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormInovasi.add(txtLatarBelakangInovasi);

        lblTujuanInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTujuanInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblTujuanInovasi.setText("Tujuan");
        pnlFormInovasi.add(lblTujuanInovasi);
        txtTujuanInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtTujuanInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtTujuanInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtTujuanInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtTujuanInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormInovasi.add(txtTujuanInovasi);

        lblKegiatanInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblKegiatanInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblKegiatanInovasi.setText("Kegiatan");
        pnlFormInovasi.add(lblKegiatanInovasi);
        txtKegiatanInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtKegiatanInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtKegiatanInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtKegiatanInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtKegiatanInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormInovasi.add(txtKegiatanInovasi);

        lblKeteranganInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblKeteranganInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblKeteranganInovasi.setText("Keterangan");
        pnlFormInovasi.add(lblKeteranganInovasi);
        txtKeteranganInovasi.setBackground(new java.awt.Color(255, 255, 255));
        txtKeteranganInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtKeteranganInovasi.setForeground(new java.awt.Color(15, 23, 42));
        txtKeteranganInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtKeteranganInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormInovasi.add(txtKeteranganInovasi);

        lblDiisiOlehInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDiisiOlehInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblDiisiOlehInovasi.setText("Diisi Oleh");
        pnlFormInovasi.add(lblDiisiOlehInovasi);

        txtDiisiOlehInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtDiisiOlehInovasi.setBackground(new java.awt.Color(241, 245, 249));
        txtDiisiOlehInovasi.setForeground(new java.awt.Color(100, 116, 139));
        txtDiisiOlehInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtDiisiOlehInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiisiOlehInovasi.setEditable(false);
        pnlFormInovasi.add(txtDiisiOlehInovasi);

        lblStatusInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStatusInovasi.setForeground(new java.awt.Color(51, 65, 85));
        lblStatusInovasi.setText("Status Data");
        pnlFormInovasi.add(lblStatusInovasi);

        txtStatusInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtStatusInovasi.setBackground(new java.awt.Color(241, 245, 249));
        txtStatusInovasi.setForeground(new java.awt.Color(100, 116, 139));
        txtStatusInovasi.setPreferredSize(new java.awt.Dimension(180, 28));
        txtStatusInovasi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatusInovasi.setEditable(false);
        pnlFormInovasi.add(txtStatusInovasi);

        pnlBawahInovasi.add(pnlFormInovasi, java.awt.BorderLayout.CENTER);

        btnSimpanInovasi.setOpaque(true);
        btnSimpanInovasi.setBorderPainted(false);
        btnSimpanInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanInovasi.setFocusPainted(false);
        btnSimpanInovasi.setToolTipText("Simpan data ke database");
        btnSimpanInovasi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanInovasi.setText("Simpan");
        btnSimpanInovasi.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanInovasi.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanInovasi.addActionListener(this::btnSimpanInovasiActionPerformed);
        pnlTombolInovasi.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolInovasi.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolInovasi.add(btnSimpanInovasi);

        btnUbahInovasi.setOpaque(true);
        btnUbahInovasi.setBorderPainted(false);
        btnUbahInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahInovasi.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahInovasi.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahInovasi.setFocusPainted(false);
        btnUbahInovasi.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahInovasi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahInovasi.setText("Ubah");
        btnUbahInovasi.addActionListener(this::btnUbahInovasiActionPerformed);
        pnlTombolInovasi.add(btnUbahInovasi);

        btnHapusInovasi.setOpaque(true);
        btnHapusInovasi.setBorderPainted(false);
        btnHapusInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusInovasi.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusInovasi.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusInovasi.setFocusPainted(false);
        btnHapusInovasi.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusInovasi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusInovasi.setText("Hapus");
        btnHapusInovasi.addActionListener(this::btnHapusInovasiActionPerformed);
        pnlTombolInovasi.add(btnHapusInovasi);

        btnFinalisasiInovasi.setOpaque(true);
        btnFinalisasiInovasi.setBorderPainted(false);
        btnFinalisasiInovasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnFinalisasiInovasi.setBackground(new java.awt.Color(30, 64, 175));
        btnFinalisasiInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFinalisasiInovasi.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalisasiInovasi.setFocusPainted(false);
        btnFinalisasiInovasi.setToolTipText("Finalisasi data menjadi permanen (khusus Ketua)");
        btnFinalisasiInovasi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnFinalisasiInovasi.setText("Finalisasi");
        btnFinalisasiInovasi.addActionListener(this::btnFinalisasiInovasiActionPerformed);
        pnlTombolInovasi.add(btnFinalisasiInovasi);

        btnBersihInovasi.setOpaque(true);
        btnBersihInovasi.setBorderPainted(true);
        btnBersihInovasi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihInovasi.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihInovasi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihInovasi.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihInovasi.setFocusPainted(false);
        btnBersihInovasi.setToolTipText("Kosongkan semua isian form");
        btnBersihInovasi.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihInovasi.setText("Bersih");
        btnBersihInovasi.addActionListener(this::btnBersihInovasiActionPerformed);
        pnlTombolInovasi.add(btnBersihInovasi);

        pnlBawahInovasi.add(pnlTombolInovasi, java.awt.BorderLayout.SOUTH);

        pnlInovasi.add(pnlBawahInovasi, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Data Inovasi", null, pnlInovasi, "");

        pnlPengguna.setBackground(new java.awt.Color(244, 247, 251));
        pnlPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12));
        pnlPengguna.setLayout(new java.awt.BorderLayout(0, 8));

        pnlCariPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        pnlCariPengguna.setBackground(new java.awt.Color(255, 255, 255));
        pnlCariPengguna.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));

        lblCariPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCariPengguna.setForeground(new java.awt.Color(51, 65, 85));
        lblCariPengguna.setText("Cari username:");
        pnlCariPengguna.add(lblCariPengguna);
        txtCariPengguna.setBackground(new java.awt.Color(255, 255, 255));
        txtCariPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtCariPengguna.setForeground(new java.awt.Color(15, 23, 42));
        txtCariPengguna.setPreferredSize(new java.awt.Dimension(240, 28));
        txtCariPengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCariPengguna.setToolTipText("Ketik kata kunci pencarian lalu klik Cari");
        txtCariPengguna.setColumns(24);
        pnlCariPengguna.add(txtCariPengguna);

        btnCariPengguna.setOpaque(true);
        btnCariPengguna.setBorderPainted(false);
        btnCariPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnCariPengguna.setPreferredSize(new java.awt.Dimension(88, 28));
        btnCariPengguna.setBackground(new java.awt.Color(37, 99, 235));
        btnCariPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCariPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnCariPengguna.setFocusPainted(false);
        btnCariPengguna.setToolTipText("Cari data sesuai kata kunci");
        btnCariPengguna.setText("Cari");
        btnCariPengguna.addActionListener(this::btnCariPenggunaActionPerformed);
        pnlCariPengguna.add(btnCariPengguna);

        btnSemuaPengguna.setOpaque(true);
        btnSemuaPengguna.setBorderPainted(true);
        btnSemuaPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnSemuaPengguna.setPreferredSize(new java.awt.Dimension(140, 28));
        btnSemuaPengguna.setBackground(new java.awt.Color(241, 245, 249));
        btnSemuaPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSemuaPengguna.setForeground(new java.awt.Color(51, 65, 85));
        btnSemuaPengguna.setFocusPainted(false);
        btnSemuaPengguna.setToolTipText("Reset pencarian dan tampilkan semua data");
        btnSemuaPengguna.setText("Tampilkan Semua");
        btnSemuaPengguna.addActionListener(this::btnSemuaPenggunaActionPerformed);
        pnlCariPengguna.add(btnSemuaPengguna);

        pnlPengguna.add(pnlCariPengguna, java.awt.BorderLayout.NORTH);

        tblPengguna.setForeground(new java.awt.Color(15, 23, 42));
        tblPengguna.setFillsViewportHeight(true);
        tblPengguna.setShowVerticalLines(false);
        tblPengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblPengguna.setGridColor(new java.awt.Color(237, 242, 247));
        tblPengguna.setRowHeight(28);
        tblPengguna.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblPengguna.setSelectionForeground(new java.awt.Color(15, 41, 74));
        tblPengguna.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Username", "Nama", "Peran"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPengguna.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        scrollPengguna.setViewportView(tblPengguna);

        pnlPengguna.add(scrollPengguna, java.awt.BorderLayout.CENTER);

        pnlBawahPengguna.setBackground(new java.awt.Color(255, 255, 255));
        pnlBawahPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        pnlBawahPengguna.setLayout(new java.awt.BorderLayout(0, 8));

        pnlFormPengguna.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 4, 0));
        pnlFormPengguna.setLayout(new java.awt.GridLayout(0, 4, 12, 6));

        lblNamaPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNamaPengguna.setForeground(new java.awt.Color(51, 65, 85));
        lblNamaPengguna.setText("Nama");
        pnlFormPengguna.add(lblNamaPengguna);
        txtNamaPengguna.setBackground(new java.awt.Color(255, 255, 255));
        txtNamaPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtNamaPengguna.setForeground(new java.awt.Color(15, 23, 42));
        txtNamaPengguna.setPreferredSize(new java.awt.Dimension(180, 28));
        txtNamaPengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormPengguna.add(txtNamaPengguna);

        lblUsernamePengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUsernamePengguna.setForeground(new java.awt.Color(51, 65, 85));
        lblUsernamePengguna.setText("Username");
        pnlFormPengguna.add(lblUsernamePengguna);
        txtUsernamePengguna.setBackground(new java.awt.Color(255, 255, 255));
        txtUsernamePengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtUsernamePengguna.setForeground(new java.awt.Color(15, 23, 42));
        txtUsernamePengguna.setPreferredSize(new java.awt.Dimension(180, 28));
        txtUsernamePengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormPengguna.add(txtUsernamePengguna);

        lblKataSandiPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblKataSandiPengguna.setForeground(new java.awt.Color(51, 65, 85));
        lblKataSandiPengguna.setText("Kata Sandi (kosongkan bila tidak diubah)");
        pnlFormPengguna.add(lblKataSandiPengguna);
        txtKataSandiPengguna.setBackground(new java.awt.Color(255, 255, 255));
        txtKataSandiPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        txtKataSandiPengguna.setForeground(new java.awt.Color(15, 23, 42));
        txtKataSandiPengguna.setPreferredSize(new java.awt.Dimension(180, 28));
        txtKataSandiPengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlFormPengguna.add(txtKataSandiPengguna);

        lblPeranPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPeranPengguna.setForeground(new java.awt.Color(51, 65, 85));
        lblPeranPengguna.setText("Peran");
        pnlFormPengguna.add(lblPeranPengguna);

        cmbPeranPengguna.setForeground(new java.awt.Color(15, 23, 42));
        cmbPeranPengguna.setPreferredSize(new java.awt.Dimension(180, 28));
        cmbPeranPengguna.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbPeranPengguna.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ketua", "Pengurus" }));
        pnlFormPengguna.add(cmbPeranPengguna);

        pnlBawahPengguna.add(pnlFormPengguna, java.awt.BorderLayout.CENTER);

        btnSimpanPengguna.setOpaque(true);
        btnSimpanPengguna.setBorderPainted(false);
        btnSimpanPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnSimpanPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSimpanPengguna.setFocusPainted(false);
        btnSimpanPengguna.setToolTipText("Simpan data ke database");
        btnSimpanPengguna.setPreferredSize(new java.awt.Dimension(114, 32));
        btnSimpanPengguna.setText("Simpan");
        btnSimpanPengguna.setBackground(new java.awt.Color(37, 99, 235));
        btnSimpanPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanPengguna.addActionListener(this::btnSimpanPenggunaActionPerformed);
        pnlTombolPengguna.setBackground(new java.awt.Color(255, 255, 255));
        pnlTombolPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)), javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0)));
        pnlTombolPengguna.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 4));
        pnlTombolPengguna.add(btnSimpanPengguna);

        btnUbahPengguna.setOpaque(true);
        btnUbahPengguna.setBorderPainted(false);
        btnUbahPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnUbahPengguna.setBackground(new java.awt.Color(2, 132, 199));
        btnUbahPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUbahPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahPengguna.setFocusPainted(false);
        btnUbahPengguna.setToolTipText("Ubah data yang dipilih di tabel");
        btnUbahPengguna.setPreferredSize(new java.awt.Dimension(114, 32));
        btnUbahPengguna.setText("Ubah");
        btnUbahPengguna.addActionListener(this::btnUbahPenggunaActionPerformed);
        pnlTombolPengguna.add(btnUbahPengguna);

        btnHapusPengguna.setOpaque(true);
        btnHapusPengguna.setBorderPainted(false);
        btnHapusPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btnHapusPengguna.setBackground(new java.awt.Color(220, 38, 38));
        btnHapusPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHapusPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnHapusPengguna.setFocusPainted(false);
        btnHapusPengguna.setToolTipText("Hapus data yang dipilih di tabel");
        btnHapusPengguna.setPreferredSize(new java.awt.Dimension(114, 32));
        btnHapusPengguna.setText("Hapus");
        btnHapusPengguna.addActionListener(this::btnHapusPenggunaActionPerformed);
        pnlTombolPengguna.add(btnHapusPengguna);

        btnBersihPengguna.setOpaque(true);
        btnBersihPengguna.setBorderPainted(true);
        btnBersihPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(4, 11, 4, 11)));
        btnBersihPengguna.setBackground(new java.awt.Color(241, 245, 249));
        btnBersihPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBersihPengguna.setForeground(new java.awt.Color(51, 65, 85));
        btnBersihPengguna.setFocusPainted(false);
        btnBersihPengguna.setToolTipText("Kosongkan semua isian form");
        btnBersihPengguna.setPreferredSize(new java.awt.Dimension(114, 32));
        btnBersihPengguna.setText("Bersih");
        btnBersihPengguna.addActionListener(this::btnBersihPenggunaActionPerformed);
        pnlTombolPengguna.add(btnBersihPengguna);

        pnlBawahPengguna.add(pnlTombolPengguna, java.awt.BorderLayout.SOUTH);

        pnlPengguna.add(pnlBawahPengguna, java.awt.BorderLayout.SOUTH);

        tabbedPane.addTab("Kelola Pengguna", null, pnlPengguna, "");

        getContentPane().add(tabbedPane, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihAkseptor;
    private javax.swing.JButton btnBersihBayi;
    private javax.swing.JButton btnBersihBkb;
    private javax.swing.JButton btnBersihInovasi;
    private javax.swing.JButton btnBersihLansia;
    private javax.swing.JButton btnBersihPengguna;
    private javax.swing.JButton btnCariAkseptor;
    private javax.swing.JButton btnCariBayi;
    private javax.swing.JButton btnCariBkb;
    private javax.swing.JButton btnCariInovasi;
    private javax.swing.JButton btnCariLansia;
    private javax.swing.JButton btnCariPengguna;
    private javax.swing.JButton btnFinalisasiAkseptor;
    private javax.swing.JButton btnFinalisasiBayi;
    private javax.swing.JButton btnFinalisasiBkb;
    private javax.swing.JButton btnFinalisasiInovasi;
    private javax.swing.JButton btnFinalisasiLansia;
    private javax.swing.JButton btnHapusAkseptor;
    private javax.swing.JButton btnHapusBayi;
    private javax.swing.JButton btnHapusBkb;
    private javax.swing.JButton btnHapusInovasi;
    private javax.swing.JButton btnHapusLansia;
    private javax.swing.JButton btnHapusPengguna;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSemuaAkseptor;
    private javax.swing.JButton btnSemuaBayi;
    private javax.swing.JButton btnSemuaBkb;
    private javax.swing.JButton btnSemuaInovasi;
    private javax.swing.JButton btnSemuaLansia;
    private javax.swing.JButton btnSemuaPengguna;
    private javax.swing.JButton btnSimpanAkseptor;
    private javax.swing.JButton btnSimpanBayi;
    private javax.swing.JButton btnSimpanBkb;
    private javax.swing.JButton btnSimpanInovasi;
    private javax.swing.JButton btnSimpanLansia;
    private javax.swing.JButton btnSimpanPengguna;
    private javax.swing.JButton btnUbahAkseptor;
    private javax.swing.JButton btnUbahBayi;
    private javax.swing.JButton btnUbahBkb;
    private javax.swing.JButton btnUbahInovasi;
    private javax.swing.JButton btnUbahLansia;
    private javax.swing.JButton btnUbahPengguna;
    private javax.swing.JComboBox cmbBpjsAkseptor;
    private javax.swing.JComboBox cmbJenisKbAkseptor;
    private javax.swing.JComboBox cmbJenisKelaminAkseptor;
    private javax.swing.JComboBox cmbJenisKelaminBayi;
    private javax.swing.JComboBox cmbJenisKelaminBkb;
    private javax.swing.JComboBox cmbJenisKelaminLansia;
    private javax.swing.JComboBox cmbPeranPengguna;
    private javax.swing.JLabel lblAlamatBayi;
    private javax.swing.JLabel lblAlamatBkb;
    private javax.swing.JLabel lblAlamatLansia;
    private javax.swing.JLabel lblBpjsAkseptor;
    private javax.swing.JLabel lblCariAkseptor;
    private javax.swing.JLabel lblCariBayi;
    private javax.swing.JLabel lblCariBkb;
    private javax.swing.JLabel lblCariInovasi;
    private javax.swing.JLabel lblCariLansia;
    private javax.swing.JLabel lblCariPengguna;
    private javax.swing.JLabel lblDiisiOlehAkseptor;
    private javax.swing.JLabel lblDiisiOlehBayi;
    private javax.swing.JLabel lblDiisiOlehBkb;
    private javax.swing.JLabel lblDiisiOlehInovasi;
    private javax.swing.JLabel lblDiisiOlehLansia;
    private javax.swing.JLabel lblInovasiInovasi;
    private javax.swing.JLabel lblJenisKbAkseptor;
    private javax.swing.JLabel lblJenisKelaminAkseptor;
    private javax.swing.JLabel lblJenisKelaminBayi;
    private javax.swing.JLabel lblJenisKelaminBkb;
    private javax.swing.JLabel lblJenisKelaminLansia;
    private javax.swing.JLabel lblJmlAkseptor;
    private javax.swing.JLabel lblJmlBayi;
    private javax.swing.JLabel lblJmlBkb;
    private javax.swing.JLabel lblJmlInovasi;
    private javax.swing.JLabel lblJmlLansia;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKataSandiPengguna;
    private javax.swing.JLabel lblKegiatanInovasi;
    private javax.swing.JLabel lblKeteranganBkb;
    private javax.swing.JLabel lblKeteranganInovasi;
    private javax.swing.JLabel lblLatarBelakangInovasi;
    private javax.swing.JLabel lblMenunggu;
    private javax.swing.JLabel lblNamaAkseptor;
    private javax.swing.JLabel lblNamaAyahBkb;
    private javax.swing.JLabel lblNamaBayi;
    private javax.swing.JLabel lblNamaBkb;
    private javax.swing.JLabel lblNamaIbuBkb;
    private javax.swing.JLabel lblNamaLansia;
    private javax.swing.JLabel lblNamaOrangTuaBayi;
    private javax.swing.JLabel lblNamaPengguna;
    private javax.swing.JLabel lblNikBayi;
    private javax.swing.JLabel lblNikLansia;
    private javax.swing.JLabel lblPeranPengguna;
    private javax.swing.JLabel lblRingkasanJudul;
    private javax.swing.JLabel lblStatusAkseptor;
    private javax.swing.JLabel lblStatusBayi;
    private javax.swing.JLabel lblStatusBkb;
    private javax.swing.JLabel lblStatusInovasi;
    private javax.swing.JLabel lblStatusLansia;
    private javax.swing.JLabel lblSubJudul;
    private javax.swing.JLabel lblTahunLahirAkseptor;
    private javax.swing.JLabel lblTanggalLahirBayi;
    private javax.swing.JLabel lblTanggalLahirBkb;
    private javax.swing.JLabel lblTanggalLahirLansia;
    private javax.swing.JLabel lblTempatLahirLansia;
    private javax.swing.JLabel lblTujuanInovasi;
    private javax.swing.JLabel lblUsernamePengguna;
    private javax.swing.JPanel pnlAkseptor;
    private javax.swing.JPanel pnlBawahAkseptor;
    private javax.swing.JPanel pnlBawahBayi;
    private javax.swing.JPanel pnlBawahBkb;
    private javax.swing.JPanel pnlBawahInovasi;
    private javax.swing.JPanel pnlBawahLansia;
    private javax.swing.JPanel pnlBawahPengguna;
    private javax.swing.JPanel pnlBayi;
    private javax.swing.JPanel pnlBeranda;
    private javax.swing.JPanel pnlBkb;
    private javax.swing.JPanel pnlCariAkseptor;
    private javax.swing.JPanel pnlCariBayi;
    private javax.swing.JPanel pnlCariBkb;
    private javax.swing.JPanel pnlCariInovasi;
    private javax.swing.JPanel pnlCariLansia;
    private javax.swing.JPanel pnlCariPengguna;
    private javax.swing.JPanel pnlFormAkseptor;
    private javax.swing.JPanel pnlFormBayi;
    private javax.swing.JPanel pnlFormBkb;
    private javax.swing.JPanel pnlFormInovasi;
    private javax.swing.JPanel pnlFormLansia;
    private javax.swing.JPanel pnlFormPengguna;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInovasi;
    private javax.swing.JPanel pnlJudulTeks;
    private javax.swing.JPanel pnlLansia;
    private javax.swing.JPanel pnlPengguna;
    private javax.swing.JPanel pnlRingkasan;
    private javax.swing.JPanel pnlTombolAkseptor;
    private javax.swing.JPanel pnlTombolBayi;
    private javax.swing.JPanel pnlTombolBkb;
    private javax.swing.JPanel pnlTombolInovasi;
    private javax.swing.JPanel pnlTombolLansia;
    private javax.swing.JPanel pnlTombolPengguna;
    private javax.swing.JScrollPane scrollAkseptor;
    private javax.swing.JScrollPane scrollBayi;
    private javax.swing.JScrollPane scrollBkb;
    private javax.swing.JScrollPane scrollInovasi;
    private javax.swing.JScrollPane scrollLansia;
    private javax.swing.JScrollPane scrollPengguna;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTable tblAkseptor;
    private javax.swing.JTable tblBayi;
    private javax.swing.JTable tblBkb;
    private javax.swing.JTable tblInovasi;
    private javax.swing.JTable tblLansia;
    private javax.swing.JTable tblPengguna;
    private javax.swing.JTextField txtAlamatBayi;
    private javax.swing.JTextField txtAlamatBkb;
    private javax.swing.JTextField txtAlamatLansia;
    private javax.swing.JTextField txtCariAkseptor;
    private javax.swing.JTextField txtCariBayi;
    private javax.swing.JTextField txtCariBkb;
    private javax.swing.JTextField txtCariInovasi;
    private javax.swing.JTextField txtCariLansia;
    private javax.swing.JTextField txtCariPengguna;
    private javax.swing.JTextField txtDiisiOlehAkseptor;
    private javax.swing.JTextField txtDiisiOlehBayi;
    private javax.swing.JTextField txtDiisiOlehBkb;
    private javax.swing.JTextField txtDiisiOlehInovasi;
    private javax.swing.JTextField txtDiisiOlehLansia;
    private javax.swing.JTextField txtInovasiInovasi;
    private javax.swing.JPasswordField txtKataSandiPengguna;
    private javax.swing.JTextField txtKegiatanInovasi;
    private javax.swing.JTextField txtKeteranganBkb;
    private javax.swing.JTextField txtKeteranganInovasi;
    private javax.swing.JTextField txtLatarBelakangInovasi;
    private javax.swing.JTextField txtNamaAkseptor;
    private javax.swing.JTextField txtNamaAyahBkb;
    private javax.swing.JTextField txtNamaBayi;
    private javax.swing.JTextField txtNamaBkb;
    private javax.swing.JTextField txtNamaIbuBkb;
    private javax.swing.JTextField txtNamaLansia;
    private javax.swing.JTextField txtNamaOrangTuaBayi;
    private javax.swing.JTextField txtNamaPengguna;
    private javax.swing.JTextField txtNikBayi;
    private javax.swing.JTextField txtNikLansia;
    private javax.swing.JTextField txtStatusAkseptor;
    private javax.swing.JTextField txtStatusBayi;
    private javax.swing.JTextField txtStatusBkb;
    private javax.swing.JTextField txtStatusInovasi;
    private javax.swing.JTextField txtStatusLansia;
    private javax.swing.JTextField txtTahunLahirAkseptor;
    private javax.swing.JTextField txtTanggalLahirBayi;
    private javax.swing.JTextField txtTanggalLahirBkb;
    private javax.swing.JTextField txtTanggalLahirLansia;
    private javax.swing.JTextField txtTempatLahirLansia;
    private javax.swing.JTextField txtTujuanInovasi;
    private javax.swing.JTextField txtUsernamePengguna;
    // End of variables declaration//GEN-END:variables
}
