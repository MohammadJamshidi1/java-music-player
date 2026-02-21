package View.Controllers;

import Controller.Accounts.ListenerController;
import Exceptions.LoginException.NotLoginUserException;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.AudioModel;
import Model.Audios.PlaylistModel;
import View.scenes.PlayMusic;
import View.scenes.ShowPlaylistAudio;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class SelectPlaylistController implements Initializable {

    public static Stage stage;

    public static ListenerModel user;

    public static AudioModel audio;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        ArrayList<PlaylistModel> playlists = user.getPlaylists();

        GridPane playlistGrid = new GridPane();

        playlistGrid.setVgap(30);
        playlistGrid.setHgap(35);

        scroll.setContent(playlistGrid);

        int playlistIndex = 0;
        for (int i = 0; i < playlists.size(); i++) {
            for (int j = 0; j < 3; j++) {
                try {
                    if (playlistIndex >= playlists.size()){
                        break;
                    }
                    PlaylistModel playlist = playlists.get(playlistIndex);
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showPlaylist.fxml"));
                    VBox vBox = fxmlLoader.load();

                    vBox.setStyle("-fx-cursor: hand;");

                    Label label = (Label) vBox.getChildren().get(1);

                    label.setText(playlist.getPlayListName());

                    playlistIndex++;

                    playlistGrid.add(vBox , j , i);

                    vBox.setOnMouseClicked(event -> {
                        NavbarController.scene = ((Node) event.getSource()).getScene();

                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

                        alert.setTitle("Add Audio");
                        alert.setHeaderText("Do You want to add Audio to \"" + playlist.getPlayListName() + "\" playlist");
                        alert.showAndWait();

                        if (alert.getResult().getText().equals("OK")) {

                            if (playlist != null){
                                playlist.addAudio(audio);
                                Alert alert1 = new Alert(Alert.AlertType.INFORMATION);

                                alert1.setHeaderText("Audio added to playlist");

                                alert1.showAndWait();

                                PlayMusic.stage = stage;
                                try {
                                    new PlayMusic().playMusic();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }

                    });

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }

    }
}
