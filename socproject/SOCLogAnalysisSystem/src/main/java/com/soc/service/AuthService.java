package com.soc.service;

import com.soc.dao.UserDAO;
import com.soc.model.User;
import com.soc.util.PasswordUtil;

import java.sql.SQLException;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public boolean registerUser(String username, String password, String role)
            throws SQLException {

        if (userDAO.getUserByUsername(username) != null) {
            return false;
        }

        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = new User(
                0,
                username,
                hashedPassword,
                role
        );

        return userDAO.addUser(user);
    }

    public boolean loginUser(String username, String password)
            throws SQLException {

        User user = userDAO.getUserByUsername(username);

        if (user == null) {
            return false;
        }

        return PasswordUtil.checkPassword(
                password,
                user.getPasswordHash()
        );
    }
}