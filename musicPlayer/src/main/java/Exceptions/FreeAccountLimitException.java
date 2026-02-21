package Exceptions;

public class FreeAccountLimitException extends Exception{

    public FreeAccountLimitException(){
        super("You have reached your playlist count limit");
    }

    public FreeAccountLimitException(String message){
        super(message);
    }
}
