package com.mycompany.pokjaiv.model;

/**
 * Tabel pengguna (Tabel 5a pada laporan Tahap 1).
 * peran hanya "Ketua" atau "Pengurus".
 */
public class Pengguna {
    private int idPengguna;
    private String username;
    private String passwordHash;
    private String nama;
    private String peran;

    public Pengguna(int idPengguna, String username, String passwordHash,
                    String nama, String peran) {
        this.idPengguna = idPengguna;
        this.username = username;
        this.passwordHash = passwordHash;
        this.nama = nama;
        this.peran = peran;
    }

    public int getIdPengguna() { return idPengguna; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getNama() { return nama; }
    public String getPeran() { return peran; }

    public void setUsername(String username) { this.username = username; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public void setNama(String nama) { this.nama = nama; }
    public void setPeran(String peran) { this.peran = peran; }

    public boolean isKetua() { return "Ketua".equals(peran); }
}
