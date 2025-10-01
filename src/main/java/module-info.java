module muhammad.lab5colorchooserapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens muhammad.lab5colorchooserapp to javafx.fxml;
    exports muhammad.lab5colorchooserapp;
}