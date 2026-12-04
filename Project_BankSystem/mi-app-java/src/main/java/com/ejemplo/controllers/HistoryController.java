package com.ejemplo.controllers;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

import com.ejemplo.dao.HistoryDAO;
import com.ejemplo.models.Movement;
import com.ejemplo.tools.Alerts;
import com.ejemplo.tools.Navigator;
import com.ejemplo.tools.Session;

import javafx.beans.property.SimpleStringProperty; //For use of SimpleStringProperty in TableView
import javafx.collections.FXCollections; //For use of FXCollections in TableView
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

// This controller manages the history view, which displays a list of movements for the currently logged-in user.
public class HistoryController {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML private TableView<Movement> tblHistory;
    @FXML private TableColumn<Movement, String> colDate;
    @FXML private TableColumn<Movement, String> colType;
    @FXML private TableColumn<Movement, String> colAccount;
    @FXML private TableColumn<Movement, String> colAmount;

    private final HistoryDAO historyDAO = new HistoryDAO();

    // Initializes the table and loads the movements for the currently logged-in user from the database.
    @FXML
    public void initialize() {
        colDate.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getDate().format(FORMAT)));
        colType.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getType()));
        colAccount.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getOtherAccount()));
        colAmount.setCellValueFactory(row -> new SimpleStringProperty("$" + row.getValue().getAmount().toPlainString()));

        try {
            tblHistory.setItems(FXCollections.observableArrayList(historyDAO.history(Session.user().getId())));
        } catch (SQLException e) {
            Alerts.databaseError(e);
        }
    }

    // Navigates back to the user home view, allowing the user to return to the previous screen.
    @FXML
    private void goBack() {
        Navigator.goTo("UserHome");
    }
}
