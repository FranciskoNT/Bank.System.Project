package com.ejemplo.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ejemplo.tools.RandomNumbers;

//Code shared by deposits and transfers: security codes and balances.
public abstract class OperationDAO extends BaseDAO {

    // Creates a 6 digit code, saves it in "codigos" and replaces the previous one.
    public String createCode(int userId) throws SQLException {
        String code = RandomNumbers.digits(6);

        return inTransaction(connection -> {
            try (PreparedStatement delete = connection.prepareStatement(
                    "DELETE FROM codigos WHERE id_usuario = ? AND tipo_codigo = 'SMS_usuario'")) {
                delete.setInt(1, userId);
                delete.executeUpdate();
            }
            try (PreparedStatement insert = connection.prepareStatement(
                    "INSERT INTO codigos (codigo, id_usuario, tipo_codigo) VALUES (?, ?, 'SMS_usuario')")) {
                insert.setString(1, code);
                insert.setInt(2, userId);
                insert.executeUpdate();
            }
            return code;
        });
    }

    // Each code can be used only once.
    protected void useCode(Connection connection, int userId, String code) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "DELETE FROM codigos WHERE id_usuario = ? AND codigo = ? AND tipo_codigo = 'SMS_usuario'")) {
            statement.setInt(1, userId);
            statement.setString(2, code);
            if (statement.executeUpdate() == 0) {
                throw new IllegalArgumentException("The security code does not match.");
            }
        }
    }

    protected int findOwnAccount(Connection connection, int userId) throws SQLException {
        String query = "SELECT c.id_cuenta FROM cuentas c "
                + "INNER JOIN usuarios u ON u.id_usuario = c.id_usuario "
                + "WHERE u.id_usuario = ? AND u.activo = TRUE";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new IllegalArgumentException("Your account is no longer available.");
                }
                return result.getInt("id_cuenta");
            }
        }
    }

    protected void addToBalance(Connection connection, int accountId, BigDecimal amount) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE cuentas SET saldo = saldo + ? WHERE id_cuenta = ?")) {
            statement.setBigDecimal(1, amount);
            statement.setInt(2, accountId);
            statement.executeUpdate();
        }
    }
}
