package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import View.Controllers.PlayBarController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class AllAudios {

    public static Stage stage;

    public void allAudios() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setTitle("All Audio");
        stage.setMaxWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }
}
