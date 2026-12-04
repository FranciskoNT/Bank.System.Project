package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ejemplo.database.DataBaseConnect;
import com.ejemplo.models.User;

//Code shared by all the DAOs, so the same query is not written twice.
public abstract class BaseDAO {

    // Active clients with their account. Add more conditions with "AND ...".
    protected static final String SELECT_CLIENT =
            "SELECT u.id_usuario, u.nombre_usuario, u.correo, u.telefono, u.contraseña, "
            + "c.numero_cuenta, c.saldo "
            + "FROM usuarios u INNER JOIN cuentas c ON c.id_usuario = u.id_usuario "
            + "WHERE u.rol = 'CLIENTE' AND u.activo = TRUE ";

    @FunctionalInterface
    protected interface Transaction<T> {
        T run(Connection connection) throws SQLException;
    }

    protected Connection open() throws SQLException {
        return DataBaseConnect.connect();
    }

    // Runs all the statements or none of them.
    protected <T> T inTransaction(Transaction<T> work) throws SQLException {
        try (Connection connection = open()) {
            connection.setAutoCommit(false);
            try {
                T result = work.run(connection);
                connection.commit();
                return result;
            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    // Returns null if the client does not exist or was deleted.
    protected User queryClient(int userId) throws SQLException {
        String query = SELECT_CLIENT + "AND u.id_usuario = ?";

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? mapClient(result) : null;
            }
        }
    }

    // Maps the result set to a User object, extracting the relevant fields from the database query result.
    protected User mapClient(ResultSet result) throws SQLException {
        return new User(
                result.getInt("id_usuario"),
                result.getString("nombre_usuario"),
                result.getString("correo"),
                result.getString("telefono"),
                result.getString("numero_cuenta"),
                result.getBigDecimal("saldo"));
    }
}
