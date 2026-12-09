package com.mycompany.pokjaiv.model;

/** Tabel data_inovasi (Tabel 5f pada laporan Tahap 1). */
public class Inovasi {
    private int id;
    private String inovasi;
    private String latarBelakang;
    private String tujuan;
    private String kegiatan;
    private String keterangan;
    private String statusData; // Sementara atau Final
    private int dibuatOleh;    // id_pengguna

    public Inovasi(int id, String inovasi, String latarBelakang, String tujuan,
                   String kegiatan, String keterangan, String statusData, int dibuatOleh) {
        this.id = id;
        this.inovasi = inovasi;
        this.latarBelakang = latarBelakang;
        this.tujuan = tujuan;
        this.kegiatan = kegiatan;
        this.keterangan = keterangan;
        this.statusData = statusData;
        this.dibuatOleh = dibuatOleh;
    }

    public int getId() { return id; }
    public String getInovasi() { return inovasi; }
    public String getLatarBelakang() { return latarBelakang; }
    public String getTujuan() { return tujuan; }
    public String getKegiatan() { return kegiatan; }
    public String getKeterangan() { return keterangan; }
    public String getStatusData() { return statusData; }
    public int getDibuatOleh() { return dibuatOleh; }

    public void setInovasi(String inovasi) { this.inovasi = inovasi; }
    public void setLatarBelakang(String latarBelakang) { this.latarBelakang = latarBelakang; }
    public void setTujuan(String tujuan) { this.tujuan = tujuan; }
    public void setKegiatan(String kegiatan) { this.kegiatan = kegiatan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public void setStatusData(String statusData) { this.statusData = statusData; }
}
