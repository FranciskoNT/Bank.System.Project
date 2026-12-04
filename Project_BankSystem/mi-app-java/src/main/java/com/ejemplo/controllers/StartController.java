package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.StartDAO;
import com.ejemplo.tools.Navigator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

// This controller manages the start view, which is the initial screen of the application. It checks the database connection and provides navigation options to log in or sign up.
public class StartController {

    // Label to display the status of the database connection.
    @FXML private Label lblStatus;

    // DAO responsible for checking the database connection.
    private final StartDAO startDAO = new StartDAO();

    // Initializes the start view by checking the database connection and updating the status label accordingly.
    @FXML
    public void initialize() {
        try {
            startDAO.checkDatabase();
            lblStatus.setText("Database connected");
        } catch (SQLException e) {
            System.err.println("Database problem: " + e.getMessage());
            lblStatus.setText("Database problem: " + e.getMessage());
            lblStatus.getStyleClass().add("status-error");
        }
    }

    // This method navigates to the login view, allowing the user to log in with their credentials.
    @FXML
    private void goToLogIn() {
        Navigator.goTo("LogIn");
    }

    // This method navigates to the sign-up view, allowing a new user to create an account.
    @FXML
    private void goToAdminLogIn() {
        Navigator.goTo("AdminLogIn");
    }
}
