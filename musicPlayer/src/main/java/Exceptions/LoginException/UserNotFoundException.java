package Exceptions.LoginException;

import javax.security.auth.login.FailedLoginException;

public class UserNotFoundException extends FailedLoginException {

    public UserNotFoundException(){
        super("Username does not exist");
    }

    public UserNotFoundException(String message){
        super(message);
    }
}
