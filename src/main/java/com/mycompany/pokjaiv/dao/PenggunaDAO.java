package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.data.PasswordUtil;
import com.mycompany.pokjaiv.model.Pengguna;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PenggunaDAO extends BaseDAO {

    public Pengguna login(String username, String password) {
        List<Pengguna> rows = query(
                "SELECT id_pengguna, username, password_hash, nama, peran "
                + "FROM pengguna WHERE username = ?",
                PenggunaDAO::map, username);
        if (rows.isEmpty()) {
            return null;
        }
        Pengguna pengguna = rows.get(0);
        return pengguna.getPasswordHash().equals(PasswordUtil.sha256(password))
                ? pengguna : null;
    }

    public String namaPengguna(int idPengguna) {
        List<String> rows = query(
                "SELECT username FROM pengguna WHERE id_pengguna = ?",
                rs -> rs.getString(1), idPengguna);
        return rows.isEmpty() ? "-" : rows.get(0);
    }

    public List<Pengguna> semua() {
        return query("SELECT id_pengguna, username, password_hash, nama, peran "
                + "FROM pengguna ORDER BY id_pengguna", PenggunaDAO::map);
    }

    public Pengguna cari(int id) {
        return first(query("SELECT id_pengguna, username, password_hash, nama, peran "
                + "FROM pengguna WHERE id_pengguna = ?", PenggunaDAO::map, id));
    }

    public boolean tambah(String username, String password, String nama, String peran) {
        if (exists("SELECT 1 FROM pengguna WHERE username = ?", username)) {
            return false;
        }
        execute("INSERT INTO pengguna (username, password_hash, nama, peran) "
                + "VALUES (?, ?, ?, ?)",
                username, PasswordUtil.sha256(password), nama, peran);
        return true;
    }

    public boolean ubah(int id, String username, String password, String nama, String peran) {
        if (exists("SELECT 1 FROM pengguna WHERE username = ? AND id_pengguna <> ?",
                username, id)) {
            return false;
        }
        if (password != null && !password.isEmpty()) {
            return execute("UPDATE pengguna SET username = ?, password_hash = ?, "
                    + "nama = ?, peran = ? WHERE id_pengguna = ?",
                    username, PasswordUtil.sha256(password), nama, peran, id) > 0;
        }
        return execute("UPDATE pengguna SET username = ?, nama = ?, peran = ? "
                + "WHERE id_pengguna = ?", username, nama, peran, id) > 0;
    }

    public boolean hapus(int id) {
        return execute("DELETE FROM pengguna WHERE id_pengguna = ?", id) > 0;
    }

    private static Pengguna map(ResultSet rs) throws SQLException {
        return new Pengguna(rs.getInt("id_pengguna"), rs.getString("username"),
                rs.getString("password_hash"), rs.getString("nama"), rs.getString("peran"));
    }
}
