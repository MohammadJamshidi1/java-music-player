package View.scenes;

import Model.Audios.AudioModel;
import View.Controllers.PlayBarController;
import View.Controllers.ShowAudiosController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.util.ArrayList;

public class ShowPlaylistAudio {

    public static ArrayList<AudioModel> audios;

    public static Stage stage;

    public void playlistAudios() throws IOException {
        ShowAudiosController.audios = audios;
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        VBox vBox = new VBox();

        Button addAudio = new Button("Add Audio");

        addAudio.setStyle("-fx-background-color: #439f3d;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-border-width: 0;\n" +
                "    -fx-padding: 5px 10px;\n" +
                "    -fx-background-radius: 20;\n" +
                "-fx-cursor: hand;");

        addAudio.setPrefSize(100 , 40);

        vBox.setStyle("-fx-background-color: #191a10");

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(addAudio);
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        VBox.setMargin(addAudio , new Insets(0 , 0 , 0 , 50));

        PlayBarController.playBar = playBar.getController();

        addAudio.setOnAction(event -> {
            AddAudioToPlaylist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            AddAudioToPlaylist add = new AddAudioToPlaylist();
            try {
                add.addAudio();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Scene scene = new Scene(vBox);
        stage.setTitle("Playlist");
        stage.setMinWidth(900);
        stage.setMinHeight(800);
        stage.setScene(scene);
        stage.show();
    }
}
