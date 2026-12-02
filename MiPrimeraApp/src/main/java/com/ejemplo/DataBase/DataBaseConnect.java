package com.ejemplo.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnect {
    private static final String URL = "jdbc:mysql://localhost:3307/example";    
    private static final String USER = "root";
    private static final String PASSWORD = "Ethernet&Creeper-Girl45";

    public static Connection connect(){
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            return connection;
        } catch (SQLException e) {
            e.printStackTrace();
            return connection;
        }
    }
}