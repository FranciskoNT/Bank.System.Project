package com.ejemplo.controllers;

import java.math.BigDecimal;
import java.sql.SQLException;

import com.ejemplo.dao.DepositDAO;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;
import com.ejemplo.tools.Validator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DepositController {

    @FXML private TextField txtAmount;
    @FXML private TextField txtCode;
    @FXML private Label lblCode;

    private final DepositDAO depositDAO = new DepositDAO();

    @FXML
    public void initialize() {
        newCode();
    }

    @FXML
    private void confirm() {
        String amountText = txtAmount.getText().trim();
        String code = txtCode.getText().trim();

        if (amountText.isEmpty() || code.isEmpty()) {
            Alerts.error("Please fill in all the fields.");
            return;
        }
        BigDecimal amount = Validator.parseAmount(amountText);
        if (amount == null) {
            Alerts.error("Enter an amount greater than zero, with up to 2 decimals.");
            return;
        }

        try {
            depositDAO.deposit(Session.user().getId(), amount, code);
            Alerts.info("Deposit completed.");
            Navigator.goTo("UserHome");
        } catch (IllegalArgumentException e) {
            Alerts.error(e.getMessage());
            newCode();
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    @FXML
    private void goBack() {
        Navigator.goTo("UserHome");
    }

    private void newCode() {
        txtCode.clear();
        try {
            lblCode.setText(depositDAO.createCode(Session.user().getId()));
        } catch (SQLException e) {
            lblCode.setText("------");
            Alerts.databaseError(e);
        }
    }
}
