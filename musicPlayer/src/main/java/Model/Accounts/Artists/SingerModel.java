package Model.Accounts.Artists;

import Model.Audios.AlbumModel;
import Model.Audios.AudioModel;
import Model.Audios.MusicModel;
import Model.Database.Database;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class SingerModel extends ArtistModel {
    private ArrayList<AudioModel> musicList;

    private ArrayList<AlbumModel> albumList;

    public SingerModel(String username , String password , String fullName , String email , String phoneNumber , LocalDate birthDate , String bio , String profilePicture) {
        super(username, password, fullName, email, phoneNumber, birthDate , bio , profilePicture);

        this.musicList = new ArrayList<AudioModel>();
        this.albumList = new ArrayList<AlbumModel>();
    }


    public ArrayList<AudioModel> getMusicList(){
        return this.musicList;
    }

    public void addMusic(MusicModel music){
        this.musicList.add(music);
    }

    public ArrayList<AlbumModel> getAlbumList(){
        return this.albumList;
    }

    public void addAlbum(AlbumModel album){
        this.albumList.add(album);
    }
}
