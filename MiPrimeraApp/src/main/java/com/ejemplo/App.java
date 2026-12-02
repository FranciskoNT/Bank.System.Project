package com.ejemplo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;
import java.sql.Connection;
import com.ejemplo.DataBase.DataBaseConnect;

// JavaFX App

public class App extends Application {

    @Override
    public void start(Stage stage) {
        try{
            Connection connection = DataBaseConnect.connect();
            System.out.println("Connection successful: " + connection);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Connection failed: " + e.getMessage());
        }

        VBox layout = new VBox();
        layout.setSpacing(5);
        layout.setAlignment(Pos.CENTER);

        Label lblName = new Label();
        lblName.setText("Name: ");
        TextField inputName = new TextField();
        inputName.setMaxWidth(200);

        Label lblEmail = new Label();
        lblEmail.setText("Email: ");
        TextField inputEmail = new TextField();
        inputEmail.setMaxWidth(200);

        Label lblPhone = new Label();
        lblPhone.setText("Phone: ");
        TextField inputPhone = new TextField();
        inputPhone.setMaxWidth(200);

        Label lblPassword = new Label();
        lblPassword.setText("Password: ");
        TextField inputPassword = new TextField();
        inputPassword.setMaxWidth(200);

        Label lblPasswordConfirm = new Label();
        lblPasswordConfirm.setText("Confirm Password: ");
        TextField inputPasswordConfirm = new TextField();
        inputPasswordConfirm.setMaxWidth(200);

        Button btnSave = new Button("Save");
        btnSave.setOnAction(e -> {
           
            btnSave.setDisable(true);
            Alert notification = new Alert(Alert.AlertType.ERROR);
            Alert notificationSuccess = new Alert(Alert.AlertType.INFORMATION);
            String name = inputName.getText().toLowerCase().trim();
            String validate = "^[a-z]+$";

            if (name.length() == 3 || name.length() > 20 || !name.matches(validate)) {
                notification.setTitle("Invalid Name");
                notification.setContentText("The name is invalid, remeber, only names upper to 3 and lower than 20 characters are allowed");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }
            String email = inputEmail.getText();
            String regexEmail = "^[^@\\s]+@[^@.\\s]+(?:\\.(?:com|net|mx))$";

            if (!email.matches(regexEmail)) {
                notification.setTitle("Invalid Email");
                notification.setContentText("The email is invalid.");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }
            String phone = inputPhone.getText();
            String regexPhone = "^[0-9]{10}$";

            if (!phone.matches(regexPhone)) {
                notification.setTitle("Invalid Phone");
                notification.setContentText("The phone number is invalid, it must be exactly 10 digits.");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }
            String password = inputPassword.getText();
            String passwordConfirm = inputPasswordConfirm.getText();
            String regexPassword = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

            if (!password.matches(regexPassword) || !password.equals(passwordConfirm)) {
                notification.setTitle("Invalid Password");
                notification.setContentText("The password is invalid, remember, it must be at least 8 characters long and include uppercase, lowercase, numbers, and special characters.");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }
           //Information will be saved here if the validations are correct
            notificationSuccess.setTitle("User registered uwu");
            notificationSuccess.setContentText("The user has been registered successfully.");
            notificationSuccess.showAndWait();
           
        });
        layout.getChildren().addAll(lblName, inputName, lblEmail, inputEmail, lblPhone, inputPhone, lblPassword, inputPassword, lblPasswordConfirm, inputPasswordConfirm, btnSave);
        layout.setSpacing(20);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/pages/LogIn.fxml"));
        Parent root;

        try {
            root = loader.load();
        } catch (IOException e) {
            System.out.println(e.getStackTrace());
            System.out.println("The file isn't working");
            return;
        }

        FXMLLoader loader1 = new FXMLLoader(getClass().getResource("/pages/LogIn.fxml"));
        Parent root1;

        try {
            root1 = loader1.load();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("The file isn't working");
            return;
        }

        FXMLLoader loader2 = new FXMLLoader(getClass().getResource("/pages/SignUp.fxml"));
        Parent root2;

        try {
            root2 = loader2.load();
        } catch (IOException e) {
            System.out.println(e.getStackTrace());
            System.out.println("The file isn't working");
            return;
        }
        


        Scene scene = new Scene(root, 800, 400);
        scene.getStylesheets().add(getClass().getResource("/pages/styles.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
