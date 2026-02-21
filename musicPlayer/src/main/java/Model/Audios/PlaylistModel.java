package Model.Audios;

import Model.Accounts.Listeners.ListenerModel;
import Model.Database.Database;

import java.util.ArrayList;
import java.util.Iterator;

public class PlaylistModel implements Iterable<AudioModel>{
    private final int ID;
    private String playListName;
    private String ownerUserName;
    private ArrayList<AudioModel> audioList;

    private int audioIndex = 0;
    private static int playlistCount = 1;

    public PlaylistModel(String playListName , ListenerModel owner){
        this.ID = playlistCount++;
        this.playListName = playListName;
        this.ownerUserName = owner.getUsername();
        this.audioList = new ArrayList<AudioModel>();
        owner.addPlaylist(this);
        Database.getDatabase().addPlaylist(this);
    }

    public int getID(){
        return this.ID;
    }

    public String getPlayListName(){
        return this.playListName;
    }

    public void setPlayListName(String playListName){
        this.playListName = playListName;
    }
    public String getOwnerUserName(){
        return this.ownerUserName;
    }

    public void setOwnerUserName(String newUsername){
        this.ownerUserName = newUsername;
    }
    public ArrayList<AudioModel> getAudioList(){
        return  this.audioList;
    }

    public void addAudio(AudioModel audio){
        this.audioList.add(audio);
    }

    @Override
    public String toString(){
        return "ID : "+ ID +
                "\nPlaylist Name : "+ this.playListName +
                "\nCreated by : "+ this.ownerUserName;
    }

    @Override
    public Iterator<AudioModel> iterator() {
        return new Iterator<AudioModel>() {
            @Override
            public boolean hasNext() {
                if (audioIndex < audioList.size()){
                    return true;
                }
                else {
                    audioIndex = 0;
                    return false;
                }
            }

            @Override
            public AudioModel next() {
                return audioList.get(audioIndex++);
            }
        };
    }
}
