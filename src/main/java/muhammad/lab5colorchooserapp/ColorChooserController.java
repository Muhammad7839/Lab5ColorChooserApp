// This is the package name for the project
package muhammad.lab5colorchooserapp;

// Import JavaFX classes for UI controls and color
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

// Controller class for the Color Chooser app
public class ColorChooserController {
    // Sliders for Red, Green, Blue, and Alpha values
    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;

    // Text fields to show the values of the sliders
    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;

    // Rectangle to display the chosen color
    @FXML private Rectangle colorRectangle;

    // This method runs when the UI is loaded
    public void initialize() {
        // Connect each text field to its slider so they show the same value
        Bindings.bindBidirectional(redTextField.textProperty(), redSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());
        Bindings.bindBidirectional(greenTextField.textProperty(), greenSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());
        Bindings.bindBidirectional(blueTextField.textProperty(), blueSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());
        Bindings.bindBidirectional(alphaTextField.textProperty(), alphaSlider.valueProperty(), new javafx.util.converter.NumberStringConverter());

        // Change the rectangle's color when any slider value changes
        colorRectangle.fillProperty().bind(Bindings.createObjectBinding(
                () -> Color.rgb(
                        (int) redSlider.getValue(),   // Red value
                        (int) greenSlider.getValue(), // Green value
                        (int) blueSlider.getValue(),  // Blue value
                        alphaSlider.getValue()        // Alpha (opacity) value
                ),
                redSlider.valueProperty(),
                greenSlider.valueProperty(),
                blueSlider.valueProperty(),
                alphaSlider.valueProperty()
        ));
    }
}
