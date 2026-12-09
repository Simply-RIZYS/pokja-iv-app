package com.mycompany.pokjaiv.model;

/**
 * Tabel data_lansia (Tabel 5e pada laporan Tahap 1).
 * Usia TIDAK disimpan (lihat 3.2 laporan): dihitung dari tanggal_lahir.
 * tempat_lahir berasal dari kolom Tempat pada buku (asumsi tempat lahir).
 */
public class Lansia {
    private int id;
    private String nik;          // 16 digit, boleh kosong
    private String nama;
    private String jenisKelamin; // L atau P
    private String tempatLahir;
    private String tanggalLahir; // yyyy-MM-dd
    private String alamat;
    private String statusData;   // Sementara atau Final
    private int dibuatOleh;      // id_pengguna

    public Lansia(int id, String nik, String nama, String jenisKelamin,
                  String tempatLahir, String tanggalLahir, String alamat,
                  String statusData, int dibuatOleh) {
        this.id = id;
        this.nik = nik;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.tempatLahir = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.alamat = alamat;
        this.statusData = statusData;
        this.dibuatOleh = dibuatOleh;
    }

    public int getId() { return id; }
    public String getNik() { return nik; }
    public String getNama() { return nama; }
    public String getJenisKelamin() { return jenisKelamin; }
    public String getTempatLahir() { return tempatLahir; }
    public String getTanggalLahir() { return tanggalLahir; }
    public String getAlamat() { return alamat; }
    public String getStatusData() { return statusData; }
    public int getDibuatOleh() { return dibuatOleh; }

    public void setNik(String nik) { this.nik = nik; }
    public void setNama(String nama) { this.nama = nama; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public void setTempatLahir(String tempatLahir) { this.tempatLahir = tempatLahir; }
    public void setTanggalLahir(String tanggalLahir) { this.tanggalLahir = tanggalLahir; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setStatusData(String statusData) { this.statusData = statusData; }
}
