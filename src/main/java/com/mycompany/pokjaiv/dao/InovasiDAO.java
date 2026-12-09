package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.model.Inovasi;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class InovasiDAO extends BaseDAO {

    public List<Inovasi> semua() {
        return query("SELECT * FROM data_inovasi ORDER BY id_inovasi", InovasiDAO::map);
    }

    public Inovasi cari(int id) {
        return first(query("SELECT * FROM data_inovasi WHERE id_inovasi = ?",
                InovasiDAO::map, id));
    }

    public void tambah(String inovasiNama, String latarBelakang, String tujuan,
                       String kegiatan, String keterangan, int dibuatOleh) {
        execute("INSERT INTO data_inovasi "
                + "(inovasi, latar_belakang, tujuan, kegiatan, keterangan, status_data, "
                + "dibuat_oleh) VALUES (?, ?, ?, ?, ?, ?, ?)",
                inovasiNama, latarBelakang, tujuan, kegiatan, keterangan,
                SEMENTARA, dibuatOleh);
    }

    public void ubah(int id, String inovasiNama, String latarBelakang,
                     String tujuan, String kegiatan, String keterangan) {
        execute("UPDATE data_inovasi SET inovasi = ?, latar_belakang = ?, tujuan = ?, "
                + "kegiatan = ?, keterangan = ? "
                + "WHERE id_inovasi = ? AND status_data = ?",
                inovasiNama, latarBelakang, tujuan, kegiatan, keterangan, id, SEMENTARA);
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM data_inovasi WHERE id_inovasi = ?", id) > 0;
    }

    private static Inovasi map(ResultSet rs) throws SQLException {
        return new Inovasi(rs.getInt("id_inovasi"), rs.getString("inovasi"),
                rs.getString("latar_belakang"), rs.getString("tujuan"),
                rs.getString("kegiatan"), rs.getString("keterangan"),
                rs.getString("status_data"), rs.getInt("dibuat_oleh"));
    }
}
