module com.example.charactercounter {

    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.charactercounter to javafx.fxml;
    exports com.example.charactercounter;
}