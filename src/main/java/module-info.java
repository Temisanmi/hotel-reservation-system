module com.example.newtutorial {
    requires javafx.controls;
    requires javafx.fxml;


    opens JavaFx.Codes to javafx.fxml;
    exports JavaFx.Codes;
}