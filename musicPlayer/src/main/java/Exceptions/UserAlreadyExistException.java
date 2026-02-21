package Exceptions;

public class UserAlreadyExistException extends Exception{

    public UserAlreadyExistException(){
        super("User Already exist");
    }

    public UserAlreadyExistException(String message){
        super(message);
    }
}
