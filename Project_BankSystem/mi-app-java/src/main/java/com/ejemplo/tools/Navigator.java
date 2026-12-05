package com.ejemplo.tools;

import java.io.IOException; //For handling input/output exceptions when loading FXML files.
import java.io.UncheckedIOException; //For wrapping checked IOExceptions in an unchecked exception to avoid mandatory exception handling in the calling code.
import java.net.URL; //For locating resources such as FXML files and stylesheets.

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

//Class that manages navigation between different screens in the application.
public final class Navigator {

    // All the resource paths are written only here (inside src/main/resources).
    private static final String PAGES = "/pages/";
    private static final String STYLESHEET = "/styles/styles.css";

    private static Stage stage;

    private Navigator() {
    }

    //Calls the init method to set the primary stage of the application.
    public static void init(Stage primaryStage) {
        stage = primaryStage;
    }

    //Changes the current scene to the specified FXML page and returns its controller.
    public static <Template> Template goTo(String page) {
        String path = PAGES + page + ".fxml";

        try {
            FXMLLoader loader = new FXMLLoader(resource(path));
            Parent root = loader.load();

            if (stage.getScene() == null) {
                Scene scene = new Scene(root, 800, 600);
                scene.getStylesheets().add(stylesheet());
                stage.setScene(scene);
                stage.show();

            //Recicle the existing scene to avoid creating a new one each time.
            } else {
                stage.getScene().setRoot(root);
            }
            return loader.getController();
        } catch (IOException e) {
            throw new UncheckedIOException("Error during loading " + path, e);
        }
    }

    // Address of the CSS file, also used by the alert windows.
    public static String stylesheet() {
        return resource(STYLESHEET).toExternalForm();
    }

    // Fails with a clear message if a path is wrong.
    private static URL resource(String path) {
        URL url = Navigator.class.getResource(path);
        if (url == null) {
            throw new IllegalStateException("File not found: src/main/resources" + path);
        }
        return url;
    }
}
