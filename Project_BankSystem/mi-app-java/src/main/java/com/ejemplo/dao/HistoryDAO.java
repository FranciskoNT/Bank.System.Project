package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ejemplo.models.Movement;

public class HistoryDAO extends BaseDAO {

    // Deposits, transfers sent and transfers received, newest first.
    public List<Movement> history(int userId) throws SQLException {
        String query =
                "SELECT 'Deposit' AS tipo, '-' AS otra_cuenta, d.monto AS monto, d.fecha_deposito AS fecha "
                + "FROM depositos d INNER JOIN cuentas c ON d.id_cuenta = c.id_cuenta "
                + "WHERE c.id_usuario = ? "
                + "UNION ALL "
                + "SELECT 'Transfer sent', c_destino.numero_cuenta, t.monto, t.fecha_transferencia "
                + "FROM transferencias t "
                + "INNER JOIN cuentas c_origen ON t.id_cuenta_origen = c_origen.id_cuenta "
                + "INNER JOIN cuentas c_destino ON t.id_cuenta_destino = c_destino.id_cuenta "
                + "WHERE c_origen.id_usuario = ? "
                + "UNION ALL "
                + "SELECT 'Transfer received', c_origen.numero_cuenta, t.monto, t.fecha_transferencia "
                + "FROM transferencias t "
                + "INNER JOIN cuentas c_origen ON t.id_cuenta_origen = c_origen.id_cuenta "
                + "INNER JOIN cuentas c_destino ON t.id_cuenta_destino = c_destino.id_cuenta "
                + "WHERE c_destino.id_usuario = ? "
                + "ORDER BY fecha DESC";
        List<Movement> movements = new ArrayList<>();

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            statement.setInt(2, userId);
            statement.setInt(3, userId);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    movements.add(new Movement(
                            result.getString("tipo"),
                            result.getString("otra_cuenta"),
                            result.getBigDecimal("monto"),
                            result.getTimestamp("fecha").toLocalDateTime()));
                }
            }
        }
        return movements;
    }
}
