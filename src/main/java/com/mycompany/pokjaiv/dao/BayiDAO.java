package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.model.BayiBalita;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BayiDAO extends BaseDAO {

    public List<BayiBalita> semua() {
        return query("SELECT * FROM sasaran_bayi_balita_posyandu ORDER BY id_balita",
                BayiDAO::map);
    }

    public BayiBalita cari(int id) {
        return first(query("SELECT * FROM sasaran_bayi_balita_posyandu WHERE id_balita = ?",
                BayiDAO::map, id));
    }

    public void tambah(String nik, String nama, String jk, String tanggalLahir,
                       String namaOrangTua, String alamat, int dibuatOleh) {
        execute("INSERT INTO sasaran_bayi_balita_posyandu "
                + "(nik, nama, jenis_kelamin, tanggal_lahir, nama_orang_tua, alamat, "
                + "status_data, dibuat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                nullable(nik), nama, jk, tanggalLahir, namaOrangTua, alamat,
                SEMENTARA, dibuatOleh);
    }

    public void ubah(int id, String nik, String nama, String jk,
                     String tanggalLahir, String namaOrangTua, String alamat) {
        execute("UPDATE sasaran_bayi_balita_posyandu SET nik = ?, nama = ?, "
                + "jenis_kelamin = ?, tanggal_lahir = ?, nama_orang_tua = ?, alamat = ? "
                + "WHERE id_balita = ? AND status_data = ?",
                nullable(nik), nama, jk, tanggalLahir, namaOrangTua, alamat, id, SEMENTARA);
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM sasaran_bayi_balita_posyandu WHERE id_balita = ?", id) > 0;
    }

    private static BayiBalita map(ResultSet rs) throws SQLException {
        return new BayiBalita(rs.getInt("id_balita"), rs.getString("nik"),
                rs.getString("nama"), rs.getString("jenis_kelamin"),
                rs.getString("tanggal_lahir"), rs.getString("nama_orang_tua"),
                rs.getString("alamat"), rs.getString("status_data"),
                rs.getInt("dibuat_oleh"));
    }
}
