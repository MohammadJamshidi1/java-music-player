package Model.Accounts.Artists;

import Model.Audios.AudioModel;
import Model.Audios.PodcastModel;
import Model.Database.Database;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class PodcasterModel extends ArtistModel {
    private ArrayList<AudioModel> podcastList;


    public PodcasterModel(String username , String password , String fullName , String email , String phoneNumber , LocalDate birthDate , String bio , String profilePicture) {
        super(username, password, fullName, email, phoneNumber, birthDate , bio , profilePicture);

        this.podcastList = new ArrayList<AudioModel>();
        ;
    }

    public ArrayList<AudioModel> getPodcastList(){
        return this.podcastList;
    }

    public void addPodcast(PodcastModel podcast){
        this.podcastList.add(podcast);
    }
}
