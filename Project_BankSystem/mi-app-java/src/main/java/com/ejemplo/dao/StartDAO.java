package com.ejemplo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

//Checks that the database has the tables and columns that the application uses.
public class StartDAO extends BaseDAO {

    private static final String[] SCHEMA_CHECKS = {
        "SELECT id_usuario, nombre_usuario, correo, contraseña, telefono, rol, activo FROM usuarios LIMIT 0",
        "SELECT id_cuenta, numero_cuenta, saldo, id_usuario FROM cuentas LIMIT 0",
        "SELECT id_deposito, id_cuenta, monto, fecha_deposito FROM depositos LIMIT 0",
        "SELECT id_transferencia, id_cuenta_origen, id_cuenta_destino, monto, fecha_transferencia "
            + "FROM transferencias LIMIT 0",
        "SELECT id_codigo, codigo, id_usuario, tipo_codigo FROM codigos LIMIT 0"
    };

    // Throws an SQLException that explains what is missing.
    public void checkDatabase() throws SQLException {
        try (Connection connection = open()) {
            for (String query : SCHEMA_CHECKS) {
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.executeQuery().close();
                }
            }
        }
    }
}
