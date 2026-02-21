package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.Artists.ArtistModel;
import View.scenes.ShowArtists;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class ReportArtisController {

    public static ArtistModel artist;

    @FXML
    private Button report_btn;

    @FXML
    private Label report_lbl;

    @FXML
    private AnchorPane root;

    @FXML
    private TextArea textArea;

    @FXML
    private VBox vbox;

    @FXML
    void reportArtist(ActionEvent event) {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        try {
            ListenerController.getListenerController().reportArtists(artist.getUsername() , textArea.getText());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setHeaderText("Report Sent");

            alert.showAndWait();

            ShowArtists.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            new ShowArtists().showArtists();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setContentText(e.getMessage());

            alert.showAndWait();
        }

    }

}
