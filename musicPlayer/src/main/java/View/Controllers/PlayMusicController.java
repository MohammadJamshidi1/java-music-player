package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.AudioModel;
import Model.Audios.MusicModel;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class PlayMusicController implements Initializable {

    public static AudioModel audio;

    @FXML
    private Label Artist_lbl;

    @FXML
    private ImageView AudioCover;

    @FXML
    private Label AudioName_lbl;

    @FXML
    private VBox infoVbox;

    @FXML
    private Label lyric;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    public void setAudioInfo(){
        Artist_lbl.setText(audio.getArtistName());
        AudioName_lbl.setText(audio.getAudioName());

        if (audio instanceof MusicModel music){
            if (!music.getLyrics().isEmpty()){
                lyric.setText(music.getLyrics());
            }
            Image image = new Image("file:" + music.getCover());
            AudioCover.setImage(image);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setAudioInfo();
    }
}
