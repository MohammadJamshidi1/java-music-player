package View.scenes;

import Controller.Accounts.ListenerController;
import Model.Audios.AudioModel;
import View.Controllers.ShowAudiosController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.util.List;

public class ArtistHomePage {

    public static Stage stage;

    public void homePage() throws IOException {

        AnchorPane base = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml")).load();

        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("loginNavbar.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));

        VBox vBox = new VBox();


        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());


        vBox.setAlignment(Pos.CENTER);

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();

    }
}
