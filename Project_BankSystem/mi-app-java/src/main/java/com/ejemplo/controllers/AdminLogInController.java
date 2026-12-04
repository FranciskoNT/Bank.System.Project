package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.AdminLogInDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

// This view controller manages the admin login view, allowing an admin user to log in with their username, password, and access code.
public class AdminLogInController {

    @FXML private TextField txtName;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtCode;

    private final AdminLogInDAO adminLogInDAO = new AdminLogInDAO();

    // This method allows an admin user to log in by checking their username, password, and access code against the database. If the credentials are valid, the user is logged in and navigated to the admin home view. If not, an error alert is displayed.
    @FXML
    private void logIn() {
        String name = txtName.getText().trim();
        String password = txtPassword.getText();
        String code = txtCode.getText().trim();

        if (name.isEmpty() || password.isEmpty() || code.isEmpty()) {
            Alerts.error("Please fill in all the fields.");
            return;
        }
        try {
            User admin = adminLogInDAO.findAdmin(name, password, code);
            if (admin == null) {
                Alerts.error("Incorrect user, password or access code.");
                return;
            }
            Session.start(admin);
            Navigator.goTo("AdminHome");
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // This method navigates back to the start view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("Start");
    }
}
