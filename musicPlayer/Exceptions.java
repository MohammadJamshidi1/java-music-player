import javax.security.auth.login.FailedLoginException;
import javax.security.auth.login.LoginException;

public class Exceptions {
}


public class UserAlreadyExistException extends Exception{

    public UserAlreadyExistException(){
        super("User Already exist");
    }

    public UserAlreadyExistException(String message){
        super(message);
    }
}

public class NotEnoughCreditException extends Exception{

    public NotEnoughCreditException(){
        super("Your Credit is not Enough");
    }

    public NotEnoughCreditException(String message){
        super(message);
    }
}

public class InvalidFormatException extends Exception{

    public InvalidFormatException(){
        super("Invalid Format");
    }

    public InvalidFormatException(String message){
        super(message);
    }
}

public class FreeAccountLimitException extends Exception{

    public FreeAccountLimitException(){
        super("You have reached your playlist count limit");
    }

    public FreeAccountLimitException(String message){
        super(message);
    }
}

public class FollowMultipleTimeException extends Exception{

    public FollowMultipleTimeException(){
        super("You Already Followed this Artist");
    }

    public FollowMultipleTimeException(String message){
        super(message);
    }
}


public class ArtistNotFoundException extends Exception{
    public ArtistNotFoundException(){
        super("Could not find artist");
    }

    public ArtistNotFoundException(String message){
        super(message);
    }
}


public class UserNotFoundException extends FailedLoginException {

    public UserNotFoundException(){
        super("Username does not exist");
    }

    public UserNotFoundException(String message){
        super(message);
    }
}

public class WrongPasswordException extends FailedLoginException {

    public WrongPasswordException(){
        super("Password is not correct");
    }

    public WrongPasswordException(String message){
        super(message);
    }
}

public class NotLoginUserException extends LoginException {

    public NotLoginUserException(){
        super("You Are Not Login");
    }

    public NotLoginUserException(String message){
        super(message);
    }
}

