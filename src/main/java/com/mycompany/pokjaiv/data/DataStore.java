package com.mycompany.pokjaiv.data;

import com.mycompany.pokjaiv.dao.AkseptorDAO;
import com.mycompany.pokjaiv.dao.BayiDAO;
import com.mycompany.pokjaiv.dao.BkbDAO;
import com.mycompany.pokjaiv.dao.FinalisasiDAO;
import com.mycompany.pokjaiv.dao.InovasiDAO;
import com.mycompany.pokjaiv.dao.LansiaDAO;
import com.mycompany.pokjaiv.dao.PenggunaDAO;
import com.mycompany.pokjaiv.model.AkseptorKB;
import com.mycompany.pokjaiv.model.BayiBalita;
import com.mycompany.pokjaiv.model.Inovasi;
import com.mycompany.pokjaiv.model.Lansia;
import com.mycompany.pokjaiv.model.Pengguna;
import com.mycompany.pokjaiv.model.SasaranBKB;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Facade akses data yang mendelegasikan seluruh operasi database ke layer DAO
 * (arsitektur Model-DAO-View).
 */
public class DataStore {

    public static final String SEMENTARA = "Sementara";
    public static final String FINAL = "Final";

    private static DataStore instance;

    private final PenggunaDAO penggunaDAO = new PenggunaDAO();
    private final AkseptorDAO akseptorDAO = new AkseptorDAO();
    private final BkbDAO bkbDAO = new BkbDAO();
    private final BayiDAO bayiDAO = new BayiDAO();
    private final LansiaDAO lansiaDAO = new LansiaDAO();
    private final InovasiDAO inovasiDAO = new InovasiDAO();
    private final FinalisasiDAO finalisasiDAO = new FinalisasiDAO();

    private String penggunaAktif = "Ketua";

    private DataStore() {
        DatabaseSetup.initialize();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    // ---------- login ----------
    public Pengguna login(String username, String password) {
        Pengguna pengguna = penggunaDAO.login(username, password);
        if (pengguna != null) {
            penggunaAktif = pengguna.getUsername();
        }
        return pengguna;
    }

    public String namaPengguna(int idPengguna) {
        return penggunaDAO.namaPengguna(idPengguna);
    }

    // ---------- pengguna ----------
    public List<Pengguna> semuaPengguna() { return penggunaDAO.semua(); }
    public Pengguna cariPengguna(int id) { return penggunaDAO.cari(id); }

    public boolean tambahPengguna(String username, String password,
                                  String nama, String peran) {
        return penggunaDAO.tambah(username, password, nama, peran);
    }

    public boolean ubahPengguna(int id, String username, String password,
                                String nama, String peran) {
        return penggunaDAO.ubah(id, username, password, nama, peran);
    }

    public boolean hapusPengguna(int id) { return penggunaDAO.hapus(id); }

    // ---------- akseptor KB ----------
    public List<AkseptorKB> semuaAkseptor() { return akseptorDAO.semua(); }
    public AkseptorKB cariAkseptor(int id) { return akseptorDAO.cari(id); }

    public void tambahAkseptor(String nama, String jk, int tahunLahir,
                               String jenisKb, String bpjs, int dibuatOleh) {
        akseptorDAO.tambah(nama, jk, tahunLahir, jenisKb, bpjs, dibuatOleh);
    }

    public void ubahAkseptor(int id, String nama, String jk, int tahunLahir,
                             String jenisKb, String bpjs) {
        akseptorDAO.ubah(id, nama, jk, tahunLahir, jenisKb, bpjs);
    }

    public boolean hapusAkseptor(int id) { return akseptorDAO.hapus(id); }

    public boolean finalisasiAkseptor(int id) {
        return finalisasiDAO.finalisasi("sasaran_akseptor_kb", "id_akseptor",
                "Akseptor KB", id, penggunaAktif);
    }

    // ---------- sasaran BKB ----------
    public List<SasaranBKB> semuaBkb() { return bkbDAO.semua(); }
    public SasaranBKB cariBkb(int id) { return bkbDAO.cari(id); }

    public void tambahBkb(String nama, String jk, String tanggalLahir, String alamat,
                          String keterangan, String namaAyah, String namaIbu,
                          int dibuatOleh) {
        bkbDAO.tambah(nama, jk, tanggalLahir, alamat, keterangan, namaAyah, namaIbu, dibuatOleh);
    }

    public void ubahBkb(int id, String nama, String jk, String tanggalLahir,
                        String alamat, String keterangan, String namaAyah,
                        String namaIbu) {
        bkbDAO.ubah(id, nama, jk, tanggalLahir, alamat, keterangan, namaAyah, namaIbu);
    }

    public boolean hapusBkb(int id) { return bkbDAO.hapus(id); }

    public boolean finalisasiBkb(int id) {
        return finalisasiDAO.finalisasi("sasaran_bkb", "id_bkb",
                "Sasaran BKB", id, penggunaAktif);
    }

    // ---------- bayi balita ----------
    public List<BayiBalita> semuaBayi() { return bayiDAO.semua(); }
    public BayiBalita cariBayi(int id) { return bayiDAO.cari(id); }

    public void tambahBayi(String nik, String nama, String jk, String tanggalLahir,
                           String namaOrangTua, String alamat, int dibuatOleh) {
        bayiDAO.tambah(nik, nama, jk, tanggalLahir, namaOrangTua, alamat, dibuatOleh);
    }

    public void ubahBayi(int id, String nik, String nama, String jk,
                         String tanggalLahir, String namaOrangTua, String alamat) {
        bayiDAO.ubah(id, nik, nama, jk, tanggalLahir, namaOrangTua, alamat);
    }

    public boolean hapusBayi(int id) { return bayiDAO.hapus(id); }

    public boolean finalisasiBayi(int id) {
        return finalisasiDAO.finalisasi("sasaran_bayi_balita_posyandu", "id_balita",
                "Bayi Balita", id, penggunaAktif);
    }

    // ---------- lansia ----------
    public List<Lansia> semuaLansia() { return lansiaDAO.semua(); }
    public Lansia cariLansia(int id) { return lansiaDAO.cari(id); }

    public void tambahLansia(String nik, String nama, String jk, String tempatLahir,
                             String tanggalLahir, String alamat, int dibuatOleh) {
        lansiaDAO.tambah(nik, nama, jk, tempatLahir, tanggalLahir, alamat, dibuatOleh);
    }

    public void ubahLansia(int id, String nik, String nama, String jk,
                           String tempatLahir, String tanggalLahir, String alamat) {
        lansiaDAO.ubah(id, nik, nama, jk, tempatLahir, tanggalLahir, alamat);
    }

    public boolean hapusLansia(int id) { return lansiaDAO.hapus(id); }

    public boolean finalisasiLansia(int id) {
        return finalisasiDAO.finalisasi("data_lansia", "id_lansia",
                "Data Lansia", id, penggunaAktif);
    }

    // ---------- inovasi ----------
    public List<Inovasi> semuaInovasi() { return inovasiDAO.semua(); }
    public Inovasi cariInovasi(int id) { return inovasiDAO.cari(id); }

    public void tambahInovasi(String inovasiNama, String latarBelakang, String tujuan,
                              String kegiatan, String keterangan, int dibuatOleh) {
        inovasiDAO.tambah(inovasiNama, latarBelakang, tujuan, kegiatan, keterangan, dibuatOleh);
    }

    public void ubahInovasi(int id, String inovasiNama, String latarBelakang,
                            String tujuan, String kegiatan, String keterangan) {
        inovasiDAO.ubah(id, inovasiNama, latarBelakang, tujuan, kegiatan, keterangan);
    }

    public boolean hapusInovasi(int id) { return inovasiDAO.hapus(id); }

    public boolean finalisasiInovasi(int id) {
        return finalisasiDAO.finalisasi("data_inovasi", "id_inovasi",
                "Data Inovasi", id, penggunaAktif);
    }

    // ---------- hitung ----------
    public int jumlahSementara() {
        return finalisasiDAO.jumlahSementara();
    }

    // ---------- validasi ----------
    /** NIK boleh kosong, tetapi kalau diisi harus tepat 16 digit angka. */
    public static boolean nikValid(String nik) {
        if (nik == null || nik.isEmpty()) {
            return true;
        }
        if (nik.length() != 16) {
            return false;
        }
        for (char c : nik.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /** Tahun lahir harus 4 digit angka. */
    public static boolean tahunValid(String tahun) {
        if (tahun == null || tahun.length() != 4) {
            return false;
        }
        for (char c : tahun.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /** Tanggal harus format yyyy-MM-dd dan merupakan tanggal yang benar. */
    public static boolean tanggalValid(String tanggal) {
        try {
            LocalDate.parse(tanggal, DateTimeFormatter.ISO_LOCAL_DATE);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /** Usia dihitung dari tanggal lahir dan tidak disimpan di database. */
    public static int hitungUsia(String tanggalLahir) {
        try {
            LocalDate lahir = LocalDate.parse(tanggalLahir, DateTimeFormatter.ISO_LOCAL_DATE);
            return Period.between(lahir, LocalDate.now()).getYears();
        } catch (DateTimeParseException e) {
            return -1;
        }
    }
}
