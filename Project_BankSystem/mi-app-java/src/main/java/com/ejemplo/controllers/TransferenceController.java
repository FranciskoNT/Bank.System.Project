package com.ejemplo.controllers;

import java.math.BigDecimal;
import java.sql.SQLException;

import com.ejemplo.dao.TransferenceDAO;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;
import com.ejemplo.tools.Validator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

// This controller manages the transference view, allowing a user to transfer money to another account by entering the recipient's account number, the amount to transfer, and a security code. It validates the input fields and handles the transfer operation through the TransferenceDAO.
public class TransferenceController {

    @FXML private TextField txtAccount;
    @FXML private TextField txtAmount;
    @FXML private TextField txtCode;
    @FXML private Label lblCode;

    // This DAO is responsible for handling the database operations related to money transfers.
    private final TransferenceDAO transferenceDAO = new TransferenceDAO();

    // This method initializes the transference view by generating a new security code for the user to use during the transfer process.
    @FXML
    public void initialize() {
        newCode();
    }

    // This method allows a user to confirm a money transfer by validating the input fields and performing the transfer operation through the TransferenceDAO. If the transfer is successful, an information alert is displayed, and the user is navigated back to the user home view. If there are any errors, appropriate alerts are displayed.
    @FXML
    private void confirm() {
        String account = txtAccount.getText().trim();
        String amountText = txtAmount.getText().trim();
        String code = txtCode.getText().trim();

        if (account.isEmpty() || amountText.isEmpty() || code.isEmpty()) {
            Alerts.error("Please fill in all the fields.");
            return;
        }
        if (!Validator.isAccountNumber(account)) {
            Alerts.error("The account number must have 16 digits.");
            return;
        }
        BigDecimal amount = Validator.parseAmount(amountText);
        if (amount == null) {
            Alerts.error("Enter an amount greater than zero, with up to 2 decimals.");
            return;
        }

        try {
            transferenceDAO.transfer(Session.user().getId(), account, amount, code);
            Alerts.info("Transfer completed.");
            Navigator.goTo("UserHome");
        } catch (IllegalArgumentException e) {
            Alerts.error(e.getMessage());
            newCode();
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // This method navigates back to the user home view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("UserHome");
    }

    // This method generates a new security code for the user to use during the transfer process.
    private void newCode() {
        txtCode.clear();
        try {
            lblCode.setText(transferenceDAO.createCode(Session.user().getId()));
        } catch (SQLException e) {
            lblCode.setText("------");
            Alerts.databaseError(e);
        }
    }
}
