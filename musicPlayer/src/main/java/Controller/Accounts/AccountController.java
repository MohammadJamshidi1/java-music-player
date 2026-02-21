package Controller.Accounts;

import Exceptions.InvalidFormatException;
import Exceptions.LoginException.UserNotFoundException;
import Exceptions.LoginException.WrongPasswordException;
import Exceptions.UserAlreadyExistException;
import Model.Accounts.AccountsModel;
import Model.Accounts.AdminModel;
import Model.Accounts.Artists.ArtistModel;
import Model.Accounts.Artists.PodcasterModel;
import Model.Accounts.Artists.SingerModel;
import Model.Accounts.Listeners.FreeListenerModel;
import Model.Accounts.Listeners.ListenerModel;
import Model.Database.Database;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InvalidPropertiesFormatException;
import java.util.regex.Pattern;

public class AccountController {

    private static AccountController mainController;

    private AccountController(){}

    public static AccountController getMainController(){
        if(mainController == null){
            mainController = new AccountController();
        }
        return mainController;
    }


    public String signup(String userType , String username , String password , String fullName , String email , String phoneNumber , LocalDate birthDate , String ... bio) throws Exception {
//        if(!(Pattern.matches("^(?=[a-zA-Z0-9])(?=.*[A-Z])(?=.*[a-z])(?=.*[a-zA-Z])(?=.*\\d).{8,}$" , password)) || (Pattern.matches(".*123.*" , password) || Pattern.matches(".*321.*" , password))){
        if(!(Pattern.matches("(?=[a-zA-Z0-9])(?=.*[A-Z])(?=.*[a-z])(?=.*[a-zA-Z])(?=.*\\d).{8,}$" , password))){
            throw new InvalidFormatException("\nYour Password is weak . Enter a stronger Password");
        }
        if(!(Pattern.matches("^[a-zA-Z0-9.!?#$*+_-]+@[a-z]+(?:\\.[a-z]+)+" , email))){
            throw new InvalidFormatException("\nEmail is invalid");
        }
        if(!(Pattern.matches("^09[\\d]{9}" , phoneNumber))){
            throw new InvalidFormatException("\nPhone number is invalid");
        }
        Database database = Database.getDatabase();

        for (AccountsModel account : database.getAccounts()){
            if(account.getUsername().equals(username)){
                throw new UserAlreadyExistException("\nUsername already exist");
            }
        }

        switch (userType){
            case "Listener" -> {
                ListenerModel listener = new FreeListenerModel(username , password , fullName , email , phoneNumber , birthDate);
                ListenerController.getListenerController().loginListener(listener);
            }
            case "Singer" -> {
                SingerModel singer = new SingerModel(username, password, fullName, email, phoneNumber, birthDate , bio[0] , "");
                ArtistsController.getArtistsController().loginArtist((singer));
            }
            case "Podcaster" -> {
                PodcasterModel podcaster = new PodcasterModel(username, password, fullName, email, phoneNumber, birthDate , bio[0] , "");
                ArtistsController.getArtistsController().loginArtist((podcaster));
            }
        }
        if(Pattern.matches("^(?=[a-zA-Z0-9])(?=.*[A-Z].*[A-Z])(?=.*[@.!#$*])(?=.*[0-9].*[0-9])(?=.*[a-z].*[a-z].*[a-z])(?=.*[a-zA-Z])(?=.*\\d).{8,}$" , password)){
            return "\nPassword strength : Strong\nAccount created successfully";
        }
        return "\nPassword strength : good\nAccount created successfully";
    }
    public String login(String username , String password) throws Exception {
        Database database = Database.getDatabase();
        AccountsModel userAccount = null;
        for (AccountsModel account : database.getAccounts()){
            if(account.getUsername().equals(username)){
                userAccount = account;
                break;
            }
        }

        if(userAccount == null){
            throw new UserNotFoundException();
        }

        if(!(userAccount.getPassword().equals(password))){
            throw new WrongPasswordException();
        }


        if(userAccount instanceof ListenerModel user){
            ListenerController.getListenerController().loginListener(user);
            return "Listener";
        }

        if(userAccount instanceof AdminModel admin){
            AdminController.getAdminController().loginAdmin(admin);
            return "Admin";
        }

        if(userAccount instanceof ArtistModel artist){
            ArtistsController.getArtistsController().loginArtist(artist);
            if (artist instanceof SingerModel singer){
                return "Singer";
            }
            if (artist instanceof PodcasterModel podcaster){
                return "Podcaster";
            }

        }

        return "\nSomething went wrong";
    }
}
