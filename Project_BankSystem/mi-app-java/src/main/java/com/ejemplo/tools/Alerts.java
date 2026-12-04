package com.ejemplo.tools;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public final class Alerts {

    private Alerts() {
    }

    public static void error(String message) {
        create(Alert.AlertType.ERROR, "Error", message).showAndWait();
    }

    public static void info(String message) {
        create(Alert.AlertType.INFORMATION, "Information", message).showAndWait();
    }

    public static boolean confirm(String message) {
        return create(Alert.AlertType.CONFIRMATION, "Confirm", message)
                .showAndWait()
                .filter(button -> button == ButtonType.OK)
                .isPresent();
    }

    //For SQL errors: the detail goes to the console, the user sees a simple message.
    public static void databaseError(Exception e) {
        e.printStackTrace();
        error("There was a problem with the database. Check the console for details.");
    }

    private static Alert create(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.getDialogPane().getStylesheets().add(Navigator.stylesheet());
        return alert;
    }
}
