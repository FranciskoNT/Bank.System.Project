package com.ejemplo.dao;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DepositDAO extends OperationDAO {

    public void deposit(int userId, BigDecimal amount, String code) throws SQLException {
        inTransaction(connection -> {
            useCode(connection, userId, code);
            int accountId = findOwnAccount(connection, userId);
            addToBalance(connection, accountId, amount);

            try (PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO depositos (id_cuenta, monto) VALUES (?, ?)")) {
                statement.setInt(1, accountId);
                statement.setBigDecimal(2, amount);
                statement.executeUpdate();
            }
            return null;
        });
    }
}
