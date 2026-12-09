package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.model.Lansia;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LansiaDAO extends BaseDAO {

    public List<Lansia> semua() {
        return query("SELECT * FROM data_lansia ORDER BY id_lansia", LansiaDAO::map);
    }

    public Lansia cari(int id) {
        return first(query("SELECT * FROM data_lansia WHERE id_lansia = ?",
                LansiaDAO::map, id));
    }

    public void tambah(String nik, String nama, String jk, String tempatLahir,
                       String tanggalLahir, String alamat, int dibuatOleh) {
        execute("INSERT INTO data_lansia "
                + "(nik, nama, jenis_kelamin, tempat_lahir, tanggal_lahir, alamat, "
                + "status_data, dibuat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                nullable(nik), nama, jk, tempatLahir, tanggalLahir, alamat,
                SEMENTARA, dibuatOleh);
    }

    public void ubah(int id, String nik, String nama, String jk,
                     String tempatLahir, String tanggalLahir, String alamat) {
        execute("UPDATE data_lansia SET nik = ?, nama = ?, jenis_kelamin = ?, "
                + "tempat_lahir = ?, tanggal_lahir = ?, alamat = ? "
                + "WHERE id_lansia = ? AND status_data = ?",
                nullable(nik), nama, jk, tempatLahir, tanggalLahir, alamat, id, SEMENTARA);
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM data_lansia WHERE id_lansia = ?", id) > 0;
    }

    private static Lansia map(ResultSet rs) throws SQLException {
        return new Lansia(rs.getInt("id_lansia"), rs.getString("nik"),
                rs.getString("nama"), rs.getString("jenis_kelamin"),
                rs.getString("tempat_lahir"), rs.getString("tanggal_lahir"),
                rs.getString("alamat"), rs.getString("status_data"),
                rs.getInt("dibuat_oleh"));
    }
}
