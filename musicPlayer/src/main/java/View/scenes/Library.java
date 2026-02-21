package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import Exceptions.LoginException.NotLoginUserException;
import View.Controllers.ListenerPanelController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class Library {

    public static Stage stage;

    public void userInformation() throws Exception {
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            throw new NotLoginUserException();
        }

        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("listenerPanel.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        ListenerPanelController.controller = fxmlLoader.getController();

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setMaxWidth(1000);
        stage.setTitle("Library");
        stage.setScene(scene);
        stage.show();
        stage.setMinHeight(700);
        stage.setMinWidth(1000);
    }
}
