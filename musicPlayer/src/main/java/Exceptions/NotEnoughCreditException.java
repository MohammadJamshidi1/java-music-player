package Exceptions;

public class NotEnoughCreditException extends Exception{

    public NotEnoughCreditException(){
        super("Your Credit is not Enough");
    }

    public NotEnoughCreditException(String message){
        super(message);
    }
}
