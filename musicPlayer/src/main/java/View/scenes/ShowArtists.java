package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import View.Controllers.PlayBarController;
import View.Controllers.ShowArtistsController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class ShowArtists {

    public static Stage stage;

    public void showArtists() throws IOException {

        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        FXMLLoader showArtists = new FXMLLoader(HelloApplication.class.getResource("showArtists.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("firstPage.fxml"));

        VBox vBox = new VBox();


        AnchorPane base = fxmlLoader.load();
        AnchorPane audiosShow = showArtists.load();

        base.getChildren().add(audiosShow);
        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();

        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox);

        ShowArtistsController.scene = scene;

        vBox.setStyle("-fx-background-color: #191a10");

        stage.setMinWidth(900);
        stage.setMaxHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();
    }
}
