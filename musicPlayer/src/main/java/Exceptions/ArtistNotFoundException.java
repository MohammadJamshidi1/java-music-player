package Exceptions;

public class ArtistNotFoundException extends Exception{
    public ArtistNotFoundException(){
        super("Could not find artist");
    }

    public ArtistNotFoundException(String message){
        super(message);
    }
}
