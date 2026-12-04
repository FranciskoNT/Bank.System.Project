package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.LogInDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField; //For use of PasswordField in the login view
import javafx.scene.control.TextField; //For use of TextField in the login view

// This controller manages the login view, allowing a user to log in with their username and password.
public class LogInController {

    @FXML private TextField txtName;
    @FXML private PasswordField txtPassword;

    private final LogInDAO logInDAO = new LogInDAO();

    // This method allows a user to log in by checking their username and password against the database.
    @FXML
    private void logIn() {
        String name = txtName.getText().trim();
        String password = txtPassword.getText();

        if (name.isEmpty() || password.isEmpty()) {
            Alerts.error("Please fill in all the fields.");
            return;
        }
        try {
            User user = logInDAO.findClient(name, password);
            if (user == null) {
                Alerts.error("User not found or incorrect password.");
                return;
            }
            Session.start(user);
            Navigator.goTo("UserHome");
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // This method navigates to the sign-up view, allowing a new user to create an account.
    @FXML
    private void goToSignUp() {
        Navigator.goTo("SignUp");
    }

    // This method navigates back to the start view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("Start");
    }
}
