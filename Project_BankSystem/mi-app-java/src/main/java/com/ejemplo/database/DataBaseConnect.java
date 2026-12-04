package com.ejemplo.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DataBaseConnect {

    private DataBaseConnect() {
    }

    //Connects to the database using properties from db.properties file.
    public static Connection connect() throws SQLException {
        Properties config = new Properties();

        try (InputStream in = DataBaseConnect.class.getResourceAsStream("/db.properties")) {
            if (in == null) {
                throw new SQLException("Falta el archivo src/main/resources/db.properties");
            }
            config.load(in);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer db.properties", e);
        }

        return DriverManager.getConnection(
                config.getProperty("db.url"),
                config.getProperty("db.user"),
                config.getProperty("db.password"));
    }
}
