package View.Controllers;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import Model.Accounts.AccountsModel;
import Model.Accounts.Artists.ArtistModel;
import Model.Audios.AudioModel;
import Model.Database.Database;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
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
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ShowArtistsController implements Initializable {

    public static Stage stage;

    public static Scene scene;

    public static List<ArtistModel> artists;


    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    public void showArtistInfo() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("artistInfo.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());

        vBox.getChildren().add(fxmlLoader.load());

        Scene scene = new Scene(vBox);
        stage.setMinHeight(600);
        stage.setTitle("Artist Information");
        stage.setScene(scene);
        stage.show();
        stage.setMinWidth(950);
        stage.setMaxWidth(950);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            if (artists == null){
                artists = findArtists();
            }
            GridPane grid = new GridPane();
            grid.setVgap(10);
            grid.setHgap(70);
            grid.setPadding(new Insets(20 , 0 , 0 , 20));
            scroll.setContent(grid);

            int artistIndex = 0;
            for (int i = 0 ; i < artists.size() ; i++){
                for (int j = 0; j < 3; j++) {
                    if (artistIndex >= artists.size()){
                        break;
                    }
                    FXMLLoader artistDetail = new FXMLLoader(HelloApplication.class.getResource("artistDetail.fxml"));

                    VBox vBox = artistDetail.load();
                    HBox hbox = (HBox) vBox.getChildren().get(0);
                    ImageView profilePicture = (ImageView) hbox.getChildren().get(0);
                    Label artistName = (Label) vBox.getChildren().get(1);
                    ArtistModel artist = artists.get(artistIndex);
                    artistName.setText(artist.getFullName());

                    if (!artist.getProfilePicture().isEmpty()){
                        Image image = new Image("file:" + artist.getProfilePicture());
                        profilePicture.setImage(image);
                    }

                    artistIndex++;

                    vBox.setOnMouseClicked(event -> {
                        NavbarController.scene = ((Node) event.getSource()).getScene();
                        try {
                            ArtistInfoController.artist = artist;
                            showArtistInfo();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

                    grid.add(vBox ,j , i);
                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private ArrayList<ArtistModel> findArtists(){
        ArrayList<ArtistModel> artists = new ArrayList<ArtistModel>();
        for (AccountsModel account : Database.getDatabase().getAccounts()){
            if (account instanceof ArtistModel artist){
                artists.add(artist);
            }
        }
        return artists;
    }
}
