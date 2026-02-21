package View.Controllers;

import Controller.Accounts.AccountController;
import Controller.Accounts.ListenerController;
import View.scenes.ArtistHomePage;
import View.scenes.ShowGenre;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.security.spec.ECField;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class SignupController implements Initializable {

    public static Stage stage;

    private boolean showAlert = true;

    @FXML
    private TextField email_txt;

    @FXML
    private TextField username_txt;

    @FXML
    private ChoiceBox<?> choseBox;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TextField fullName_txt;

    @FXML
    private GridPane grid;

    @FXML
    private PasswordField password_txt;

    @FXML
    private TextField phone_txt;

    @FXML
    private AnchorPane root;

    @FXML
    private Button submit_btn;


    @FXML
    private TextArea bio;

    @FXML
    void signup(ActionEvent event) throws IOException {
        stage =  (Stage) ((Node) event.getSource()).getScene().getWindow();

        Alert alert = new Alert(Alert.AlertType.ERROR);

        String username = username_txt.getText();
        String password = password_txt.getText();
        String email = email_txt.getText();
        String fullName = fullName_txt.getText();
        String phoneNumber = phone_txt.getText();
        String artistBio = bio.getText();
        String userType = choseBox.getValue().toString();
        LocalDate birthdate = datePicker.getValue();

        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || fullName.isEmpty() || phoneNumber.isEmpty() || userType.equals("User Type") || birthdate == null){
            alert.setTitle("Empty Field");
            alert.setHeaderText("Fill the Fields");
            alert.setContentText("Fields Could not be Empty");

            alert.showAndWait();
            showAlert = false;
        }
        else {
            showAlert = true;
        }

        try {
            if (userType.equals("Listener")){
                AccountController.getMainController().signup(userType , username , password , fullName , email , phoneNumber , birthdate);
                listenerSignup();
            }

            if (userType.equals("Singer") || userType.equals("Podcaster")){
                AccountController.getMainController().signup(userType , username , password , fullName , email , phoneNumber , birthdate , artistBio);
                ArtistSignup();
            }
        } catch (Exception e) {
            if (showAlert){
                alert.setTitle("Signup Failed");
                alert.setHeaderText("Signup error");
                alert.setContentText(e.getMessage());

                alert.showAndWait();
                showAlert = false;
            }

        }


    }

    private void ArtistSignup() throws IOException {
        ArtistHomePage.stage = stage;
        ArtistHomePage homePage = new ArtistHomePage();
        homePage.homePage();
    }


    private void listenerSignup() throws IOException {
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showGenre.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        Scene scene = new Scene(vBox);
        stage.setTitle("Genre");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ChoiceBox<String> choiceBox = (ChoiceBox<String>) choseBox;

        choiceBox.getItems().addAll("Listener", "Singer", "Podcaster");

        choiceBox.setValue("User Type");


        choiceBox.valueProperty().addListener((p , o , n) -> {
            if (choiceBox.getValue().equals("Singer") || choiceBox.getValue().equals("Podcaster")){
                bio.setVisible(true);
            }
            else {
                bio.setVisible(false);
            }
        });
    }


}

