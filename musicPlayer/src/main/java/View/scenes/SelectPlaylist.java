package View.scenes;

import View.Controllers.ShowArtistsController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class SelectPlaylist {

    public static Stage stage;

    public void selectPlaylist() throws IOException {
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        FXMLLoader playlists = new FXMLLoader((HelloApplication.class.getResource("selectPlaylist.fxml")));


        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(playlists.load());

        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox);

        ShowArtistsController.scene = scene;

        vBox.setStyle("-fx-background-color: #191a10");

        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Select Playlist");
        stage.setScene(scene);
        stage.show();
    }


}
