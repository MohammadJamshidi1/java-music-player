package Exceptions;

public class FollowMultipleTimeException extends Exception{

    public FollowMultipleTimeException(){
        super("You Already Followed this Artist");
    }

    public FollowMultipleTimeException(String message){
        super(message);
    }
}
