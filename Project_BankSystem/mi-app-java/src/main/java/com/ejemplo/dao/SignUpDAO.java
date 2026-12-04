package com.ejemplo.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.ejemplo.models.User;
import com.ejemplo.tools.RandomNumbers;

public class SignUpDAO extends BaseDAO {

    //Creates the new user and their account in a single transaction
    public User register(String name, String email, String phone, String password) throws SQLException {
        int newId = inTransaction(connection -> {
            int userId;

            try (PreparedStatement user = connection.prepareStatement(
                    "INSERT INTO usuarios (nombre_usuario, correo, contraseña, telefono) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                user.setString(1, name);
                user.setString(2, email);
                user.setString(3, password);
                user.setString(4, phone);
                user.executeUpdate();

                try (ResultSet keys = user.getGeneratedKeys()) {
                    keys.next();
                    userId = keys.getInt(1);
                }
            }
            try (PreparedStatement account = connection.prepareStatement(
                    "INSERT INTO cuentas (numero_cuenta, id_usuario) VALUES (?, ?)")) {
                account.setString(1, RandomNumbers.digits(16));
                account.setInt(2, userId);
                account.executeUpdate();
            }
            return userId;
        });
        return queryClient(newId);
    }
}
