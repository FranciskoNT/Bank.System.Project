package com.ejemplo.Controllers;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.event.ActionEvent;
import com.ejemplo.tools.Navigator;

public class MainController {
    
    public void greet(){
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Test Window uwu");
        alert.setContentText("Welcome beauty nwn");
        alert.showAndWait();
    }

    public void goToProductView(ActionEvent event) {
        Navigator.goTo(event, "ProductsView");
    }
}
