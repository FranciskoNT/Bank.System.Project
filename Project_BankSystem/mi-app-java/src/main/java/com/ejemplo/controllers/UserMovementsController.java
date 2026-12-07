package com.ejemplo.controllers;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

import com.ejemplo.dao.UserMovementsDAO;
import com.ejemplo.models.Movement;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

// Shows to the admin all the movements (deposits and transfers) of one client.
public class UserMovementsController {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML private Label lblTitle;
    @FXML private TableView<Movement> tblMovements;
    @FXML private TableColumn<Movement, String> colDate;
    @FXML private TableColumn<Movement, String> colType;
    @FXML private TableColumn<Movement, String> colAccount;
    @FXML private TableColumn<Movement, String> colAmount;

    private final UserMovementsDAO userMovementsDAO = new UserMovementsDAO();
    private int userId;

    @FXML
    public void initialize() {
        colDate.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getDate().format(FORMAT)));
        colType.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getType()));
        colAccount.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getOtherAccount()));
        colAmount.setCellValueFactory(row -> new SimpleStringProperty("$" + row.getValue().getAmount().toPlainString()));
    }

    // Called by UserDetailController after opening this screen.
    public void showMovements(int userId, String userName) {
        this.userId = userId;
        lblTitle.setText("Movements of " + userName);
        try {
            tblMovements.setItems(FXCollections.observableArrayList(userMovementsDAO.history(userId)));
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // Returns to the profile of the same user.
    @FXML
    private void goBack() {
        UserDetailController detail = Navigator.goTo("UserDetail");
        detail.showUser(userId);
    }
}