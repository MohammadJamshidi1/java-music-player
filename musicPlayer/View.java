public class View {
}

public class ArtistDetailController {

    @FXML
    private Label artistName;

    @FXML
    private ImageView artistPicture;

    @FXML
    private VBox vbox;

}


public class ArtistInfoController implements Initializable {

    public static ArtistModel artist;

    @FXML
    private Label bio;

    @FXML
    private Label birthdayLabel;

    @FXML
    private Label birthday_lbl;

    @FXML
    private Label emailLabel;

    @FXML
    private Label email_lbl;

    @FXML
    private Button follow_btn;

    @FXML
    private Label follower_lbl;

    @FXML
    private HBox headerHbox;

    @FXML
    private GridPane infoGrid;

    @FXML
    private VBox mainVbox;

    @FXML
    private Label nameLabel;

    @FXML
    private Label name_lbl;

    @FXML
    private ImageView profilePicture;

    @FXML
    private Button reporet_btn;


    @FXML
    private VBox root;

    @FXML
    private ScrollPane scroll;

    @FXML
    private Label username_lbl;


    @FXML
    private Label allAudio_lbl;

    @FXML
    private VBox audioVbox;


    @FXML
    void follow(ActionEvent event) {
        try {
            followArtist();
        }
        catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }


    @FXML
    void report(ActionEvent event) {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        ReportArtisController.artist = artist;
        ReportArtist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            new ReportArtist().report();
        }
        catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }

    public void followArtist() throws Exception {
        ListenerController.getListenerController().followArtist(artist.getUsername());
        setFollowerCount();
    }

    public void setFollowerCount(){
        follower_lbl.setText("Followers : " + artist.getFollowersCount());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ShowAudiosController.audios = ListenerController.getListenerController().filterByArtist(artist.getFullName());
        FXMLLoader showAudio = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));

        username_lbl.setText(artist.getUsername());
        name_lbl.setText(artist.getFullName());
        email_lbl.setText(artist.getEmail());
        birthday_lbl.setText(artist.getBirthday().toString());
        bio.setText(artist.getBio());
        follower_lbl.setText("Followers : " + artist.getFollowersCount());

        try {
            audioVbox.getChildren().add(showAudio.load());

            root.getChildren().add(playBar.load());

            PlayBarController.playBar = playBar.getController();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}


public class AudioDetailController {

    @FXML
    private Label addToPlaylist_lbl;

    @FXML
    private Label artistName;

    @FXML
    private ImageView audioCover;

    @FXML
    private Label audioName;

    @FXML
    private ImageView audioPause;

    @FXML
    private ImageView audioPlay;

    @FXML
    private HBox hbox;

    @FXML
    private AnchorPane pause_play_pane;

}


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

public class GenreController {

    @FXML
    private ImageView genreImage;

    @FXML
    private Label genreLabel;

    @FXML
    private VBox vbox;

}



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

                Button buy = (Button) vBox.getChildren().get(2);

                subscriptionType.setText(subscription.toString());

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



public class HelloController {

    @FXML
    private AnchorPane root;


}


public class HomePageController {
    @FXML
    private AnchorPane root;


}



public class ListenerPanelController implements Initializable {

    public static ListenerPanelController controller;
    private static Stage stage;

    @FXML
    private Label birthdayLabel;

    @FXML
    private Label birthday_lbl;

    @FXML
    private Label creditLabel;

    @FXML
    private Label credit_lbl;

    @FXML
    private Label emailLabel;

    @FXML
    private Label email_lbl;

    @FXML
    private Label following_lbl;

    @FXML
    private Button getPremium_btn;

    @FXML
    private GridPane infoGrid;

    @FXML
    private HBox mainHbox;

    @FXML
    private Label nameLabel;

    @FXML
    private Label name_lbl;

    @FXML
    private Button newPlaylist_btn;

    @FXML
    private Label phone_lbl;

    @FXML
    private VBox playlistVbox;

    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;

    @FXML
    private Label subscription;

    @FXML
    private Label subscriptionLabel;

    @FXML
    private HBox usernameHbox;

    @FXML
    private Label username_lbl;



    @FXML
    void buyPremium(ActionEvent event) throws IOException {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        BuyPremium.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        new BuyPremium().buyPremiumPage();

    }

    @FXML
    void createPlaylist(ActionEvent event) throws Exception {
        NavbarController.scene = ((Node) event.getSource()).getScene();
        CreateNewPlaylist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        new CreateNewPlaylist().newPlaylist();

    }




    public void setSubscription(){
        ListenerModel user = ListenerController.getListenerController().user;
        LocalDate userSubscription = user.getSubscriptionExpiration();
        if (userSubscription == null){
            subscription.setText("NO Subscription");
        }
        else {
            subscription.setText(userSubscription.toString());
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ListenerModel user = ListenerController.getListenerController().user;

        username_lbl.setText(user.getUsername());
        name_lbl.setText(user.getFullName());
        email_lbl.setText(user.getEmail());
        phone_lbl.setText(user.getPhoneNumber());
        birthday_lbl.setText(user.getBirthday().toString());
        credit_lbl.setText("" + user.getCredit());
        LocalDate userSubscription = user.getSubscriptionExpiration();
        following_lbl.setText("Following : " + user.getFollowingList().size());
        if (userSubscription == null){
            subscription.setText("NO Subscription");
        }
        else {
            subscription.setText(userSubscription.toString());
        }

        GridPane playlistGrid = new GridPane();

        playlistGrid.setVgap(30);
        playlistGrid.setHgap(35);

        scroll.setContent(playlistGrid);

        ArrayList<PlaylistModel> playlists = user.getPlaylists();

        following_lbl.setOnMouseClicked(event -> {
            ShowArtistsController.artists = user.getFollowingList();
            ShowArtists.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            try {
                new ShowArtists().showArtists();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        int playlistIndex = 0;
        for (int i = 0; i < playlists.size(); i++) {
            for (int j = 0; j < 3; j++) {
                try {
                    if (playlistIndex >= playlists.size()){
                        break;
                    }
                    PlaylistModel playlist = playlists.get(playlistIndex);
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showPlaylist.fxml"));
                    VBox vBox = fxmlLoader.load();

                    Label label = (Label) vBox.getChildren().get(1);

                    label.setText(playlist.getPlayListName());

                    playlistIndex++;

                    playlistGrid.add(vBox , j , i);

                    vBox.setOnMouseClicked(event -> {
                        NavbarController.scene = ((Node) event.getSource()).getScene();
                        try {
                            ShowAudiosController.playlist = playlist;
                            ShowPlaylistAudio.audios = playlist.getAudioList();
                            ShowPlaylistAudio.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            ShowPlaylistAudio ShowPlaylist = new ShowPlaylistAudio();
                            ShowPlaylist.playlistAudios();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }
}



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

        vBox.setStyle("-fx-background-color: #333");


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

        vBox.setStyle("-fx-background-color: #333");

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



public class PlayBarController implements Initializable {

    public static List<AudioModel> audios;

    public static PlayMusicController controller;
    private ArrayList<MediaPlayer> audiosList = new ArrayList<>();

    public static PlayBarController playBar;
    private static MediaPlayer audio;

    public static PlaylistModel playlist;

    public static int audioIndex = 0;

    private boolean isPlay = false;

    private boolean move = true;

    @FXML
    private HBox hbox;

    @FXML
    private Label addToPlaylist;

    @FXML
    private AnchorPane likePane;

    @FXML
    private ImageView like_red;

    @FXML
    private ImageView like_white;

    @FXML
    private ImageView next_btn;

    @FXML
    private ImageView play_btn;

    @FXML
    private AnchorPane play_pause_pane;

    @FXML
    private ImageView previous;

    @FXML
    private ImageView pause_btn;

    @FXML
    private AnchorPane root;

    @FXML
    private ProgressBar progressBar;


    @FXML
    private Slider slider;



    @FXML
    void play(MouseEvent event) {
        playAudio();
    }

    @FXML
    void pause(MouseEvent event) {
        pauseAudio();
    }

    @FXML
    void next(MouseEvent event) {
        playNext();
    }

    @FXML
    void previous(MouseEvent event) {
        playPrevious();
    }


    @FXML
    void addToPlaylist(MouseEvent event) {


        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Add Audio");
        alert.setHeaderText("Do You want to add \"" + audios.get(audioIndex).getAudioName() + "\" to this playlist");
        alert.showAndWait();

        if (alert.getResult().getText().equals("OK")){
            playlist.addAudio(audios.get(audioIndex));
        }

    }

    @FXML
    void disLike(MouseEvent event) {

        showPlayButton(like_white , like_red);
    }

    @FXML
    void like(MouseEvent event) {
        try {
            ListenerController.getListenerController().likeAudio(audios.get(audioIndex).getID());
            showPlayButton(like_white , like_red);
            showPauseButton(like_white , like_red);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(e.getMessage());

            alert.showAndWait();
        }
    }

    private void showPauseButton(Node first , Node second){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();

        FaT.setNode(first);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(1.0);
        FaT.setToValue(0);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(second);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(0);
        FaT2.setToValue(1);
        FaT2.setAutoReverse(false);
        FaT2.play();

        first.setDisable(true);
        second.setDisable(false);

    }

    private void showPlayButton(Node first , Node second){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();
        FaT.setNode(first);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(0);
        FaT.setToValue(1);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(second);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(1);
        FaT2.setToValue(0);
        FaT2.setAutoReverse(false);
        FaT2.play();

        first.setDisable(false);
        second.setDisable(true);
    }

    public void playAudio(){
        audio = audiosList.get(audioIndex);

        showPauseButton(play_btn , pause_btn);

        audio.play();

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            if (audioIndex < audiosList.size()){
                audioIndex++;
            }
            else {
                audioIndex = 0;
            }
            audio = audiosList.get(audioIndex);
            audio.play();

            PlayMusicController.audio = audios.get(audioIndex);
            controller.setAudioInfo();
        });

        audio.currentTimeProperty().addListener((p , o , n) -> {
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move){
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });


        isPlay = true;

    }

    public void playNext(){
        if (!isPlay) {
            showPauseButton(play_btn , pause_btn);
            isPlay = true;
        }
        else {
            audio.stop();
        }
        if (audioIndex < audiosList.size() - 1) {
            audioIndex++;
        } else {
            audioIndex = 0;
        }
        audio = audiosList.get(audioIndex);

        audio.currentTimeProperty().addListener((p , o , n) -> {
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move){
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            if (audioIndex < audiosList.size()){
                audioIndex++;
            }
            else {
                audioIndex = 0;
            }
            audio = audiosList.get(audioIndex);
            audio.play();

        });
        audio.play();

        PlayMusicController.audio = audios.get(audioIndex);
        if (controller != null){
            controller.setAudioInfo();
        }
    }

    public void playPrevious(){
        if (!isPlay) {
            showPauseButton(play_btn , pause_btn);
            isPlay = true;
        }
        else {
            audio.stop();
        }
        if (audioIndex > 0) {
            audioIndex--;
        } else {
            audioIndex = audiosList.size() - 1;
        }
        audio = audiosList.get(audioIndex);

        audio.currentTimeProperty().addListener((p , o , n) -> {
            progressBar.setProgress(audio.getCurrentTime().toMinutes() / audio.getBufferProgressTime().toMinutes());
            if (move){
                slider.setMax(audio.getBufferProgressTime().toMinutes());
                slider.setValue(audio.getCurrentTime().toMinutes());
            }
        });

        audio.setOnEndOfMedia(() -> {
            audio.stop();
            if (audioIndex < audiosList.size()){
                audioIndex++;
            }
            else {
                audioIndex = 0;
            }
            audio = audiosList.get(audioIndex);
            audio.play();

        });
        audio.play();

        PlayMusicController.audio = audios.get(audioIndex);
        if (controller != null){
            controller.setAudioInfo();
        }
    }

    public void pauseAudio(){
        showPlayButton(play_btn , pause_btn);

        pause_btn.setDisable(true);
        play_btn.setDisable(false);
        audio.pause();

        isPlay = false;

    }

    @FXML
    void MouseEnter(MouseEvent event) {
        slider.setVisible(true);

    }


    @FXML
    void mouseExit(MouseEvent event) {
        slider.setVisible(false);
        move = true;
    }

    @FXML
    void mouseRelease(MouseEvent event) {
        move = false;
        audio.pause();
        System.out.println();
        audio.setStartTime(Duration.minutes(slider.getValue()));
        audio.play();

    }




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {



        for (AudioModel audio : audios) {

            File file = new File(audio.getAudioLink());

            Media music = null;

            try {
                music = new Media(file.toURI().toURL().toExternalForm());
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
            MediaPlayer mediaPlayer = new MediaPlayer(music);
            audiosList.add(mediaPlayer);

        }
    }
}



public class PlayMusicController implements Initializable {

    public static AudioModel audio;

    @FXML
    private Label Artist_lbl;

    @FXML
    private ImageView AudioCover;

    @FXML
    private Label AudioName_lbl;

    @FXML
    private VBox infoVbox;

    @FXML
    private Label lyric;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    public void setAudioInfo(){
        Artist_lbl.setText(audio.getArtistName());
        AudioName_lbl.setText(audio.getAudioName());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Artist_lbl.setText(audio.getArtistName());
        AudioName_lbl.setText(audio.getAudioName());
    }
}



public class PremiumController {

    @FXML
    private Button buy_btn;

    @FXML
    private ImageView subscriptionImage;

    @FXML
    private Label subscriptionType;

    @FXML
    private VBox vbox;

}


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


public class SearchPageController {

    public static Stage stage;

    @FXML
    private AnchorPane root;


}



public class ShowArtistsController implements Initializable {

    public static Stage stage;

    public static Scene scene;

    public static List<ArtistModel> artists;


    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    public void showArtistInfo() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("artistInfo.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        Scene scene = new Scene(vBox);
        stage.setTitle("Artist Information");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            if (artists == null){
                artists = findArtists();
            }
            GridPane grid = new GridPane();
            grid.setVgap(10);
            grid.setHgap(70);
            scroll.setContent(grid);

            int artistIndex = 0;
            for (int i = 0 ; i < artists.size() ; i++){
                for (int j = 0; j < 3; j++) {
                    if (artistIndex >= artists.size()){
                        break;
                    }
                    FXMLLoader artistDetail = new FXMLLoader(HelloApplication.class.getResource("artistDetail.fxml"));

                    VBox vBox = artistDetail.load();
                    Label artistName = (Label) vBox.getChildren().get(1);
                    ArtistModel artist = artists.get(artistIndex);
                    artistName.setText(artist.getFullName());


                    artistIndex++;

                    vBox.setOnMouseClicked(event -> {
                        NavbarController.scene = ((Node) event.getSource()).getScene();
                        try {
                            ArtistInfoController.artist = artist;
                            showArtistInfo();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

                    grid.add(vBox ,j , i);
                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private ArrayList<ArtistModel> findArtists(){
        ArrayList<ArtistModel> artists = new ArrayList<ArtistModel>();
        for (AccountsModel account : Database.getDatabase().getAccounts()){
            if (account instanceof ArtistModel artist){
                artists.add(artist);
            }
        }
        return artists;
    }
}


public class ShowAudiosController implements Initializable {

    public static List<AudioModel> audios;

    public static PlaylistModel playlist;
    private boolean audioPlay = false;

    public static boolean addToPlaylist = false;
    private static int index ;

    @FXML
    private GridPane grid;

    @FXML
    private AnchorPane root;

    @FXML
    private ScrollPane scroll;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        PlayBarController.audios = audios;
        try {
            for (int i = 0 ; i < audios.size() ; i++){
                AudioModel audio = audios.get(i);
                FXMLLoader audioDetail;
                Label addAudio;
                if (addToPlaylist){
                    audioDetail = new FXMLLoader(HelloApplication.class.getResource("audioDetailAddPlaylist.fxml"));
                }
                else {
                    audioDetail = new FXMLLoader(HelloApplication.class.getResource("audioDetail.fxml"));
                }
                HBox hBox = audioDetail.load();
                Label audioName = (Label) hBox.getChildren().get(1);
                audioName.setText(audio.getAudioName());

                Label artistName = (Label) hBox.getChildren().get(2);
                artistName.setText(audio.getArtistName());

                if (addToPlaylist){
                    addAudio = (Label) hBox.getChildren().get(3);
                    addAudio.setOnMouseClicked(event -> {

                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

                        alert.setTitle("Add Audio");
                        alert.setHeaderText("Do You want to add \"" + audio.getAudioName() + "\" to this playlist");
                        alert.showAndWait();

                        if (alert.getResult().getText().equals("OK")){
                            playlist.addAudio(audio);
                        }

                    });
                }

                AnchorPane pane = (AnchorPane) hBox.getChildren().getLast();
                ImageView play = (ImageView) pane.getChildren().getFirst();
                ImageView pause = (ImageView) pane.getChildren().getLast();

                audioName.setOnMouseClicked(event -> {
                    NavbarController.scene = ((Node) event.getSource()).getScene();

                    try {
                        PlayMusicController.audio = audio;
                        PlayMusic.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                        PlayMusic playMusic = new PlayMusic();
                        playMusic.playMusic();
                        PlayBarController.audioIndex = GridPane.getRowIndex(hBox);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    ;
                });

                play.setOnMouseClicked(event -> {

                    PlayBarController.audioIndex = GridPane.getRowIndex(hBox);
                    PlayBarController.playBar.playAudio();
                    showPauseButton(play , pause);
                });

                pause.setOnMouseClicked(event -> {
                    PlayBarController.audioIndex = index;
                    PlayBarController.playBar.pauseAudio();
                    showPlayButton(play , pause);
                });


                grid.add(hBox , 0 , i);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    private void showPauseButton(ImageView play , ImageView pause){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();

        FaT.setNode(play);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(1.0);
        FaT.setToValue(0);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(pause);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(0);
        FaT2.setToValue(1);
        FaT2.setAutoReverse(false);
        FaT2.play();

        play.setDisable(true);
        pause.setDisable(false);

    }

    private void showPlayButton(ImageView play , ImageView pause){
        FadeTransition FaT = new FadeTransition();
        FadeTransition FaT2 = new FadeTransition();
        FaT.setNode(play);
        FaT.setDuration(Duration.millis(1000));
        FaT.setFromValue(0);
        FaT.setToValue(1);
        FaT.setCycleCount(1);
        FaT.setAutoReverse(false);
        FaT.play();
        FaT2.setNode(pause);
        FaT2.setDuration(Duration.millis(1000));
        FaT2.setFromValue(1);
        FaT2.setToValue(0);
        FaT2.setAutoReverse(false);
        FaT2.play();

        play.setDisable(false);
        pause.setDisable(true);
    }

}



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



public class ShowPlaylistController {

    @FXML
    private ImageView playlistImage;

    @FXML
    private Label playlist_lbl;

    @FXML
    private VBox vbox;

}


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

        done.setStyle("-fx-background-color: #1DB954;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-border-width: 0;\n" +
                "    -fx-padding: 5px 10px;\n" +
                "    -fx-background-radius: 5;");

        done.setPrefSize(100 , 40);

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(done);
        vBox.getChildren().add(playBar.load());

        vBox.setStyle("-fx-background-color: #333");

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
        stage.setTitle("Playlist");
        stage.setScene(scene);
        stage.show();
    }
}


public class AllAudios {

    public static Stage stage;

    public void allAudios() throws IOException {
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

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();

        Scene scene = new Scene(vBox);
        stage.setTitle("All Audio");
        stage.setScene(scene);
        stage.show();
    }
}


public class ArtistHomePage {

    public static Stage stage;

    public void homePage() throws IOException {

        AnchorPane base = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml")).load();

        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("loginNavbar.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));

        VBox vBox = new VBox();


        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());


        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox);
        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();

    }
}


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

        vBox.setStyle("-fx-background-color: #333");

        Scene scene = new Scene(vBox);
        stage.setTitle("Get Premium");
        stage.setScene(scene);
        stage.show();
    }
}


public class CreateNewPlaylist {

    public static Stage stage;
    public void newPlaylist() throws Exception {
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createPlaylist.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        Scene scene = new Scene(vBox);
        stage.setTitle("Create Playlist");
        stage.setScene(scene);
        stage.show();
    }
}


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

        vBox.setStyle("-fx-background-color: #333");

        Scene scene = new Scene(vBox);
        stage.setTitle("Library");
        stage.setScene(scene);
        stage.show();
    }
}



public class ListenerHomePage {

    public static Stage stage;

    public void homePage() throws IOException {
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
}


public class PlayMusic {

    public static Stage stage;

    public void playMusic() throws IOException {
        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("playMusic.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("PlayMusicPlayBar.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        PlayBarController.controller = fxmlLoader.getController();

        Scene scene = new Scene(vBox);
        stage.setTitle("Playlist");
        stage.setScene(scene);
        stage.show();
    }
}


public class ReportArtist {


    public static Stage stage;
    public void report() throws Exception {

        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("reportArtist.fxml"));
        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        vBox.setStyle("-fx-background-color: #333;");

        Scene scene = new Scene(vBox);
        stage.setTitle("Create Playlist");
        stage.setScene(scene);
        stage.show();
    }
}


public class SearchAudio {

    public static Stage stage;
    public void search(){
        try {
            FXMLLoader navbar;
            if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
                navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
            }
            else {
                navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
            }
            FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
            FXMLLoader showAudios = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("searchPage.fxml"));

            VBox vBox = new VBox();
            AnchorPane base = fxmlLoader.load();
            AnchorPane audios = showAudios.load();
            base.getChildren().add(audios);
            vBox.getChildren().add(navbar.load());
            vBox.getChildren().add(base);
            vBox.getChildren().add(playBar.load());

            PlayBarController.playBar = playBar.getController();

            vBox.setAlignment(Pos.CENTER);

            Scene scene = new Scene(vBox);

            stage.setMinWidth(900);
            stage.setMinHeight(700);
            stage.setTitle("Search");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}


public class ShowArtists {

    public static Stage stage;

    public void showArtists() throws IOException {

        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        FXMLLoader showArtists = new FXMLLoader(HelloApplication.class.getResource("showArtists.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("firstPage.fxml"));

        VBox vBox = new VBox();


        AnchorPane base = fxmlLoader.load();
        AnchorPane audiosShow = showArtists.load();

        base.getChildren().add(audiosShow);
        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();

        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox);

        ShowArtistsController.scene = scene;

        vBox.setStyle("-fx-background-color: #333");

        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();
    }
}


public class ShowGenre {

    public static Stage stage;

    public void showGenre() throws IOException {

        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null && ArtistsController.getArtistsController().artist == null){
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        }
        else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showGenre.fxml"));

        VBox vBox = new VBox();

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(fxmlLoader.load());

        Scene scene = new Scene(vBox);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();

    }
}


public class ShowPlaylistAudio {

    public static ArrayList<AudioModel> audios;

    public static Stage stage;

    public void playlistAudios() throws IOException {
        ShowAudiosController.audios = audios;
        FXMLLoader navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        VBox vBox = new VBox();

        Button addAudio = new Button("Add Audio");

        addAudio.setStyle("-fx-background-color: #1DB954;\n" +
                "    -fx-text-fill: white;\n" +
                "    -fx-border-width: 0;\n" +
                "    -fx-padding: 5px 10px;\n" +
                "    -fx-background-radius: 5;");

        addAudio.setPrefSize(100 , 40);

        vBox.setStyle("-fx-background-color: #333");

        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(addAudio);
        vBox.getChildren().add(fxmlLoader.load());
        vBox.getChildren().add(playBar.load());

        VBox.setMargin(addAudio , new Insets(0 , 0 , 0 , 50));

        PlayBarController.playBar = playBar.getController();

        addAudio.setOnAction(event -> {
            AddAudioToPlaylist.stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            AddAudioToPlaylist add = new AddAudioToPlaylist();
            try {
                add.addAudio();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Scene scene = new Scene(vBox);
        stage.setTitle("Playlist");
        stage.setScene(scene);
        stage.show();
    }
}
