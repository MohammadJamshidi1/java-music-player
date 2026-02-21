package View.Controllers;

import Controller.Accounts.ListenerController;
import Model.Accounts.AccountsModel;
import Model.Accounts.Listeners.ListenerModel;
import Model.Accounts.Subscriptions;
import View.scenes.Library;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.musicplayer.HelloApplication;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class GetPremiumController implements Initializable {

    @FXML
    private AnchorPane root;

    @FXML
    private HBox subscriptionVbox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Subscriptions[] subscriptions = Subscriptions.values();

        try {
            for (Subscriptions subscription : subscriptions){
                FXMLLoader premium = new FXMLLoader(HelloApplication.class.getResource("premium.fxml"));
                VBox vBox = premium.load();

                Label subscriptionType = (Label) vBox.getChildren().get(1);

                Label price = (Label) vBox.getChildren().get(2);


                Button buy = (Button) vBox.getChildren().get(3);

                subscriptionType.setText(subscription.toString());
                price.setText(subscription.getPrice() + " $");

                buy.setOnAction(event -> {
                    NavbarController.scene = ((Node) event.getSource()).getScene();
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

                    alert.setTitle("Get Premium");
                    alert.setContentText("Are You Sure You Want to Get this Subscription ?");

                    alert.showAndWait();

                    ListenerModel user = ListenerController.getListenerController().user;

                    if (alert.getResult().getText().equals("OK")){
                        try {
                            ListenerController.getListenerController().buyOrRenewalSubscription(subscriptionType.getText());
                            ListenerPanelController.controller.setSubscription();

                        } catch (Exception e) {

                            alert.setAlertType(Alert.AlertType.ERROR);
                            alert.setTitle("Not Enough Credit");
                            alert.setContentText(e.getMessage());

                            alert.showAndWait();
                        }

                        Library.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                        Library library = new Library();
                        try {
                            library.userInformation();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                });

                subscriptionVbox.getChildren().add(vBox);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
