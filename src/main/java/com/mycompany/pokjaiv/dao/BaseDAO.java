package com.mycompany.pokjaiv.dao;

import com.mycompany.pokjaiv.data.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Kelas dasar DAO yang seluruh query-nya memakai PreparedStatement.
 */
public abstract class BaseDAO {

    public static final String SEMENTARA = "Sementara";
    public static final String FINAL = "Final";

    protected boolean exists(String sql, Object... values) {
        return !query(sql, rs -> rs.getInt(1), values).isEmpty();
    }

    protected int execute(String sql, Object... values) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            bind(statement, values);
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw databaseError(e);
        }
    }

    protected <T> List<T> query(String sql, RowMapper<T> mapper, Object... values) {
        List<T> rows = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            bind(statement, values);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    rows.add(mapper.map(result));
                }
            }
            return rows;
        } catch (SQLException e) {
            throw databaseError(e);
        }
    }

    protected static void bind(PreparedStatement statement, Object... values)
            throws SQLException {
        for (int i = 0; i < values.length; i++) {
            Object value = values[i];
            if (value == null) {
                statement.setNull(i + 1, Types.VARCHAR);
            } else {
                statement.setObject(i + 1, value);
            }
        }
    }

    protected static String nullable(String value) {
        return value == null || value.isEmpty() ? null : value;
    }

    protected static <T> T first(List<T> rows) {
        return rows.isEmpty() ? null : rows.get(0);
    }

    protected static IllegalStateException databaseError(SQLException cause) {
        return new IllegalStateException("Operasi database db_pokja4 gagal: "
                + cause.getMessage(), cause);
    }

    @FunctionalInterface
    protected interface RowMapper<T> {
        T map(ResultSet result) throws SQLException;
    }
}
