package Exceptions.LoginException;

import javax.security.auth.login.LoginException;

public class NotLoginUserException extends LoginException {

    public NotLoginUserException(){
        super("You Are Not Login");
    }

    public NotLoginUserException(String message){
        super(message);
    }
}
