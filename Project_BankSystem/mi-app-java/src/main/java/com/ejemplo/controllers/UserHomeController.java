package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.UserHomeDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

// This controller manages the user home view, which displays the user's account information and provides navigation to other user-related views.
public class UserHomeController {

    @FXML private Label lblName;
    @FXML private Label lblAccount;
    @FXML private Label lblBalance;

    private final UserHomeDAO userHomeDAO = new UserHomeDAO();

    // This method initializes the user home view by retrieving the user's information from the database and displaying it on the screen. If the user is not found, an error alert is displayed.
    @FXML
    public void initialize() {
        try {
            User user = userHomeDAO.findClient(Session.user().getId());
            if (user == null) {
                Alerts.error("This account is no longer available.");
                return;
            }
            lblName.setText("Welcome, " + user.getName());
            lblAccount.setText("Account " + user.getAccountNumber());
            lblBalance.setText("$" + user.getBalance().toPlainString());
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // This method navigates back to the start view, allowing the user to log out and return to the initial screen.
    @FXML
    private void goToTransference() {
        Navigator.goTo("Transference");
    }

    // This method navigates to the deposit view, allowing the user to deposit money into their account.
    @FXML
    private void goToDeposit() {
        Navigator.goTo("Deposit");
    }

    // This method navigates to the withdrawal view, allowing the user to withdraw money from their account.
    @FXML
    private void goToHistory() {
        Navigator.goTo("History");
    }

    // This method logs the user out of the session and navigates back to the start view.
    @FXML
    private void logOut() {
        Session.logOut();
    }
}
