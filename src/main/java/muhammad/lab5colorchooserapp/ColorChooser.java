// Main package for the application
package muhammad.lab5colorchooserapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Main class for the Color Chooser app, extends JavaFX Application
public class ColorChooser extends Application {
    // This method is called when the application starts
    @Override
    public void start(Stage stage) throws Exception {
        // Load the UI layout from the FXML file
        Parent root = FXMLLoader.load(getClass().getResource("color_chooser.fxml"));
        // Create a new scene with the loaded layout
        Scene scene = new Scene(root);
        // Set the window title
        stage.setTitle("Color Chooser");
        // Set the scene to the stage (window)
        stage.setScene(scene);
        // Show the window
        stage.show();
    }

    // Main method to launch the application
    public static void main(String[] args) {
        launch(args);
    }
}
