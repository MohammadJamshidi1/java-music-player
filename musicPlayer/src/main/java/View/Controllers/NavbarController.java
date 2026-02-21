package View.Controllers;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import Interfaces.GeneralOperation;
import Model.Accounts.AccountsModel;
import Model.Accounts.Artists.ArtistModel;
import Model.Audios.AudioModel;
import Model.Database.Database;
import View.scenes.AllAudios;
import View.scenes.Library;
import View.scenes.SearchAudio;
import View.scenes.ShowArtists;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NavbarController implements GeneralOperation {

    public static Stage stage;

    public static Scene scene;

    @FXML
    private Button allArtists;

    @FXML
    private Button allAudios;

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private HBox hbox;

    @FXML
    private Button library;

    @FXML
    private Button login_btn;

    @FXML
    private Button logout_btn;

    @FXML
    private AnchorPane root;

    @FXML
    private Button search_btn;

    @FXML
    private TextField search_field;

    @FXML
    private HBox search_hbox;

    @FXML
    private Button sidebar_btn;

    @FXML
    private HBox sidebar_hbox;

    @FXML
    private Button signup_btn;

    @FXML
    private HBox slideBar;



    @FXML
    void search(ActionEvent event) throws IOException {
        SearchAudio.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = ((Node) event.getSource()).getScene();
        search();
    }


    @FXML
    void loginPage(ActionEvent event) {
        scene = ((Node) event.getSource()).getScene();
        login();
    }

    @FXML
    void home(ActionEvent event) throws IOException {
        backTo();
    }

    @FXML
    void signupPage(ActionEvent event) {
        scene = ((Node) event.getSource()).getScene();
        signup();
    }


    @FXML
    void library(ActionEvent event) {
        scene = ((Node) event.getSource()).getScene();
        try {
            Library.stage = stage;
            Library library = new Library();
            library.userInformation();
        }
        catch (Exception e){

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Not Login User");
            alert.setHeaderText(e.getMessage());
            alert.setContentText("You Should Login First");

            alert.showAndWait();
        }

    }


    @FXML
    void allArtists(ActionEvent event) throws IOException {
        scene = ((Node) event.getSource()).getScene();
        ShowArtistsController.stage = stage;
        showAllArtists();
    }

    @FXML
    void logoutPage(ActionEvent event) {
        ListenerController.getListenerController().user = null;
        logout();
    }

    @FXML
    void allAudios(ActionEvent event) throws IOException {
        scene = ((Node) event.getSource()).getScene();
        ShowAudiosController.audios = Database.getDatabase().getAudios();
        AllAudios.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        AllAudios audios = new AllAudios();
        audios.allAudios();;
    }

    @Override
    public void backTo() {
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void logout() {
        HelloApplication main = new HelloApplication();
        try {
            main.start(stage);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void login() {

        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("loginPage.fxml"));

        VBox vBox = new VBox();

        try {
            vBox.getChildren().add(navbar.load());
            vBox.getChildren().add(fxmlLoader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        vBox.setStyle("-fx-background-color: #191a10");


        Scene scene = new Scene(vBox);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void signup() {
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("signupPage.fxml"));

        VBox vBox = new VBox();

        try {
            vBox.getChildren().add(navbar.load());
            vBox.getChildren().add(fxmlLoader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void search() {
        ShowAudiosController.audios = ListenerController.getListenerController().searchAudio(search_field.getText());
        ShowArtistsController.artists = ListenerController.getListenerController().searchArtist(search_field.getText());
        SearchAudio.stage = stage;
        SearchAudio searchAudio = new SearchAudio();
        searchAudio.search();
    }


    public void showAllArtists() throws IOException {
        ShowArtists.stage = stage;
        ShowArtistsController.artists = null;
        new ShowArtists().showArtists();
    }

}
