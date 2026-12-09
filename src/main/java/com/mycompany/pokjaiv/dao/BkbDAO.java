package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.model.SasaranBKB;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BkbDAO extends BaseDAO {

    public List<SasaranBKB> semua() {
        return query("SELECT * FROM sasaran_bkb ORDER BY id_bkb", BkbDAO::map);
    }

    public SasaranBKB cari(int id) {
        return first(query("SELECT * FROM sasaran_bkb WHERE id_bkb = ?", BkbDAO::map, id));
    }

    public void tambah(String nama, String jk, String tanggalLahir, String alamat,
                       String keterangan, String namaAyah, String namaIbu, int dibuatOleh) {
        execute("INSERT INTO sasaran_bkb "
                + "(nama, jenis_kelamin, tanggal_lahir, alamat, keterangan, nama_ayah, "
                + "nama_ibu, status_data, dibuat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                nama, jk, tanggalLahir, alamat, keterangan, namaAyah, namaIbu,
                SEMENTARA, dibuatOleh);
    }

    public void ubah(int id, String nama, String jk, String tanggalLahir,
                     String alamat, String keterangan, String namaAyah, String namaIbu) {
        execute("UPDATE sasaran_bkb SET nama = ?, jenis_kelamin = ?, tanggal_lahir = ?, "
                + "alamat = ?, keterangan = ?, nama_ayah = ?, nama_ibu = ? "
                + "WHERE id_bkb = ? AND status_data = ?",
                nama, jk, tanggalLahir, alamat, keterangan, namaAyah, namaIbu, id, SEMENTARA);
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM sasaran_bkb WHERE id_bkb = ?", id) > 0;
    }

    private static SasaranBKB map(ResultSet rs) throws SQLException {
        return new SasaranBKB(rs.getInt("id_bkb"), rs.getString("nama"),
                rs.getString("jenis_kelamin"), rs.getString("tanggal_lahir"),
                rs.getString("alamat"), rs.getString("keterangan"),
                rs.getString("nama_ayah"), rs.getString("nama_ibu"),
                rs.getString("status_data"), rs.getInt("dibuat_oleh"));
    }
}
