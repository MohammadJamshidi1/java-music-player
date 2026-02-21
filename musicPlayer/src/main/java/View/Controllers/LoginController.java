package View.Controllers;

import Controller.Accounts.AccountController;
import Controller.Accounts.ListenerController;
import Model.Audios.AudioModel;
import View.scenes.ArtistHomePage;
import View.scenes.ListenerHomePage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.util.List;

public class LoginController {

    public static Stage stage;
    private boolean showAlert = true;

    @FXML
    private Button Login_btn;

    @FXML
    private Label login_lbl;

    @FXML
    private PasswordField password_txt;

    @FXML
    private AnchorPane root;

    @FXML
    private TextField username_txt;

    @FXML
    private VBox vbox;


    @FXML
    void loginUser(ActionEvent event) throws IOException {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        login();
    }

    public void login() throws IOException {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            if (username_txt.getText().isEmpty() || password_txt.getText().isEmpty() ){
                    alert.setTitle("Empty Field");
                    alert.setHeaderText("Fill the Fields");
                    alert.setContentText("Fields Could not be Empty");

                    alert.showAndWait();
                    showAlert = false;
            }
            else {
                showAlert = true;
            }

            String userType = "";

            try {
                userType = AccountController.getMainController().login(username_txt.getText() , password_txt.getText());
            } catch (Exception e) {
                if (showAlert){
                    alert.setTitle("Could not login ");
                    alert.setHeaderText("Login error");
                    alert.setContentText(e.getMessage());

                    alert.showAndWait();
                    showAlert = false;
            }

        }


        if (showAlert){

            if (userType.equals("Listener")){
                ListenerHomePage.stage = stage;
                ListenerHomePage listener = new ListenerHomePage();
                listener.homePage();
            }

            if (userType.equals("Singer") || userType.equals("Podcaster")){

                ArtistHomePage.stage = stage;
                ArtistHomePage listener = new ArtistHomePage();
                listener.homePage();

            }


        }


    }

}
