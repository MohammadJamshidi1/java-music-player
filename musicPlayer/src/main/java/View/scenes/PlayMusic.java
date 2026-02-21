package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import View.Controllers.PlayBarController;
import View.Controllers.PlayMusicController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class PlayMusic {

    public static Stage stage;

    public void playMusic() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("playMusic.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("PlayMusicPlayBar.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        PlayBarController.controller = fxmlLoader.getController();
        PlayBarController.playBarController = playBar.getController();

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setTitle("Playlist");
        stage.setScene(scene);
        stage.show();
    }
}
