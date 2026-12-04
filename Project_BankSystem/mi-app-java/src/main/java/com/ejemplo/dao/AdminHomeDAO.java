package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ejemplo.models.User;

public class AdminHomeDAO extends BaseDAO {

    public List<User> findAllClients() throws SQLException {
        String query = SELECT_CLIENT + "ORDER BY u.nombre_usuario";
        List<User> users = new ArrayList<>();

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                users.add(mapClient(result));
            }
        }
        return users;
    }

    //Deactivates a client only if the balance is zero. The history of other accounts is kept.
    public boolean deleteClient(int userId) throws SQLException {
        String query = "UPDATE usuarios u INNER JOIN cuentas c ON c.id_usuario = u.id_usuario "
                + "SET u.activo = FALSE "
                + "WHERE u.id_usuario = ? AND u.rol = 'CLIENTE' AND c.saldo = 0";

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            return statement.executeUpdate() > 0;
        }
    }
}
