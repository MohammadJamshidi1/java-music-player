package View.scenes;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class CreateNewPlaylist {

    public static Stage stage;
    public void newPlaylist() throws Exception {
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createPlaylist.fxml"));
        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        Scene scene = new Scene(vBox);
        stage.setTitle("Create Playlist");
        stage.setMinWidth(1000);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }
}
