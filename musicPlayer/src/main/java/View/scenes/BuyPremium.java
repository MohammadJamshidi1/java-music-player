package View.scenes;

import Controller.Accounts.ArtistsController;
import Controller.Accounts.ListenerController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;

public class BuyPremium {

    public static Stage stage;

    public void buyPremiumPage() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("getPremium.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        vBox.setStyle("-fx-background-color: #191a10");

        Scene scene = new Scene(vBox);
        stage.setTitle("Get Premium");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }
}
