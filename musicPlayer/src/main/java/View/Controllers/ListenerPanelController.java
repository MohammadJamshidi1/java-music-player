package View.Controllers;

import Controller.Accounts.AccountController;
import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import Model.Accounts.AccountsModel;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.PlaylistModel;
import View.scenes.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

public class ListenerPanelController implements Initializable {

    public static ListenerPanelController controller;
    private static Stage stage;

    @FXML
    private Label birthdayLabel;

    @FXML
    private Label birthday_lbl;

    @FXML
    private Label creditLabel;

    @FXML
    private Label credit_lbl;

    @FXML
    private Label emailLabel;

    @FXML
    private Label email_lbl;

    @FXML
    private Label following_lbl;

    @FXML
    private Button getPremium_btn;

    @FXML
    private GridPane infoGrid;

    @FXML
    private HBox mainHbox;

    @FXML
    private Label nameLabel;

    @FXML
    private Label name_lbl;

    @FXML
    private Button newPlaylist_btn;

    @FXML
    private Label phone_lbl;

    @FXML
    private VBox playlistVbox;

    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;

    @FXML
    private Label subscription;

    @FXML
    private Label subscriptionLabel;

    @FXML
    private HBox usernameHbox;

    @FXML
    private Label username_lbl;



    @FXML
    void buyPremium(ActionEvent event) throws IOException {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        BuyPremium.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        new BuyPremium().buyPremiumPage();

    }

    @FXML
    void createPlaylist(ActionEvent event) throws Exception {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        CreateNewPlaylist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        new CreateNewPlaylist().newPlaylist();

    }




    public void setSubscription(){
        ListenerModel user = ListenerController.getListenerController().user;
        LocalDate userSubscription = user.getSubscriptionExpiration();
        if (userSubscription == null){
            subscription.setText("NO Subscription");
        }
        else {
            subscription.setText(userSubscription.toString());
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ListenerModel user = ListenerController.getListenerController().user;

        username_lbl.setText(user.getUsername());
        name_lbl.setText(user.getFullName());
        email_lbl.setText(user.getEmail());
        phone_lbl.setText(user.getPhoneNumber());
        birthday_lbl.setText(user.getBirthday().toString());
        credit_lbl.setText("" + user.getCredit());
        LocalDate userSubscription = user.getSubscriptionExpiration();
        following_lbl.setText("Following : " + user.getFollowingList().size());
        if (userSubscription == null){
            subscription.setText("NO Subscription");
        }
        else {
            subscription.setText(userSubscription.toString());
        }

        GridPane playlistGrid = new GridPane();

        playlistGrid.setVgap(30);
        playlistGrid.setHgap(35);

        scroll.setContent(playlistGrid);

        ArrayList<PlaylistModel> playlists = user.getPlaylists();

        following_lbl.setOnMouseClicked(event -> {
            ShowArtistsController.artists = user.getFollowingList();
            ShowArtists.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            try {
                new ShowArtists().showArtists();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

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
                        try {
                            ShowAudiosController.playlist = playlist;
                            ShowPlaylistAudio.audios = playlist.getAudioList();
                            ShowPlaylistAudio.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            ShowPlaylistAudio ShowPlaylist = new ShowPlaylistAudio();
                            ShowPlaylist.playlistAudios();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }
}
