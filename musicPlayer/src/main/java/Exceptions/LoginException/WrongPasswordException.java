package Exceptions.LoginException;

import javax.security.auth.login.FailedLoginException;

public class WrongPasswordException extends FailedLoginException {

    public WrongPasswordException(){
        super("Password is not correct");
    }

    public WrongPasswordException(String message){
        super(message);
    }
}
