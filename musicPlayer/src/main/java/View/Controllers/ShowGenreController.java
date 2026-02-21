package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Audios.AudioModel;
import Model.Audios.Genre;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ShowGenreController implements Initializable {

    private ArrayList<Genre> favoriteGenres = new ArrayList<>();

    public static Stage stage;

    @FXML
    private GridPane grid;

    @FXML
    private AnchorPane root;

    @FXML
    private Button submit_btn;

    @FXML
    private Label title;

    @FXML
    void submit(ActionEvent event) throws IOException {
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ListenerController.getListenerController().addFavoriteGenres(favoriteGenres);
        signup();
    }

    public void signup() throws IOException {
        List<AudioModel> audios = ListenerController.getListenerController().suggestAudio();

        ShowAudiosController.audios = audios;
        AnchorPane base = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml")).load();

        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("loginNavbar.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        FXMLLoader showAudios = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));

        VBox vBox = new VBox();


        base.getChildren().add(showAudios.load());
        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();


        vBox.setAlignment(Pos.CENTER);

        vBox.setStyle("-fx-background-color: #333;");

        Scene scene = new Scene(vBox);
        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Genre[] genres = Genre.values();
        int genreIndex = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                try {
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("genre.fxml"));
                    VBox vBox = fxmlLoader.load();
                    Label label = (Label) vBox.getChildren().get(1);
                    label.setText(genres[genreIndex].toString());
                    grid.add(vBox , i , j);
                    genreIndex++;


                    vBox.setOnMouseClicked(event -> {
                        Label genre = (Label) vBox.getChildren().get(1);

                        if (favoriteGenres.contains(Genre.valueOf(genre.getText()))){
                            vBox.setStyle("-fx-border-width: 0");
                            favoriteGenres.remove(Genre.valueOf(genre.getText()));
                        }
                        else if (favoriteGenres.size() < 4){
                            vBox.setStyle("-fx-border-color: green ; -fx-border-width: 5px");
                            favoriteGenres.add(Genre.valueOf(genre.getText()));
                        }
                    });

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
