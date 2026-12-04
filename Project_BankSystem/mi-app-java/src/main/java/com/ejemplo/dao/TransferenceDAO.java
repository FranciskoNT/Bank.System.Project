package com.ejemplo.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransferenceDAO extends OperationDAO {

    //Subtracts, adds and saves the movement: everything or nothing.
    public void transfer(int userId, String targetNumber, BigDecimal amount, String code) throws SQLException {
        inTransaction(connection -> {
            useCode(connection, userId, code);
            int sourceId = findOwnAccount(connection, userId);
            int targetId = findAccountByNumber(connection, targetNumber);

            if (sourceId == targetId) {
                throw new IllegalArgumentException("You cannot transfer to your own account.");
            }
            withdraw(connection, sourceId, amount);
            addToBalance(connection, targetId, amount);

            try (PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO transferencias (id_cuenta_origen, id_cuenta_destino, monto) "
                    + "VALUES (?, ?, ?)")) {
                statement.setInt(1, sourceId);
                statement.setInt(2, targetId);
                statement.setBigDecimal(3, amount);
                statement.executeUpdate();
            }
            return null;
        });
    }

    private int findAccountByNumber(Connection connection, String number) throws SQLException {
        String query = "SELECT c.id_cuenta FROM cuentas c "
                + "INNER JOIN usuarios u ON u.id_usuario = c.id_usuario "
                + "WHERE c.numero_cuenta = ? AND u.activo = TRUE";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, number);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new IllegalArgumentException("Account not found.");
                }
                return result.getInt("id_cuenta");
            }
        }
    }

    // Only subtracts if the balance is enough.
    private void withdraw(Connection connection, int accountId, BigDecimal amount) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE cuentas SET saldo = saldo - ? WHERE id_cuenta = ? AND saldo >= ?")) {
            statement.setBigDecimal(1, amount);
            statement.setInt(2, accountId);
            statement.setBigDecimal(3, amount);
            if (statement.executeUpdate() == 0) {
                throw new IllegalArgumentException("Insufficient funds.");
            }
        }
    }
}
