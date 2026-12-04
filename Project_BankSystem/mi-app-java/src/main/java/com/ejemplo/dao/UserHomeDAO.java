package com.ejemplo.dao;

import java.sql.SQLException;

import com.ejemplo.models.User;

public class UserHomeDAO extends BaseDAO {

    // Reads the user again to show the current balance.
    public User findClient(int userId) throws SQLException {
        return queryClient(userId);
    }
}
