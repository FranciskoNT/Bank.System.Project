package com.ejemplo.tools;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.stage.Stage;

public class Navigator {
    private static String basePath = "/pages/";

    public static void goTo(ActionEvent go, String viewName) {
        String fullPath = basePath + viewName + ".fxml";

        try {
            FXMLLoader loader = new FXMLLoader(Navigator.class.getResource(fullPath));
            Parent newView = loader.load();
            Stage stage = (Stage) ((Node) go.getSource()).getScene().getWindow();
            stage.getScene().setRoot(newView);
        } catch (Exception e) {
        e.printStackTrace();
        System.out.println("Error loading view: " + fullPath);
        }
    }
}
