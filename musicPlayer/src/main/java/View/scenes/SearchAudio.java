package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import View.Controllers.PlayBarController;
import View.Controllers.ShowAudiosController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class SearchAudio {

    public static Stage stage;
    public void search(){
        try {
            FXMLLoader navbar;
            if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
                navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
            }
            else {
                navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
            }
            FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
            FXMLLoader showAudios = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("searchPage.fxml"));

            VBox vBox = new VBox();
            AnchorPane base = fxmlLoader.load();
            AnchorPane audios = showAudios.load();
            base.getChildren().add(audios);
            vBox.getChildren().add(navbar.load());
            vBox.getChildren().add(base);
            vBox.getChildren().add(playBar.load());

            PlayBarController.playBar = playBar.getController();

            vBox.setAlignment(Pos.CENTER);

            vBox.setStyle("-fx-background-color: #191a10");

            Scene scene = new Scene(vBox);

            stage.setMinWidth(900);
            stage.setMinHeight(700);
            stage.setTitle("Search");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
