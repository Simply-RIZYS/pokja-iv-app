package com.mycompany.pokjaiv.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


final class DatabaseSetup {

    private DatabaseSetup() {
    }

    static void initialize() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            createDatabase();
            createTables();
            seedUsers();
        } catch (ClassNotFoundException | SQLException e) {
            throw new IllegalStateException(
                    "Tidak dapat menyiapkan database db_pokja4. Pastikan MySQL XAMPP "
                    + "berjalan dan konfigurasi koneksi benar.", e);
        }
    }

    private static void createDatabase() throws SQLException {
        String database = DatabaseConnection.getDatabaseName();
        String sql = "CREATE DATABASE IF NOT EXISTS `" + database
                + "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
        try (Connection connection = DatabaseConnection.getServerConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void createTables() throws SQLException {
        String[] statements = {
            "CREATE TABLE IF NOT EXISTS pengguna ("
            + "id_pengguna INT AUTO_INCREMENT PRIMARY KEY,"
            + "username VARCHAR(50) NOT NULL UNIQUE,"
            + "password_hash VARCHAR(255) NOT NULL,"
            + "nama VARCHAR(100) NOT NULL,"
            + "peran ENUM('Ketua','Pengurus') NOT NULL)",
            "CREATE TABLE IF NOT EXISTS sasaran_akseptor_kb ("
            + "id_akseptor INT AUTO_INCREMENT PRIMARY KEY,"
            + "nama VARCHAR(100) NOT NULL,"
            + "jenis_kelamin CHAR(1) NOT NULL,"
            + "tahun_lahir INT NOT NULL,"
            + "jenis_kb VARCHAR(50) NOT NULL,"
            + "bpjs VARCHAR(10) NOT NULL,"
            + "status_data ENUM('Sementara','Final') NOT NULL DEFAULT 'Sementara',"
            + "dibuat_oleh INT NULL,"
            + "FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id_pengguna) "
            + "ON DELETE SET NULL ON UPDATE CASCADE)",
            "CREATE TABLE IF NOT EXISTS sasaran_bkb ("
            + "id_bkb INT AUTO_INCREMENT PRIMARY KEY,"
            + "nama VARCHAR(100) NOT NULL,"
            + "jenis_kelamin CHAR(1) NOT NULL,"
            + "tanggal_lahir DATE NOT NULL,"
            + "alamat TEXT NOT NULL,"
            + "keterangan TEXT NULL,"
            + "nama_ayah VARCHAR(100) NULL,"
            + "nama_ibu VARCHAR(100) NULL,"
            + "status_data ENUM('Sementara','Final') NOT NULL DEFAULT 'Sementara',"
            + "dibuat_oleh INT NULL,"
            + "FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id_pengguna) "
            + "ON DELETE SET NULL ON UPDATE CASCADE)",
            "CREATE TABLE IF NOT EXISTS sasaran_bayi_balita_posyandu ("
            + "id_balita INT AUTO_INCREMENT PRIMARY KEY,"
            + "nik VARCHAR(16) NULL UNIQUE,"
            + "nama VARCHAR(100) NOT NULL,"
            + "jenis_kelamin CHAR(1) NOT NULL,"
            + "tanggal_lahir DATE NOT NULL,"
            + "nama_orang_tua VARCHAR(100) NOT NULL,"
            + "alamat TEXT NOT NULL,"
            + "status_data ENUM('Sementara','Final') NOT NULL DEFAULT 'Sementara',"
            + "dibuat_oleh INT NULL,"
            + "FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id_pengguna) "
            + "ON DELETE SET NULL ON UPDATE CASCADE)",
            "CREATE TABLE IF NOT EXISTS data_lansia ("
            + "id_lansia INT AUTO_INCREMENT PRIMARY KEY,"
            + "nik VARCHAR(16) NULL UNIQUE,"
            + "nama VARCHAR(100) NOT NULL,"
            + "jenis_kelamin CHAR(1) NOT NULL,"
            + "tempat_lahir VARCHAR(100) NULL,"
            + "tanggal_lahir DATE NOT NULL,"
            + "alamat TEXT NOT NULL,"
            + "status_data ENUM('Sementara','Final') NOT NULL DEFAULT 'Sementara',"
            + "dibuat_oleh INT NULL,"
            + "FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id_pengguna) "
            + "ON DELETE SET NULL ON UPDATE CASCADE)",
            "CREATE TABLE IF NOT EXISTS data_inovasi ("
            + "id_inovasi INT AUTO_INCREMENT PRIMARY KEY,"
            + "inovasi VARCHAR(150) NOT NULL,"
            + "latar_belakang TEXT NULL,"
            + "tujuan TEXT NULL,"
            + "kegiatan TEXT NULL,"
            + "keterangan TEXT NULL,"
            + "status_data ENUM('Sementara','Final') NOT NULL DEFAULT 'Sementara',"
            + "dibuat_oleh INT NULL,"
            + "FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id_pengguna) "
            + "ON DELETE SET NULL ON UPDATE CASCADE)",
            "CREATE TABLE IF NOT EXISTS log_finalisasi ("
            + "id_log INT AUTO_INCREMENT PRIMARY KEY,"
            + "modul VARCHAR(50) NOT NULL,"
            + "id_data INT NOT NULL,"
            + "difinalisasi_oleh VARCHAR(50) NOT NULL,"
            + "waktu_finalisasi TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP)"
        };
        try (Connection connection = DatabaseConnection.getConnection()) {
            for (String sql : statements) {
                try (PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.executeUpdate();
                }
            }
        }
    }

    private static void seedUsers() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT COUNT(*) FROM pengguna");
             ResultSet result = statement.executeQuery()) {
            result.next();
            if (result.getInt(1) != 0) {
                return;
            }
        }
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO pengguna (username, password_hash, nama, peran) "
                     + "VALUES (?, ?, ?, ?)")) {
            statement.setString(1, "ketua");
            statement.setString(2, PasswordUtil.sha256("ketua123"));
            statement.setString(3, "Ketua Pokja IV");
            statement.setString(4, "Ketua");
            statement.executeUpdate();
            statement.setString(1, "pengurus");
            statement.setString(2, PasswordUtil.sha256("pengurus123"));
            statement.setString(3, "Pengurus Pokja IV");
            statement.setString(4, "Pengurus");
            statement.executeUpdate();
        }
    }
}
