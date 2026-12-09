package com.mycompany.pokjaiv.model;

/** Tabel sasaran_bkb (Tabel 5c pada laporan Tahap 1). */
public class SasaranBKB {
    private int id;
    private String nama;
    private String jenisKelamin; // L atau P
    private String tanggalLahir; // yyyy-MM-dd
    private String alamat;
    private String keterangan;
    private String namaAyah;
    private String namaIbu;
    private String statusData;   // Sementara atau Final
    private int dibuatOleh;      // id_pengguna

    public SasaranBKB(int id, String nama, String jenisKelamin, String tanggalLahir,
                      String alamat, String keterangan, String namaAyah, String namaIbu,
                      String statusData, int dibuatOleh) {
        this.id = id;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.tanggalLahir = tanggalLahir;
        this.alamat = alamat;
        this.keterangan = keterangan;
        this.namaAyah = namaAyah;
        this.namaIbu = namaIbu;
        this.statusData = statusData;
        this.dibuatOleh = dibuatOleh;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getJenisKelamin() { return jenisKelamin; }
    public String getTanggalLahir() { return tanggalLahir; }
    public String getAlamat() { return alamat; }
    public String getKeterangan() { return keterangan; }
    public String getNamaAyah() { return namaAyah; }
    public String getNamaIbu() { return namaIbu; }
    public String getStatusData() { return statusData; }
    public int getDibuatOleh() { return dibuatOleh; }

    public void setNama(String nama) { this.nama = nama; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public void setTanggalLahir(String tanggalLahir) { this.tanggalLahir = tanggalLahir; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public void setNamaAyah(String namaAyah) { this.namaAyah = namaAyah; }
    public void setNamaIbu(String namaIbu) { this.namaIbu = namaIbu; }
    public void setStatusData(String statusData) { this.statusData = statusData; }
}
