package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.data.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 * Modul transaksi finalisasi data menggunakan JDBC commit / rollback.
 * Memperbarui status_data menjadi Final sekaligus mencatat riwayat ke log_finalisasi
 * dalam satu transaksi atomik.
 */
public class FinalisasiDAO extends BaseDAO {

    public boolean finalisasi(String table, String idColumn, String modul,
                              int idData, String oleh) {
        String sqlUpdate = "UPDATE " + table + " SET status_data = ? WHERE "
                + idColumn + " = ? AND status_data = ?";
        String sqlLog = "INSERT INTO log_finalisasi (modul, id_data, difinalisasi_oleh) "
                + "VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement psUpdate = connection.prepareStatement(sqlUpdate);
                 PreparedStatement psLog = connection.prepareStatement(sqlLog)) {
                psUpdate.setString(1, FINAL);
                psUpdate.setInt(2, idData);
                psUpdate.setString(3, SEMENTARA);
                int updated = psUpdate.executeUpdate();
                if (updated == 0) {
                    connection.rollback();
                    return false;
                }
                psLog.setString(1, modul);
                psLog.setInt(2, idData);
                psLog.setString(3, oleh == null || oleh.isEmpty() ? "Ketua" : oleh);
                psLog.executeUpdate();
                connection.commit();
                return true;
            } catch (SQLException e) {
                try {
                    connection.rollback();
                } catch (SQLException suppressed) {
                    e.addSuppressed(suppressed);
                }
                throw databaseError(e);
            } finally {
                try {
                    connection.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException e) {
            throw databaseError(e);
        }
    }

    public int jumlahSementara() {
        List<Integer> rows = query(
                "SELECT (SELECT COUNT(*) FROM sasaran_akseptor_kb WHERE status_data = ?) "
                + "+ (SELECT COUNT(*) FROM sasaran_bkb WHERE status_data = ?) "
                + "+ (SELECT COUNT(*) FROM sasaran_bayi_balita_posyandu WHERE status_data = ?) "
                + "+ (SELECT COUNT(*) FROM data_lansia WHERE status_data = ?) "
                + "+ (SELECT COUNT(*) FROM data_inovasi WHERE status_data = ?)",
                rs -> rs.getInt(1), SEMENTARA, SEMENTARA, SEMENTARA, SEMENTARA, SEMENTARA);
        return rows.get(0);
    }
}
