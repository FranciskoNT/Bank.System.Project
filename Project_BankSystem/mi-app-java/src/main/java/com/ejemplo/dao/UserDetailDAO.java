package com.ejemplo.dao;

import java.sql.SQLException;

import com.ejemplo.models.User;

public class UserDetailDAO extends BaseDAO {

    // Returns null if the user was deleted.
    public User findProfile(int userId) throws SQLException {
        return queryClient(userId);
    }
}
