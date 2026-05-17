module org.example.deg {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;   // ДОДАЛИ для AudioClip

    opens org.example.deg to javafx.fxml;
    exports org.example.deg;
}
