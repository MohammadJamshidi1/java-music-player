package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import Model.Audios.PlaylistModel;
import Model.Database.Database;
import View.Controllers.PlayBarController;
import View.Controllers.ShowAudiosController;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class AddAudioToPlaylist {

    public static Stage stage;
    public void addAudio() throws Exception {
        ShowAudiosController.audios = Database.getDatabase().getAudios();
        ShowAudiosController.addToPlaylist = true;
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

        Button done = new Button("Done");

        done.setStyle("-fx-background-color: #439f3d;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-border-width: 0;\n" +
                "    -fx-padding: 5px 10px;\n" +
                "    -fx-background-radius: 20;\n" +
                "-fx-cursor: hand;");

        done.setPrefSize(100 , 40);

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(done);
        vBox.getChildren().add(playBar.load());

        vBox.setStyle("-fx-background-color: #191a10");

        VBox.setMargin(done , new Insets(0 , 0 , 0 , 700));

        done.setOnAction(event -> {
            ShowAudiosController.addToPlaylist = false;
            ShowPlaylistAudio.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ShowPlaylistAudio playlistAudio = new ShowPlaylistAudio();
            try {
                playlistAudio.playlistAudios();
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Not Login User");
                alert.setHeaderText(e.getMessage());
                alert.setContentText("You Should Login First");

                alert.showAndWait();
            }

        });

        PlayBarController.playBar = playBar.getController();

        Scene scene = new Scene(vBox);
        stage.setMinWidth(900);
        stage.setTitle("Playlist");
        stage.setScene(scene);
        stage.show();
    }
}
