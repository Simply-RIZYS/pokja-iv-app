package com.mycompany.pokjaiv.model;

/** Tabel sasaran_akseptor_kb (Tabel 5b pada laporan Tahap 1). */
public class AkseptorKB {
    private int id;
    private String nama;
    private String jenisKelamin; // L atau P
    private int tahunLahir;      // 4 digit
    private String jenisKb;      // Pil, Suntik, IUD, Implan, Kondom
    private String bpjs;         // Ya atau Tidak
    private String statusData;   // Sementara atau Final
    private int dibuatOleh;      // id_pengguna

    public AkseptorKB(int id, String nama, String jenisKelamin, int tahunLahir,
                      String jenisKb, String bpjs, String statusData, int dibuatOleh) {
        this.id = id;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.tahunLahir = tahunLahir;
        this.jenisKb = jenisKb;
        this.bpjs = bpjs;
        this.statusData = statusData;
        this.dibuatOleh = dibuatOleh;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getJenisKelamin() { return jenisKelamin; }
    public int getTahunLahir() { return tahunLahir; }
    public String getJenisKb() { return jenisKb; }
    public String getBpjs() { return bpjs; }
    public String getStatusData() { return statusData; }
    public int getDibuatOleh() { return dibuatOleh; }

    public void setNama(String nama) { this.nama = nama; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public void setTahunLahir(int tahunLahir) { this.tahunLahir = tahunLahir; }
    public void setJenisKb(String jenisKb) { this.jenisKb = jenisKb; }
    public void setBpjs(String bpjs) { this.bpjs = bpjs; }
    public void setStatusData(String statusData) { this.statusData = statusData; }
}
