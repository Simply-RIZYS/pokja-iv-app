package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.model.AkseptorKB;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AkseptorDAO extends BaseDAO {

    public List<AkseptorKB> semua() {
        return query("SELECT * FROM sasaran_akseptor_kb ORDER BY id_akseptor",
                AkseptorDAO::map);
    }

    public AkseptorKB cari(int id) {
        return first(query("SELECT * FROM sasaran_akseptor_kb WHERE id_akseptor = ?",
                AkseptorDAO::map, id));
    }

    public void tambah(String nama, String jk, int tahunLahir,
                       String jenisKb, String bpjs, int dibuatOleh) {
        execute("INSERT INTO sasaran_akseptor_kb "
                + "(nama, jenis_kelamin, tahun_lahir, jenis_kb, bpjs, status_data, dibuat_oleh) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)",
                nama, jk, tahunLahir, jenisKb, bpjs, SEMENTARA, dibuatOleh);
    }

    public void ubah(int id, String nama, String jk, int tahunLahir,
                     String jenisKb, String bpjs) {
        execute("UPDATE sasaran_akseptor_kb SET nama = ?, jenis_kelamin = ?, "
                + "tahun_lahir = ?, jenis_kb = ?, bpjs = ? "
                + "WHERE id_akseptor = ? AND status_data = ?",
                nama, jk, tahunLahir, jenisKb, bpjs, id, SEMENTARA);
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM sasaran_akseptor_kb WHERE id_akseptor = ?", id) > 0;
    }

    private static AkseptorKB map(ResultSet rs) throws SQLException {
        return new AkseptorKB(rs.getInt("id_akseptor"), rs.getString("nama"),
                rs.getString("jenis_kelamin"), rs.getInt("tahun_lahir"),
                rs.getString("jenis_kb"), rs.getString("bpjs"),
                rs.getString("status_data"), rs.getInt("dibuat_oleh"));
    }
}
