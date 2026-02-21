package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.AudioModel;
import Model.Audios.PlaylistModel;
import Model.Database.Database;
import View.scenes.PlayMusic;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ShowAudiosController implements Initializable {

    public static List<AudioModel> audios;

    public static PlaylistModel playlist;
    private boolean audioPlay = false;

    public static boolean addToPlaylist = false;
    private static int index ;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        GridPane grid = new GridPane();
        PlayBarController.grid = grid;
        grid.setVgap(10);
        scroll.setContent(grid);
        grid.setStyle("-fx-background-color: #191a10");
        scroll.setStyle("-fx-background-color: #191a10");

        PlayBarController.audios = audios;
        try {
            for (int i = 0 ; i < audios.size() ; i++){
                AudioModel audio = audios.get(i);
                FXMLLoader audioDetail;
                Label addAudio;
                if (addToPlaylist){
                    audioDetail = new FXMLLoader(HelloApplication.class.getResource("audioDetailAddPlaylist.fxml"));
                }
                else {
                    audioDetail = new FXMLLoader(HelloApplication.class.getResource("audioDetail.fxml"));
                }
                HBox hBox = audioDetail.load();

                if (!(audio.getCover().isEmpty())) {
                    ImageView cover = (ImageView) hBox.getChildren().getFirst();
                    Image coverImage = new Image("file:" + audio.getCover());

                    cover.setImage(coverImage);

                }

                Label audioName = (Label) hBox.getChildren().get(1);
                audioName.setText(audio.getAudioName());

                Label artistName = (Label) hBox.getChildren().get(2);
                artistName.setText(audio.getArtistName());

                if (addToPlaylist){
                    addAudio = (Label) hBox.getChildren().get(3);
                    addAudio.setOnMouseClicked(event -> {

                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

                        alert.setTitle("Add Audio");
                        alert.setHeaderText("Do You want to add \"" + audio.getAudioName() + "\" to this playlist");
                        alert.showAndWait();

                        if (alert.getResult().getText().equals("OK")){
                            playlist.addAudio(audio);
                        }

                    });
                }

                AnchorPane pane = (AnchorPane) hBox.getChildren().getLast();
                ImageView play = (ImageView) pane.getChildren().getFirst();
                ImageView pause = (ImageView) pane.getChildren().getLast();

                audioName.setOnMouseClicked(event -> {
                    NavbarController.scene = ((Node) event.getSource()).getScene();

                    try {
                        PlayMusicController.audio = audio;
                        PlayMusic.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                        PlayMusic playMusic = new PlayMusic();
                        playMusic.playMusic();
                        PlayBarController.audioIndex = GridPane.getRowIndex(hBox);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    ;
                });

                play.setOnMouseClicked(event -> {

                    if (PlayBarController.audio != null){
                        PlayBarController.audio.pause();
                        showPlayButton(PlayBarController.prePlay , PlayBarController.prePause);
                    }

                    PlayBarController.prePlay = play;
                    PlayBarController.prePause = pause;
                    PlayBarController.audioIndex = GridPane.getRowIndex(hBox);
                    PlayBarController.playBar.playAudio();
                    showPauseButton(play , pause);

                });

                pause.setOnMouseClicked(event -> {
                        PlayBarController.audioIndex = index;
                        PlayBarController.playBar.pauseAudio();
                        showPlayButton(play , pause);
                });


                grid.add(hBox , 0 , i);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    private void showPauseButton(ImageView play , ImageView pause){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();

        FaT.setNode(play);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(1.0);
        FaT.setToValue(0);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(pause);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(0);
        FaT2.setToValue(1);
        FaT2.setAutoReverse(false);
        FaT2.play();

        play.setDisable(true);
        pause.setDisable(false);

    }

    private void showPlayButton(ImageView play , ImageView pause){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();
        FaT.setNode(play);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(0);
        FaT.setToValue(1);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(pause);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(1);
        FaT2.setToValue(0);
        FaT2.setAutoReverse(false);
        FaT2.play();

        play.setDisable(false);
        pause.setDisable(true);
    }

}
