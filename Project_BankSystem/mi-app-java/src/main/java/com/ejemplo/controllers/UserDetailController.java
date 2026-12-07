package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.UserDetailDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

// This controller manages the user detail view, which displays detailed information about a specific user.
public class UserDetailController {

    @FXML private Label lblName;
    @FXML private Label lblId;
    @FXML private Label lblAccount;
    @FXML private Label lblBalance;
    @FXML private Label lblEmail;
    @FXML private Label lblPhone;
    private User currentUser;

    // DAO responsible for retrieving user details from the database.
    private final UserDetailDAO userDetailDAO = new UserDetailDAO();

    //Called by AdminHomeController after opening this screen.
    public void showUser(int userId) {
        try {
            User user = userDetailDAO.findProfile(userId);
            if (user == null) {
                Alerts.error("This user is no longer available.");
                return;
            }
            currentUser = user;
            lblName.setText("Name: " + user.getName());
            lblName.setText("Name: " + user.getName());
            lblId.setText("User number: " + user.getId());
            lblAccount.setText("Account: " + user.getAccountNumber());
            lblBalance.setText("Balance: $" + user.getBalance().toPlainString());
            lblEmail.setText("E-mail: " + user.getEmail());
            lblPhone.setText("Phone: " + user.getPhone());
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // Opens the movements of the user shown in this profile.
    @FXML
    private void viewMovements() {
        if (currentUser == null) {
            return;
        }
        UserMovementsController movements = Navigator.goTo("UserMovements");
        movements.showMovements(currentUser.getId(), currentUser.getName());
    }

    // This method navigates back to the admin home view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("AdminHome");
    }
}
