package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ejemplo.models.User;

public class LogInDAO extends BaseDAO {

    // Returns null if the user does not exist or the password is wrong.
    public User findClient(String name, String password) throws SQLException {
        String query = SELECT_CLIENT + "AND u.nombre_usuario = ?";

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name);
            try (ResultSet result = statement.executeQuery()) {
                // The password is compared in Java because MySQL ignores upper and lower case.
                if (result.next() && password.equals(result.getString("contraseña"))) {
                    return mapClient(result);
                }
                return null;
            }
        }
    }
}
