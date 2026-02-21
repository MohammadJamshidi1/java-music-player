package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.AudioModel;
import Model.Audios.MusicModel;
import Model.Audios.PlaylistModel;
import View.scenes.SelectPlaylist;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.control.ProgressBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.musicplayer.HelloApplication;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class PlayBarController implements Initializable {

    public static PlayBarController playBarController;

    public static List<AudioModel> audios;

    public static PlayMusicController controller;
    private ArrayList<MediaPlayer> audiosList = new ArrayList<>();

    public static PlayBarController playBar;
    public static MediaPlayer audio;

    public static GridPane grid;

    public static ImageView prePlay;
    public static ImageView prePause;

    public static PlaylistModel playlist;

    public static int audioIndex = 0;

    private boolean isPlay = false;

    private boolean move = true;

    @FXML
    private HBox hbox;

    @FXML
    private Label addToPlaylist;

    @FXML
    private AnchorPane likePane;

    @FXML
    private ImageView like_red;

    @FXML
    private ImageView like_white;

    @FXML
    private ImageView next_btn;

    @FXML
    private ImageView play_btn;

    @FXML
    private AnchorPane play_pause_pane;

    @FXML
    private ImageView previous;

    @FXML
    private ImageView pause_btn;

    @FXML
    private AnchorPane root;

    @FXML
    private ProgressBar progressBar;


    @FXML
    private Slider slider;


    @FXML
    void play(MouseEvent event) {
        playAudio();
    }

    @FXML
    void pause(MouseEvent event) {
        pauseAudio();
    }

    @FXML
    void next(MouseEvent event) {
        playNext();
    }

    @FXML
    void previous(MouseEvent event) {
        playPrevious();
    }


    @FXML
    void addToPlaylist(MouseEvent event) {

        SelectPlaylist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ListenerModel user = ListenerController.getListenerController().user;

        if (user == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Not Login User");
            alert.setContentText("You Should Login First");

            alert.showAndWait();

        }
        else {
            SelectPlaylistController.user = user;
            SelectPlaylistController.audio = audios.get(audioIndex);
            SelectPlaylistController.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            SelectPlaylist selectPlaylist = new SelectPlaylist();
            try {
                selectPlaylist.selectPlaylist();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }


    }

    @FXML
    void disLike(MouseEvent event) {

        showPlayButton(like_white, like_red);
    }

    @FXML
    void like(MouseEvent event) {
       likeAudio();
    }

    public void likeAudio(){
        try {
            ListenerController.getListenerController().likeAudio(audios.get(audioIndex).getID());
            showPlayButton(like_white, like_red);
            showPauseButton(like_white, like_red);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }

    private void showPauseButton(Node first, Node second) {
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();

        FaT.setNode(first);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(1.0);
        FaT.setToValue(0);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(second);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(0);
        FaT2.setToValue(1);
        FaT2.setAutoReverse(false);
        FaT2.play();

        first.setDisable(true);
        second.setDisable(false);

    }

    private void showPlayButton(Node first, Node second) {
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();
        FaT.setNode(first);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(0);
        FaT.setToValue(1);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(second);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(1);
        FaT2.setToValue(0);
        FaT2.setAutoReverse(false);
        FaT2.play();

        first.setDisable(false);
        second.setDisable(true);
    }

    public void playAudio() {

        getPlayPause();
        if (audio != null) {
            audio.pause();
        }

        audio = audiosList.get(audioIndex);

        if (prePlay != null && prePause != null) {
            showPauseButton(prePlay, prePause);
        }
        showPauseButton(play_btn, pause_btn);

        audio.play();

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            audio.setStartTime(new Duration(0));
            if (audioIndex < audiosList.size()) {
                audioIndex++;
            } else {
                audioIndex = 0;
            }
            PlayMusicController.audio = audios.get(audioIndex);
            if (controller != null){
                controller.setAudioInfo();
            }

            showPlayButton(prePlay , prePause);
            getPlayPause();
            showPauseButton(prePlay , prePause);

            playAudio();
        });

        audio.currentTimeProperty().addListener((p, o, n) -> {;
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move) {
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });


        isPlay = true;

    }

    public void playNext() {
        if (!isPlay) {
            getPlayPause();
            showPauseButton(play_btn, pause_btn);
            isPlay = true;
        } else {
            showPlayButton(prePlay, prePause);
            audio.stop();
            audio.setStartTime(new Duration(0));
        }

        if (audioIndex < audiosList.size() - 1) {
            audioIndex++;
        } else {
            audioIndex = 0;
        }
        audio = audiosList.get(audioIndex);

        audio.currentTimeProperty().addListener((p, o, n) -> {
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move) {
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            audio.setStartTime(new Duration(0));
            if (audioIndex < audiosList.size()) {
                audioIndex++;
            } else {
                audioIndex = 0;
            }
            audio = audiosList.get(audioIndex);
            audio.play();

        });
        audio.play();

        PlayMusicController.audio = audios.get(audioIndex);
        if (controller != null) {
            controller.setAudioInfo();
        }

        getPlayPause();
        showPauseButton(prePlay, prePause);
    }

    public void playPrevious() {
        if (!isPlay) {
            showPauseButton(play_btn, pause_btn);
            isPlay = true;
        } else {
            showPlayButton(prePlay, prePause);
            audio.stop();
            audio.setStartTime(new Duration(0));
        }

        if (audioIndex > 0) {
            audioIndex--;
        } else {
            audioIndex = audiosList.size() - 1;
        }
        audio = audiosList.get(audioIndex);

        audio.currentTimeProperty().addListener((p, o, n) -> {
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move) {
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            audio.setStartTime(new Duration(0));
            if (audioIndex < audiosList.size()) {
                audioIndex++;
            } else {
                audioIndex = 0;
            }
            audio = audiosList.get(audioIndex);
            audio.play();

        });
        audio.play();

        PlayMusicController.audio = audios.get(audioIndex);
        if (controller != null) {
            controller.setAudioInfo();
        }


        getPlayPause();
        showPauseButton(prePlay, prePause);
    }

    public void pauseAudio() {
        getPlayPause();

        showPlayButton(prePlay, prePause);
        showPlayButton(play_btn, pause_btn);

        pause_btn.setDisable(true);
        play_btn.setDisable(false);

        prePause.setDisable(true);
        prePlay.setDisable(false);
        audio.pause();

        isPlay = false;

    }

    @FXML
    void MouseEnter(MouseEvent event) {
        slider.setVisible(true);
        progressBar.setDisable(true);

    }


    @FXML
    void mouseExit(MouseEvent event) {
        slider.setVisible(false);
        progressBar.setDisable(false);
        move = true;
    }

    @FXML
    void mouseRelease(MouseEvent event) {
        move = false;
        audio.pause();
        System.out.println();
        audio.setStartTime(Duration.minutes(slider.getValue()));
        audio.play();
        if (!isPlay){
            showPauseButton(play_btn , pause_btn);
            isPlay = true;
        }

    }


    @FXML
    void mouseClick(MouseEvent event) {
        slider.getValue();
    }


    private void getPlayPause() {
        if (grid != null) {
            HBox hBox = (HBox) grid.getChildren().get(audioIndex);

            AnchorPane pane = (AnchorPane) hBox.getChildren().getLast();
            prePlay = (ImageView) pane.getChildren().getFirst();
            prePause = (ImageView) pane.getChildren().getLast();
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        for (AudioModel audio : audios) {

            File file = new File(audio.getAudioLink());

            Media music = null;

            try {
                music = new Media(file.toURI().toURL().toExternalForm());
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
            MediaPlayer mediaPlayer = new MediaPlayer(music);
            audiosList.add(mediaPlayer);

        }
    }
}
