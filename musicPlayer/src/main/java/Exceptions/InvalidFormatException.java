package Exceptions;

public class InvalidFormatException extends Exception{

    public InvalidFormatException(){
        super("Invalid Format");
    }

    public InvalidFormatException(String message){
        super(message);
    }
}
