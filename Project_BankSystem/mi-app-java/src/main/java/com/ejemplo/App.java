package com.ejemplo;

import com.ejemplo.tools.Navigator;

import javafx.application.Application; //For use of Application in the JavaFX application
import javafx.stage.Stage; //For use of Stage in the JavaFX application

// The central application class that initializes the JavaFX application and sets up the main stage. It starts by displaying the Start screen, which checks the database connection.
public class App extends Application {

    // Override that initializes the JavaFX application, sets the title of the main stage, and navigates to the Start screen.
    @Override
    public void start(Stage stage) {
        stage.setTitle("Bank System");
        Navigator.init(stage);
        // The Start screen checks the database connection.
        Navigator.goTo("Start");
    }

    // The main method that launches the JavaFX application.
    public static void main(String[] args) {
        launch();
    }
}
 