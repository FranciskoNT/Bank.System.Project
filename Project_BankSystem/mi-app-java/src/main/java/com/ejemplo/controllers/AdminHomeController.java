package com.ejemplo.controllers;

import java.sql.SQLException;

import com.ejemplo.dao.AdminHomeDAO;
import com.ejemplo.models.User;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;

import javafx.beans.property.SimpleStringProperty; //For use of SimpleStringProperty in TableView
import javafx.collections.FXCollections; //For use of FXCollections in TableView
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

// This controller manages the admin home view, which displays a list of users and allows the admin to view their details or delete them.
public class AdminHomeController {

    @FXML private TableView<User> tblUsers;
    @FXML private TableColumn<User, String> colName;
    @FXML private TableColumn<User, String> colAccount;
    @FXML private TableColumn<User, String> colBalance;

    private final AdminHomeDAO adminHomeDAO = new AdminHomeDAO();

    // Initializes the table and loads the users from the database.
    @FXML
    public void initialize() {
        colName.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getName()));
        colAccount.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getAccountNumber()));
        colBalance.setCellValueFactory(row -> new SimpleStringProperty("$" + row.getValue().getBalance().toPlainString()));
        loadUsers();
    }

    // Opens the user detail view for the selected user.
    @FXML
    private void viewProfile() {
        User selected = selectedUser();
        if (selected == null) {
            return;
        }
        UserDetailController detail = Navigator.goTo("UserDetail");
        detail.showUser(selected.getId());
    }

    // Deletes the selected user after confirmation. The user can only be deleted if their balance is zero.
    @FXML
    private void deleteUser() {
        User selected = selectedUser();
        if (selected == null) {
            return;
        }
        if (!Alerts.confirm("Delete the user " + selected.getName() + "?")) {
            return;
        }
        try {
            if (adminHomeDAO.deleteClient(selected.getId())) {
                Alerts.info("User deleted.");
            } else {
                Alerts.error("The user cannot be deleted: the balance must be zero.");
            }
            loadUsers();
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // Logs out the current user and returns to the login view.
    @FXML
    private void logOut() {
        Session.logOut();
    }

    // Returns the currently selected user in the table, or null if no user is selected. Displays an error alert if no user is selected.
    private User selectedUser() {
        User selected = tblUsers.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alerts.error("Select a user first.");
        }
        return selected;
    }

    // Loads the user list from the database and populates the table. Displays a database error alert if an exception occurs.
    private void loadUsers() {
        try {
            tblUsers.setItems(FXCollections.observableArrayList(adminHomeDAO.findAllClients()));
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }
}
