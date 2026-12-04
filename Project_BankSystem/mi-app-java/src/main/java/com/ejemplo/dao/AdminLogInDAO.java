package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ejemplo.models.User;

public class AdminLogInDAO extends BaseDAO {

    //The admin needs the password (usuarios) and the access code (codigos).
    public User findAdmin(String name, String password, String code) throws SQLException {
        String query = "SELECT u.id_usuario, u.nombre_usuario, u.correo, u.telefono, u.contraseña, co.codigo "
                + "FROM usuarios u INNER JOIN codigos co ON co.id_usuario = u.id_usuario "
                + "WHERE u.rol = 'ADMINISTRADOR' AND u.activo = TRUE "
                + "AND co.tipo_codigo = 'ingreso_admin' AND u.nombre_usuario = ?";

        try (Connection connection = open();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    if (password.equals(result.getString("contraseña"))
                            && code.equals(result.getString("codigo"))) {
                        // Administrators do not have a bank account.
                        return new User(
                                result.getInt("id_usuario"),
                                result.getString("nombre_usuario"),
                                result.getString("correo"),
                                result.getString("telefono"),
                                null,
                                null);
                    }
                }
                return null;
            }
        }
    }
}
