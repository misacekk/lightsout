module com.example.lightsoutpobuda {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lightsoutpobuda to javafx.fxml;
    exports com.example.lightsoutpobuda;
}