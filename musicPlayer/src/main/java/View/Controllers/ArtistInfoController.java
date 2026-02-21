package View.Controllers;

import Controller.Accounts.ListenerController;
import Exceptions.LoginException.NotLoginUserException;
import Model.Accounts.Artists.ArtistModel;
import Model.Database.Database;
import View.scenes.ReportArtist;
import View.scenes.ShowArtists;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ArtistInfoController implements Initializable {

    public static ArtistModel artist;

    @FXML
    private Label bio;

    @FXML
    private Label birthdayLabel;

    @FXML
    private Label birthday_lbl;

    @FXML
    private AnchorPane cell1;

    @FXML
    private AnchorPane cell2;

    @FXML
    private AnchorPane cell3;

    @FXML
    private AnchorPane cell4;

    @FXML
    private Label emailLabel;

    @FXML
    private Label email_lbl;

    @FXML
    private Button follow_btn;

    @FXML
    private Label follower_lbl;

    @FXML
    private HBox headerHbox;

    @FXML
    private GridPane infoGrid;

    @FXML
    private VBox mainVbox;

    @FXML
    private Label nameLabel;

    @FXML
    private Label name_lbl;

    @FXML
    private ImageView profilePicture;

    @FXML
    private Button reporet_btn;


    @FXML
    private VBox root;

    @FXML
    private ScrollPane scroll;

    @FXML
    private Label username_lbl;


    @FXML
    private Label allAudio_lbl;

    @FXML
    private VBox audioVbox;


    @FXML
    void follow(ActionEvent event) {
        try {
            followArtist();
        }
        catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }


    @FXML
    void report(ActionEvent event) {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        ReportArtisController.artist = artist;
        ReportArtist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            new ReportArtist().report();
        }
        catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }

    public void followArtist() throws Exception {
        ListenerController.getListenerController().followArtist(artist.getUsername());
        setFollowerCount();
    }

    public void setFollowerCount(){
        follower_lbl.setText("Followers : " + artist.getFollowersCount());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ShowAudiosController.audios = ListenerController.getListenerController().filterByArtist(artist.getFullName());
        FXMLLoader showAudio = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));

        username_lbl.setText(artist.getUsername());
        name_lbl.setText(artist.getFullName());
        email_lbl.setText(artist.getEmail());
        birthday_lbl.setText(artist.getBirthday().toString());
        bio.setText(artist.getBio());
        follower_lbl.setText("Followers : " + artist.getFollowersCount());

        if (!artist.getProfilePicture().isEmpty()){
            Image image = new Image("file:" + artist.getProfilePicture());
            profilePicture.setImage(image);
        }

        try {
            audioVbox.getChildren().add(showAudio.load());

            root.getChildren().add(playBar.load());

            PlayBarController.playBar = playBar.getController();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
