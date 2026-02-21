package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.Listeners.FreeListenerModel;
import Model.Accounts.Listeners.ListenerModel;
import View.scenes.Library;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class CreatePlaylistController {

    private boolean create = true;

    @FXML
    private Label createPlaylist;

    @FXML
    private Button create_btn;

    @FXML
    private TextField playlistName_txt;

    @FXML
    private AnchorPane root;

    @FXML
    private VBox vbox;

    @FXML
    void createPlaylist(ActionEvent event) {
        NavbarController.scene = ((Node) event.getSource()).getScene();

        String playlistName = playlistName_txt.getText();

        if (playlistName.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Empty Field");
            alert.setHeaderText("Fill the Fields");
            alert.setContentText("Fields Could not be Empty");

            alert.showAndWait();

            create = false;
        }
        else {
            create = true;
        }

        try {
            if (create){
                ListenerController.getListenerController().createPlaylist(playlistName_txt.getText());
                Library.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                new Library().userInformation();;
            }
        }
        catch (Exception e){

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Create Playlist Limit");
            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }

    }

}
