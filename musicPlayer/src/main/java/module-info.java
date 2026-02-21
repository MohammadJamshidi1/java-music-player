module org.example.musicplayer {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens org.example.musicplayer to javafx.fxml;
    exports org.example.musicplayer;
    exports View.scenes;
    opens View.scenes to javafx.fxml;
    exports View.Controllers;
    opens View.Controllers to javafx.fxml;
}