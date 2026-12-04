package com.ejemplo.controllers;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.ejemplo.dao.SignUpDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;
import com.ejemplo.tools.Validator;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

// This controller manages the sign-up view, allowing a new user to create an account.
public class SignUpController {

    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtConfirm;
    @FXML private CheckBox chkTerms;

    // This DAO is responsible for handling the database operations related to user registration.
    private final SignUpDAO signUpDAO = new SignUpDAO();

    // This method allows a new user to sign up by validating the input fields and registering the user in the database. If the registration is successful, the user is logged in and navigated to the user home view. If there are any errors, appropriate alerts are displayed.
    @FXML
    private void signUp() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim().toLowerCase();
        String phone = txtPhone.getText().trim();
        String password = txtPassword.getText();
        String confirm = txtConfirm.getText();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            Alerts.error("Please fill in all the fields.");
            return;
        }
        if (!Validator.isName(name)) {
            Alerts.error("The name must have 3 to 30 characters, only letters and spaces.");
            return;
        }
        if (!Validator.isEmail(email)) {
            Alerts.error("The e-mail must include @, end in .com, .mx or .edu and have up to 50 characters.");
            return;
        }
        if (!Validator.isPhone(phone)) {
            Alerts.error("The phone number must have exactly 10 digits.");
            return;
        }
        if (!Validator.isPassword(password)) {
            Alerts.error("The password needs at least 8 characters, with an uppercase letter, "
                    + "a lowercase letter, a number and a special character.");
            return;
        }
        if (!password.equals(confirm)) {
            Alerts.error("The passwords do not match.");
            return;
        }
        if (!chkTerms.isSelected()) {
            Alerts.error("You must accept the terms and conditions.");
            return;
        }

        try {
            User user = signUpDAO.register(name, email, phone, password);
            Session.start(user);
            Alerts.info("Your account has been created.");
            Navigator.goTo("UserHome");
        } catch (SQLIntegrityConstraintViolationException e) {
            Alerts.error("That name, e-mail or phone number is already registered.");
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // This method navigates back to the login view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("LogIn");
    }
}
