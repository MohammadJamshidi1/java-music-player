package org.example.musicplayer;

import Controller.Accounts.ListenerController;
import Model.Accounts.Artists.PodcasterModel;
import Model.Accounts.Artists.SingerModel;
import Model.Accounts.Listeners.FreeListenerModel;
import Model.Accounts.Listeners.ListenerModel;
import Model.Audios.AudioModel;
import Model.Audios.MusicModel;
import Model.Audios.PlaylistModel;
import Model.Database.Database;
import View.Controllers.HelloController;
import View.Controllers.NavbarController;
import View.Controllers.PlayBarController;
import View.Controllers.ShowAudiosController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {


        NavbarController.stage = stage;

        List<AudioModel> audios = ListenerController.getListenerController().sortByLike();

        ShowAudiosController.audios = audios;
        PlayBarController.audios = audios;

        FXMLLoader navbar;
        if (ListenerController.getListenerController().user == null) {
            navbar = new FXMLLoader(HelloApplication.class.getResource("navbar.fxml"));
        } else {
            navbar = new FXMLLoader(HelloApplication.class.getResource("LoginNavbar.fxml"));
        }
        FXMLLoader playBar = new FXMLLoader(HelloApplication.class.getResource("playbar.fxml"));
        FXMLLoader showAudios = new FXMLLoader(HelloApplication.class.getResource("showAudios.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("firstPage.fxml"));

        VBox vBox = new VBox();


        AnchorPane base = fxmlLoader.load();
        AnchorPane audiosShow = showAudios.load();

        base.getChildren().add(audiosShow);
        vBox.getChildren().add(navbar.load());
        vBox.getChildren().add(base);
        vBox.getChildren().add(playBar.load());

        PlayBarController.playBar = playBar.getController();

        vBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vBox);

        NavbarController.scene = scene;
        vBox.setStyle("-fx-background-color: #191a10;");
        stage.setMinWidth(900);
        stage.setMinHeight(700);
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        ArrayList<String> paths = new ArrayList<>();

        String path = Paths.get("src/main/resources/audios/Ed-Sheeran-Perfect-320.mp3").toAbsolutePath().toString();
        paths.add(path);
        String path1 = Paths.get("src/main/resources/audios/Reza-Bahram-Shabhaye-Bad-Az-To-(Live)-320.mp3").toAbsolutePath().toString();
        paths.add(path1);
        String path2 = Paths.get("src/main/resources/audios/shajarian.mp3").toAbsolutePath().toString();
        paths.add(path2);
        String path3 = Paths.get("src/main/resources/audios/Shadmehr-Aghili-Bi-Ehsas-(Instrumental)-320.mp3").toAbsolutePath().toString();
        paths.add(path3);
        String path4 = Paths.get("src/main/resources/audios/Ed-Sheeran-Galway-Girl-320.mp3").toAbsolutePath().toString();
        paths.add(path4);
        String path5 = Paths.get("src/main/resources/audios/symphony_feat_zara_larsson_clean_bandit_zara_larsson.mp3").toAbsolutePath().toString();
        paths.add(path5);
        String path6 = Paths.get("src/main/resources/audios/Reza Bahram Hame Raftand.mp3").toAbsolutePath().toString();
        paths.add(path6);
        String path7 = Paths.get("src/main/resources/audios/Ed-Sheeran-Shape-Of-You-320.mp3").toAbsolutePath().toString();
        paths.add(path7);
        String path8 = Paths.get("src/main/resources/audios/Erfan-Tahmasbi-To-320.mp3").toAbsolutePath().toString();
        paths.add(path8);
        String path9 = Paths.get("src/main/resources/audios/Ed-Sheeran-South-of-the-Border-[Acoustic]-(Ft-Camila-Cabello.mp3").toAbsolutePath().toString();
        paths.add(path9);
        String path10 = Paths.get("src/main/resources/audios/Eminem-Not-Afraid-320.mp3").toAbsolutePath().toString();
        paths.add(path10);
        String path11 = Paths.get("src/main/resources/audios/Eminem-Superman-(Ft-Dina-Rae)-320.mp3").toAbsolutePath().toString();
        paths.add(path11);
        String path12 = Paths.get("src/main/resources/audios/Eminem-Without-Me-320.mp3").toAbsolutePath().toString();
        paths.add(path12);

        String ed = Paths.get("src/main/resources/images/ed.jpg").toAbsolutePath().toString();
        String eminem = Paths.get("src/main/resources/images/eminem.jpg").toAbsolutePath().toString();
        String beatles = Paths.get("src/main/resources/images/beatles.jpg").toAbsolutePath().toString();
        String louis = Paths.get("src/main/resources/images/louis.jpg").toAbsolutePath().toString();

        String daily = Paths.get("src/main/resources/images/daily.jpg").toAbsolutePath().toString();
        String joe = Paths.get("src/main/resources/images/joe.jpg").toAbsolutePath().toString();
        String larry = Paths.get("src/main/resources/images/larry.jpg").toAbsolutePath().toString();


        SingerModel singer1 = new SingerModel("Ed", "Ed.Sheeran1", "Ed Sheeran", "ed@gmail.com", "09222222222", LocalDate.of(1991, 2, 17), "Bio" , ed);
        SingerModel singer2 = new SingerModel("Eminem", "Eminem.1234", "Eminem", "eminem@gmail.com", "09444444444", LocalDate.of(1972, 10, 17), "Bio" , eminem);
        SingerModel singer3 = new SingerModel("beatles", "The.Beatles.1", "The Beatles", "beatles@gmail.com", "09555555555", LocalDate.of(1988, 1, 1), "Bio" , beatles);
        SingerModel singer4 = new SingerModel("Louis", "Louis.Armstrong1", "Louis Armstrong", "louis@gmail.com", "09666666666", LocalDate.of(1901, 8, 4), "Bio" , louis);

        PodcasterModel podcaster1 = new PodcasterModel("daily", "the.Daily.1", "The Daily", "daily@gmail.com", "09777777777", LocalDate.of(2017, 2, 1), "Bio" , daily);
        PodcasterModel podcaster2 = new PodcasterModel("joeRogan", "Jeo.Rogan.1", "Jeo Rogan", "jeo@gmail.com", "09777777777", LocalDate.of(2017, 2, 3), "Bio" , joe);
        PodcasterModel podcaster3 = new PodcasterModel("larryKing", "LarryKing.1", "Larry King", "larry@gmail.com", "09777777777", LocalDate.of(2017, 4, 5), "Bio" , larry);

        FreeListenerModel listener = new FreeListenerModel("mohammad", "mohammad", "Mohammad Jamshidi", "mohammad@gmail.com", "09139999999", LocalDate.now());
//        ListenerModel listener = new ListenerModel("mohammad" , "mohammad" , "Mohammad Jamshidi" , "mohammad@gmail.com" , "09139999999" , LocalDate.now());

        String divideCover = Paths.get("src/main/resources/images/Divide_cover.png").toAbsolutePath().toString();
        String notAfraid = Paths.get("src/main/resources/images/Eminem_-_Not_Afraid.jpg").toAbsolutePath().toString();
        String withoutMe = Paths.get("src/main/resources/images/Eminem_-_Without_Me_CD_cover.jpg").toAbsolutePath().toString();

        String perfect = "I found a love, for me\n" +
                "Darling, just dive right in and follow my lead\n" +
                "Well, I found a girl, beautiful and sweet\n" +
                "Oh, I never knew you were the someone waiting for me\n" +
                "'Cause we were just kids when we fell in love\n" +
                "Not knowing what it was\n" +
                "I will not give you up this time\n" +
                "But darling, just kiss me slow\n" +
                "Your heart is all I own\n" +
                "And in your eyes, you're holding mine\n" +
                "Baby, I'm dancing in the dark\n" +
                "With you between my arms\n" +
                "Barefoot on the grass\n" +
                "Listening to our favourite song\n" +
                "When you said you looked a mess\n" +
                "I whispered underneath my breath\n" +
                "But you heard it\n" +
                "Darling, you look perfect tonight\n" +
                "Well, I found a woman, stronger than anyone I know\n" +
                "She shares my dreams, I hope that someday I'll share her home\n" +
                "I found a lover, to carry more than just my secrets\n" +
                "To carry love, to carry children of our own\n" +
                "We are still kids, but we're so in love\n" +
                "Fighting against all odds\n" +
                "I know we'll be alright this time\n" +
                "Darling, just hold my hand\n" +
                "Be my girl, I'll be your man\n" +
                "I see my future in your eyes\n" +
                "Baby, I'm dancing in the dark\n" +
                "With you between my arms\n" +
                "Barefoot on the grass\n" +
                "Listening to our favorite song\n" +
                "When I saw you in that dress, looking so beautiful\n" +
                "I don't deserve this\n" +
                "Darling, you look perfect tonight\n" +
                "Baby, I'm dancing in the dark\n" +
                "With you between my arms\n" +
                "Barefoot on the grass\n" +
                "Listening to our favorite song\n" +
                "I have faith in what I see\n" +
                "Now I know I have met an angel in person\n" +
                "And she looks perfect\n" +
                "I don't deserve this\n" +
                "You look perfect tonight";

        String galway = "She played the fiddle in an Irish band\n" +
                "But she fell in love with an English man\n" +
                "Kissed her on the neck and then I took her by the hand\n" +
                "Said, \"Baby, I just want to dance\"\n" +
                "I met her on Grafton street right outside of the bar\n" +
                "She shared a cigarette with me while her brother played the guitar\n" +
                "She asked me what does it mean, the Gaelic ink on your arm?\n" +
                "Said it was one of my friend's songs, do you want to drink on?\n" +
                "She took Jamie as a chaser, Jack for the fun\n" +
                "She got Arthur on the table with Johnny riding a shotgun\n" +
                "Chatted some more, one more drink at the bar\n" +
                "Then put Van on the jukebox, got up to dance\n" +
                "You know, she played the fiddle in an Irish band\n" +
                "But she fell in love with an English man\n" +
                "Kissed her on the neck and then I took her by the hand\n" +
                "Said, \"Baby, I just want to dance\"\n" +
                "With my pretty little Galway Girl\n" +
                "You're my pretty little Galway Girl\n" +
                "You know she beat me at darts and then she beat me at pool\n" +
                "And then she kissed me like there was nobody else in the room\n" +
                "As last orders were called was when she stood on the stool\n" +
                "After dancing to Cèilidh singing to trad tunes\n" +
                "I never heard Carrickfergus ever sang so sweet\n" +
                "A capella in the bar using her feet for a beat\n" +
                "Oh, I could have that voice playing on repeat for a week\n" +
                "And in this packed out room swear she was singing to me\n" +
                "You know, she played the fiddle in an Irish band\n" +
                "But she fell in love with an English man\n" +
                "Kissed her on the neck and then I took her by the hand\n" +
                "Said, \"Baby, I just want to dance\"\n" +
                "My pretty little Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n" +
                "And now we've outstayed our welcome and it's closing time\n" +
                "I was holding her hand, her hand was holding mine\n" +
                "Our coats both smell of smoke, whisky and wine\n" +
                "As we fill up our lungs with the cold air of the night\n" +
                "I walked her home then she took me inside\n" +
                "To finish some Doritos and another bottle of wine\n" +
                "I swear I'm gonna put you in a song that I write\n" +
                "About a Galway Girl and a perfect night\n" +
                "She played the fiddle in an Irish band\n" +
                "But she fell in love with an English man\n" +
                "Kissed her on the neck and then I took her by the hand\n" +
                "Said, \"Baby, I just want to dance\"\n" +
                "My pretty little Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n" +
                "My, my, my, my, my, my, my Galway Girl\n";

        String shape = "The club isn't the best place to find a lover\n" +
                "So the bar is where I go\n" +
                "Me and my friends at the table doing shots\n" +
                "Drinking fast and then we talk slow\n" +
                "Come over and start up a conversation with just me\n" +
                "And trust me I'll give it a chance now\n" +
                "Take my hand, stop, put Van the Man on the jukebox\n" +
                "And then we start to dance, and now I'm singing like\n" +
                "Girl, you know I want your love\n" +
                "Your love was handmade for somebody like me\n" +
                "Come on now, follow my lead\n" +
                "I may be crazy, don't mind me\n" +
                "Say, boy, let's not talk too much\n" +
                "Grab on my waist and put that body on me\n" +
                "Come on now, follow my lead\n" +
                "Come, come on now, follow my lead\n" +
                "I'm in love with the shape of you\n" +
                "We push and pull like a magnet do\n" +
                "Although my heart is falling too\n" +
                "I'm in love with your body\n" +
                "And last night you were in my room\n" +
                "And now my bedsheets smell like you\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with the shape of you\n" +
                "One week in we let the story begin\n" +
                "We're going out on our first date\n" +
                "You and me are thrifty, so go all you can eat\n" +
                "Fill up your bag and I fill up a plate\n" +
                "We talk for hours and hours about the sweet and the sour\n" +
                "And how your family is doing okay\n" +
                "And leave and get in a taxi, then kiss in the backseat\n" +
                "Tell the driver make the radio play, and I'm singing like\n" +
                "Girl, you know I want your love\n" +
                "Your love was handmade for somebody like me\n" +
                "Come on now, follow my lead\n" +
                "I may be crazy, don't mind me\n" +
                "Say, boy, let's not talk too much\n" +
                "Grab on my waist and put that body on me\n" +
                "Come on now, follow my lead\n" +
                "Come, come on now, follow my lead\n" +
                "I'm in love with the shape of you\n" +
                "We push and pull like a magnet do\n" +
                "Although my heart is falling too\n" +
                "I'm in love with your body\n" +
                "And last night you were in my room\n" +
                "And now my bedsheets smell like you\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "(Oh-I-oh-I-oh-I-oh-I)\n" +
                "I'm in love with your body\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with the shape of you\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "I'm in love with the shape of you\n" +
                "We push and pull like a magnet do\n" +
                "Although my heart is falling too\n" +
                "I'm in love with your body\n" +
                "And last night you were in my room\n" +
                "And now my bedsheets smell like you\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with your body\n" +
                "Come on, be my baby, come on\n" +
                "Come on (I'm in love with your body), be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on (I'm in love with your body), be my baby, come on\n" +
                "Come on, be my baby, come on\n" +
                "Come on (I'm in love with your body), be my baby, come on\n" +
                "Every day discovering something brand new\n" +
                "I'm in love with the shape of you";

        String afraid = "I'm not afraid (I'm not afraid)\n" +
                "Yeah\n" +
                "To take a stand (to take a stand)\n" +
                "It's been a ride\n" +
                "Everybody (everybody)\n" +
                "I guess I had to go to that place\n" +
                "Come take my hand (come take my hand)\n" +
                "To get to this one\n" +
                "We'll walk this road together, through the storm\n" +
                "Now some of you might still be in that place\n" +
                "Whatever weather, cold or warm\n" +
                "If you're tryna get out (just lettin' you know that you're not alone)\n" +
                "Just follow me (holla if you feel like you've been down the same road)\n" +
                "I'll get you there\n" +
                "You can try and read my lyrics off of this paper before I lay 'em\n" +
                "But you won't take the sting out these words before I say 'em\n" +
                "'Cause ain't no way I'ma let you stop me from causin' mayhem\n" +
                "When I say I'm a do somethin', I do it\n" +
                "I don't give a damn what you think\n" +
                "I'm doin' this for me, so fuck the world, feed it beans\n" +
                "It's gassed up, if it thinks it's stoppin' me\n" +
                "I'ma be what I set out to be, without a doubt, undoubtedly\n" +
                "And all those who look down on me, I'm tearin' down your balcony\n" +
                "No if, ands or buts, don't try to ask him why or how can he\n" +
                "From \"Infinite\" down to the last \"Relapse\" album he's still shittin'\n" +
                "Whether he's on salary, paid hourly, until he bows out or he shits his bowels out of him\n" +
                "Whichever comes first, for better or worse\n" +
                "He's married to the game, like a fuck you for Christmas\n" +
                "His gift is a curse, forget the Earth, he's got the urge to pull his dick from the dirt\n" +
                "And fuck the whole universe\n" +
                "I'm not afraid (I'm not afraid)\n" +
                "To take a stand (to take a stand)\n" +
                "Everybody (everybody)\n" +
                "Come take my hand come (come take my hand)\n" +
                "We'll walk this road together, through the storm\n" +
                "Whatever weather, cold or warm\n" +
                "Just lettin' you know that you're not alone\n" +
                "Holla if you feel like you've been down the same road\n" +
                "Okay, quit playin' with the scissors and shit, and cut the crap\n" +
                "I shouldn't have to rhyme these words in the rhythm for you to know it's a wrap\n" +
                "You said you was king\n" +
                "You lied through your teeth, for that, fuck your feelings\n" +
                "Instead of gettin' crowned you're gettin' capped, and to the fans\n" +
                "I'll never let you down again, I'm back\n" +
                "I promise to never go back on that promise\n" +
                "In fact, let's be honest, that last \"Relapse\" CD was eh\n" +
                "Perhaps I ran them accents into the ground\n" +
                "Relax, I ain't goin' back to that now\n" +
                "All I'm tryna say is get back, click-clack, blaow, 'cause I ain't playin' around\n" +
                "There's a game called circle and I don't know how\n" +
                "I'm way too up to back down\n" +
                "But I think I'm still tryna figure this crap out\n" +
                "Thought I had it mapped out but I guess I didn't, this fuckin' black cloud\n" +
                "Still follows me around but it's time to exercise these demons\n" +
                "These muh'fuckers are doin' jumpin' jacks now\n" +
                "I'm not afraid (I'm not afraid)\n" +
                "To take a stand (to take a stand)\n" +
                "Everybody (everybody)\n" +
                "Come take my hand come (come take my hand)\n" +
                "We'll walk this road together, through the storm\n" +
                "Whatever weather, cold or warm\n" +
                "Just lettin' you know that you're not alone\n" +
                "Holla if you feel like you've been down the same road\n" +
                "And I just can't keep living this way\n" +
                "So starting today\n" +
                "I'm breaking out of this cage\n" +
                "I'm standing up, I'ma face my demons\n" +
                "I'm manning up, I'ma hold my ground\n" +
                "I've had enough, now I'm so fed up\n" +
                "Time to put my life back together right now (now)\n" +
                "It was my decision to get clean, I did it for me\n" +
                "Admittedly, I probably did it subliminally for you\n" +
                "So I could come back a brand new me, you helped see me through\n" +
                "And don't realize what you did, ('cause) believe me you\n" +
                "I been through the wringer, but they could do little to the middle finger\n" +
                "I think I got a tear in my eye, I feel like the king of\n" +
                "My world, haters can make like bees with no stingers and drop dead\n" +
                "No more beef lingers, no more drama from now on\n" +
                "I promise to focus solely on handlin' my responsibilities as a father\n" +
                "So I solemnly swear to always treat this roof like my daughters and raise it\n" +
                "You couldn't lift a single shingle on it, 'cause the way I feel\n" +
                "I'm strong enough to go to the club or the corner pub\n" +
                "And lift the whole liquor counter up 'cause I'm raising the bar\n" +
                "I'd shoot for the moon but I'm too busy gazin' at stars, I feel amazing and I'm not\n" +
                "I'm not afraid (I'm not afraid)\n" +
                "To take a stand (to take a stand)\n" +
                "Everybody (everybody)\n" +
                "Come take my hand come (come take my hand)\n" +
                "We'll walk this road together, through the storm\n" +
                "Whatever weather, cold or warm\n" +
                "Just lettin' you know that you're not alone\n" +
                "Holla if you feel like you've been down the same road";



        MusicModel music1 = new MusicModel("Perfect", "Ed Sheeran", LocalDate.now(), "Pop", path, divideCover, perfect);
        MusicModel music2 = new MusicModel("Galway Girl", "Ed Sheeran", LocalDate.now(), "Pop", path4, divideCover, galway);
        MusicModel music3 = new MusicModel("Shape Of You", "Ed Sheeran", LocalDate.now(), "Pop", path7, divideCover, shape);

        MusicModel music4 = new MusicModel("Not Afraid", "Eminem", LocalDate.now(), "HipHop", path10, notAfraid, afraid);
        MusicModel music6 = new MusicModel("Without Me", "Eminem", LocalDate.now(), "HipHop", path12, withoutMe, "");

        PlaylistModel playlist = new PlaylistModel("favorite", listener);
        playlist.addAudio(music1);
        playlist.addAudio(music2);
        playlist.addAudio(music3);

        launch();
    }

}